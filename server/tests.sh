#!/usr/bin/env bash
# Автотесты серверной части Sivo. Запускаются в CI на чистом PostgreSQL (см. .github/workflows/server-tests.yml).
# Роли anon и authenticated и схема extensions создаются здесь так же, как они есть в Supabase.
set -uo pipefail

export PGPASSWORD=postgres
PSQL="psql -h localhost -U postgres -d postgres -X -q -t -A -v ON_ERROR_STOP=1"
FAILED=0
SECRET=$(printf 'a%.0s' {1..64})
BAD=$(printf 'b%.0s' {1..64})

ok()   { echo "ПРОЙДЕН: $1"; }
fail() { echo "ПРОВАЛЕН: $1"; FAILED=1; }
expect() { # expect "описание" "ожидаемая подстрока" "фактический ответ"
  if echo "$3" | grep -q "$2"; then ok "$1"; else fail "$1 (получено: $3)"; fi
}

$PSQL <<'SQL'
do $$ begin
  if not exists (select 1 from pg_roles where rolname = 'anon') then create role anon nologin; end if;
  if not exists (select 1 from pg_roles where rolname = 'authenticated') then create role authenticated nologin; end if;
end $$;
create schema if not exists extensions;
SQL
$PSQL -f "$(dirname "$0")/sivo_supabase.sql" || { echo "SQL не применился"; exit 1; }

# применение файла второй раз не должно ничего ломать
$PSQL -f "$(dirname "$0")/sivo_supabase.sql" && ok "SQL можно запускать повторно" || fail "повторный запуск SQL"

reg()  { $PSQL -c "select public.sivo_register('$1', '$2')::text"; }
save() { $PSQL -c "select public.sivo_save('$1', '$2', '$3')::text"; }
load() { $PSQL -c "select public.sivo_load('$1', '$2')::text"; }

# 1. регистрация и проверка входных данных
expect "регистрация проходит" '"s": "ok"' "$(reg alice $SECRET)"
expect "повторное имя занято" '"s": "taken"' "$(reg alice $SECRET)"
expect "имя без учёта регистра занято" '"s": "taken"' "$(reg ALICE $SECRET)"
expect "слишком короткое имя" 'bad_username' "$(reg ab $SECRET)"
expect "недопустимые символы в имени" 'bad_username' "$(reg 'bad name' $SECRET)"
expect "слишком короткий секрет" 'bad_secret' "$(reg bob short)"

# 1.5 у всех функций SECURITY DEFINER зафиксирован search_path (защита от подмены функций)
DEF=$($PSQL -c "select count(*) from pg_proc p join pg_namespace n on n.oid = p.pronamespace where n.nspname = 'public' and p.prosecdef and p.proname like 'sivo_%'")
FIX=$($PSQL -c "select count(*) from pg_proc p join pg_namespace n on n.oid = p.pronamespace where n.nspname = 'public' and p.prosecdef and p.proname like 'sivo_%' and exists (select 1 from unnest(p.proconfig) c where c like 'search_path=%')")
[ "$DEF" = "4" ] && [ "$FIX" = "4" ] && ok "search_path зафиксирован у всех 4 функций" || fail "search_path: функций $DEF, с фиксацией $FIX"
if $PSQL -c "set role anon; create table public.evil(x int)" >/dev/null 2>&1; then fail "anon может создавать объекты в public"; else ok "anon не создаёт объекты в public"; fi

# 2. стоимость bcrypt
COST=$($PSQL -c "select substring(secret from 5 for 2) from public.sivo_users where username='alice'")
[ "$COST" = "10" ] && ok "bcrypt cost = 10" || fail "bcrypt cost = $COST"

# 3. сохранение и загрузка
expect "сохранение" '"s": "ok"' "$(save alice $SECRET 'ZGFubmll')"
expect "загрузка возвращает те же данные" 'ZGFubmll' "$(load alice $SECRET)"
expect "чужой пароль не открывает данные" '"s": "bad"' "$(load alice $BAD)"
expect "несуществующий пользователь не отличим от неверного пароля" '"s": "bad"' "$(load nobody $SECRET)"

