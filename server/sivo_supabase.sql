-- Sivo: сервер аккаунтов. Выполните один раз в Supabase: SQL Editor -> New query -> Run.

create extension if not exists pgcrypto with schema extensions;

-- Обычные роли не должны уметь создавать объекты в схемах, которыми пользуются функции.
revoke create on schema public from anon, authenticated;
revoke create on schema extensions from anon, authenticated;

create table if not exists public.sivo_users (
  username     text primary key,
  secret       text not null,
  data         text,
  updated_at   timestamptz not null default now(),
  fails        int not null default 0,
  locked_until timestamptz
);

-- для ограничения массовых регистраций (безопасно запускать повторно)
alter table public.sivo_users add column if not exists created_at timestamptz not null default now();

alter table public.sivo_users enable row level security;
revoke all on public.sivo_users from anon, authenticated;

-- Проверка имени и пароля. После 10 неудачных попыток вход блокируется на 5 минут.
create or replace function public.sivo_auth(p_user text, p_secret text)
returns text language plpgsql security definer set search_path = '' as $$
declare u public.sivo_users%rowtype;
begin
  -- блокировка строки: параллельные попытки входа выстраиваются в очередь, счётчик ошибок точный
  select * into u from public.sivo_users where username = lower(trim(p_user)) for update;
  if not found then return 'bad'; end if;
  if u.locked_until is not null and u.locked_until > now() then return 'locked'; end if;
  if u.secret = extensions.crypt(p_secret, u.secret) then
    update public.sivo_users set fails = 0, locked_until = null where username = u.username;
    -- старые хеши с низкой стоимостью обновляются до 10 при первом входе
    if substring(u.secret from 5 for 2)::int < 10 then
      update public.sivo_users set secret = extensions.crypt(p_secret, extensions.gen_salt('bf', 10)) where username = u.username;
    end if;
    return 'ok';
  end if;
  update public.sivo_users
     set fails = case when fails + 1 >= 10 then 0 else fails + 1 end,
         locked_until = case when fails + 1 >= 10 then now() + interval '5 minutes' else locked_until end
   where username = u.username;
  return 'bad';
end $$;

revoke execute on function public.sivo_auth(text, text) from public, anon, authenticated;

create or replace function public.sivo_register(p_user text, p_secret text)
returns jsonb language plpgsql security definer set search_path = '' as $$
declare n text := lower(trim(p_user));
begin
  -- регистрации идут строго по одной: проверка лимита и создание аккаунта не обгоняют друг друга
  perform pg_advisory_xact_lock(7340211);
  if n !~ '^[a-z0-9_.-]{3,24}$' then return jsonb_build_object('s', 'bad_username'); end if;
  if length(p_secret) < 32 then return jsonb_build_object('s', 'bad_secret'); end if;
  -- не больше 30 новых аккаунтов в час на весь сервер, чтобы его нельзя было завалить регистрациями
  if (select count(*) from public.sivo_users where created_at > now() - interval '1 hour') >= 30 then
    return jsonb_build_object('s', 'busy');
  end if;
  insert into public.sivo_users(username, secret) values (n, extensions.crypt(p_secret, extensions.gen_salt('bf', 10)));
  return jsonb_build_object('s', 'ok');
exception when unique_violation then
  return jsonb_build_object('s', 'taken');
end $$;

create or replace function public.sivo_save(p_user text, p_secret text, p_data text)
returns jsonb language plpgsql security definer set search_path = '' as $$
declare r text;
begin
  r := public.sivo_auth(p_user, p_secret);
  if r <> 'ok' then return jsonb_build_object('s', r); end if;
  if length(p_data) > 8000000 then return jsonb_build_object('s', 'too_big'); end if;
  update public.sivo_users set data = p_data, updated_at = now() where username = lower(trim(p_user));
  return jsonb_build_object('s', 'ok');
end $$;

create or replace function public.sivo_load(p_user text, p_secret text)
returns jsonb language plpgsql security definer set search_path = '' as $$
declare r text; d text;
begin
  r := public.sivo_auth(p_user, p_secret);
  if r <> 'ok' then return jsonb_build_object('s', r); end if;
  select data into d from public.sivo_users where username = lower(trim(p_user));
  return jsonb_build_object('s', 'ok', 'd', coalesce(d, ''));
end $$;

-- Права на вызов: только публичные функции, и только ролям, которым они нужны.
revoke execute on function public.sivo_register(text, text) from public;
revoke execute on function public.sivo_save(text, text, text) from public;
revoke execute on function public.sivo_load(text, text) from public;
grant execute on function public.sivo_register(text, text) to anon, authenticated;
grant execute on function public.sivo_save(text, text, text) to anon, authenticated;
grant execute on function public.sivo_load(text, text) to anon, authenticated;
