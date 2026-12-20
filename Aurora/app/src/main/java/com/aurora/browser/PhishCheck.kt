package com.aurora.browser

/**
 * Эвристики защиты от поддельных адресов. Не зависят от Android, поэтому их проверяют обычные unit-тесты (app/src/test).
 */
internal object PhishCheck {
    private val BRANDS = listOf(
        "google", "paypal", "apple", "microsoft", "amazon", "facebook", "instagram", "whatsapp", "telegram", "youtube",
        "netflix", "github", "discord", "steam", "binance", "coinbase", "metamask", "vk", "yandex", "sberbank", "tinkoff",
        "gosuslugi", "ozon", "wildberries", "outlook", "icloud", "dropbox", "linkedin", "twitter", "tiktok", "spotify",
        "roblox", "epicgames", "alfabank", "avito"
    )
    private val KEYWORDS = listOf("login", "signin", "secure", "verify", "support", "account", "update", "wallet", "help", "bonus")
    private val SAFE = setOf("google-analytics.com", "apple-dns.net", "apple-cloudkit.com", "microsoft-falcon.io")
    private val CONFUSABLE = mapOf(
        'а' to 'a', 'е' to 'e', 'о' to 'o', 'р' to 'p', 'с' to 'c', 'х' to 'x', 'у' to 'y', 'і' to 'i', 'ѕ' to 's',
        'ԁ' to 'd', 'ӏ' to 'l', 'ο' to 'o', 'α' to 'a', 'ρ' to 'p', 'ν' to 'v'
    )

    fun regDomain(host: String): String {
        val h = host.lowercase().trimEnd('.')
        val p = h.split('.')
        if (p.size <= 2) return h
        val last = p.last()
        val second = p[p.size - 2]
        val three = last.length == 2 && second in setOf("co", "com", "org", "net", "gov", "edu", "ac", "or", "ne", "go")
        return p.takeLast(if (three) 3 else 2).joinToString(".")
    }

    private fun lev(a: String, b: String): Int {
        if (Math.abs(a.length - b.length) > 1) return 2
        val d = Array(a.length + 1) { IntArray(b.length + 1) }
        for (i in 0..a.length) d[i][0] = i
        for (j in 0..b.length) d[0][j] = j
        for (i in 1..a.length) for (j in 1..b.length) {
            val c = if (a[i - 1] == b[j - 1]) 0 else 1
            d[i][j] = minOf(d[i - 1][j] + 1, d[i][j - 1] + 1, d[i - 1][j - 1] + c)
        }
        return d[a.length][b.length]
    }

    /** Причина, по которой адрес похож на подделку, или null. host — в нижнем регистре, allowed — уже разрешённые сайты. */
    fun check(host: String, userInfo: String?, allowed: Set<String>): String? {
        if (host == "localhost" || host.endsWith(".local") || host.all { it.isDigit() || it == '.' || it == ':' }) return null
        val reg = regDomain(host)
        if (reg in allowed || reg in SAFE) return null
        if (userInfo?.contains('.') == true) {
            return "В адресе перед знаком @ стоит другое название сайта. Так маскируют настоящий адрес."
        }
        val label = reg.substringBefore('.')
        if (host.split('.').any { it.startsWith("xn--") }) {
            val uni = runCatching { java.net.IDN.toUnicode(host) }.getOrDefault(host)
            val ul = reg.let { runCatching { java.net.IDN.toUnicode(it) }.getOrDefault(it) }.substringBefore('.')
            for (part in uni.split('.')) {
                var lat = false
                var oth = false
                for (ch in part) {
                    if (ch in 'a'..'z') {
                        lat = true
                    } else if (ch.isLetter() && ch.code > 127) {
                        oth = true
                    }
                }
                if (lat && oth) return "В названии смешаны буквы разных алфавитов. Так подделывают известные сайты."
            }
            val norm = ul.map { CONFUSABLE[it] ?: it }.joinToString("")
            if (norm != ul && norm in BRANDS) return "Название сайта составлено из похожих букв другого алфавита. Это подделка «$norm»."
        }
        if (label in BRANDS) return null
        val sub = host.removeSuffix(reg)
        for (b in BRANDS) {
            if (sub.contains("$b.com") || sub.contains("$b.ru") || sub.contains("$b.org") || sub.contains("$b.net")) {
                return "Настоящий адрес здесь — $reg, а «$b» только прикрывает его."
            }
        }
        val tokens = label.split('-')
        for (b in BRANDS) {
            if (b in tokens) return "Название похоже на сайт «$b», но это не он."
            if (b.length >= 5 && label.startsWith(b) && KEYWORDS.any { label.removePrefix(b).startsWith(it) }) {
                return "Название похоже на сайт «$b», но это не он."
            }
            if (b.length >= 6 && tokens.any { it.length >= 6 && lev(it, b) == 1 }) {
                return "Название отличается от «$b» одной буквой. Похоже на подделку."
            }
        }
        if (host.count { it == '.' } >= 4 && KEYWORDS.any { host.contains(it) }) {
            return "Очень длинный адрес со словами про вход и подтверждение. Так часто выглядят фишинговые ссылки."
        }
        return null
    }
}