# 3.5 изоляция аккаунтов: чужие данные недоступны, чужой секрет ничего не читает и не меняет
SECRET2=$(printf 'c%.0s' {1..64})
reg dave $SECRET2 >/dev/null
save dave $SECRET2 'ZGF2ZQ==' >/dev/null
expect "dave видит свои данные" 'ZGF2ZQ==' "$(load dave $SECRET2)"
if load alice $SECRET | grep -q 'ZGF2ZQ=='; then fail "alice получила данные dave"; else ok "alice не получает данные dave"; fi
expect "секрет dave не открывает данные alice" '"s": "bad"' "$(load alice $SECRET2)"
expect "чужой секрет не позволяет записать данные" '"s": "bad"' "$(save alice $SECRET2 'ZXZpbA==')"
expect "после чужой попытки записи данные alice не изменились" 'ZGFubmll' "$(load alice $SECRET)"
expect "данные dave после попыток не изменились" 'ZGF2ZQ==' "$(load dave $SECRET2)"
expect "имя без учёта регистра и пробелов открывает свой аккаунт" 'ZGFubmll' "$(load ' ALICE ' $SECRET)"

# 4. права: анонимная роль не должна видеть таблицу и служебную функцию
if $PSQL -c "set role anon; select count(*) from public.sivo_users" >/dev/null 2>&1; then fail "anon читает таблицу"; else ok "anon не читает таблицу"; fi
if $PSQL -c "set role anon; select public.sivo_auth('alice','x')" >/dev/null 2>&1; then fail "anon вызывает sivo_auth"; else ok "anon не вызывает sivo_auth"; fi
if $PSQL -c "set role anon; select public.sivo_load('alice','$BAD')" >/dev/null 2>&1; then ok "anon вызывает sivo_load"; else fail "anon не может вызвать sivo_load"; fi

# 5. обновление старого хеша с низкой стоимостью при входе
$PSQL -c "update public.sivo_users set secret = extensions.crypt('$SECRET', extensions.gen_salt('bf', 6)) where username='alice'"
load alice $SECRET >/dev/null
COST=$($PSQL -c "select substring(secret from 5 for 2) from public.sivo_users where username='alice'")
[ "$COST" = "10" ] && ok "старый хеш обновляется до cost 10" || fail "хеш не обновился: $COST"

# 6. блокировка после неверных попыток, в том числе при параллельных запросах
reg carol $SECRET >/dev/null
RES=$(seq 1 40 | xargs -P 20 -I{} $PSQL -c "select public.sivo_load('carol','$BAD')::text")
BADS=$(echo "$RES" | grep -c '"s": "bad"')
LOCKED=$(echo "$RES" | grep -c '"s": "locked"')
[ "$BADS" = "10" ] && ok "параллельный подбор: ровно 10 неверных попыток" || fail "неверных попыток прошло $BADS"
[ "$LOCKED" = "30" ] && ok "остальные запросы заблокированы" || fail "заблокированных $LOCKED"
expect "верный пароль во время блокировки тоже отклоняется" 'locked' "$(load carol $SECRET)"

# 7. лимит регистраций при параллельных запросах: ровно 30 в час
$PSQL -c "truncate public.sivo_users"
RES=$(seq 1 60 | xargs -P 30 -I{} sh -c "$PSQL -c \"select public.sivo_register('user{}', '$SECRET')::text\"")
OKS=$(echo "$RES" | grep -c '"s": "ok"')
BUSY=$(echo "$RES" | grep -c '"s": "busy"')
TOTAL=$($PSQL -c "select count(*) from public.sivo_users")
[ "$OKS" = "30" ] && ok "создано ровно 30 аккаунтов" || fail "успешных регистраций $OKS"
[ "$BUSY" = "30" ] && ok "остальные получили busy" || fail "busy получили $BUSY"
[ "$TOTAL" = "30" ] && ok "в таблице ровно 30 строк" || fail "строк в таблице $TOTAL"

exit $FAILED
