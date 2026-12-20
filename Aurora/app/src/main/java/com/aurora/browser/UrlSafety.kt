package com.aurora.browser

import java.net.URL

/**
 * Проверки адресов. Не зависят от Android, поэтому их проверяют обычные unit-тесты (app/src/test).
 */
internal object UrlSafety {
    /** Адрес, пришедший снаружи (например, из другого приложения), открываем только если это http или https с именем сайта. */
    fun isWebUrl(raw: String?): Boolean {
        val s = raw?.trim() ?: return false
        if (s.isEmpty() || s.any { it.isISOControl() || it.isWhitespace() }) return false
        val colon = s.indexOf(':')
        if (colon <= 0) return false
        val scheme = s.substring(0, colon).lowercase()
        if (scheme != "http" && scheme != "https") return false
        val rest = s.substring(colon + 1)
        if (!rest.startsWith("//")) return false
        val authority = rest.substring(2).takeWhile { it != '/' && it != '?' && it != '#' }
        val host = authority.substringAfterLast('@')
        return host.isNotEmpty() && !host.startsWith(":")
    }

    /** Следующий шаг загрузки при перенаправлении. */
    class Hop(val url: URL, val withCookie: Boolean)

    /**
     * Куда можно идти по перенаправлению при загрузке файла. null — переходить нельзя:
     * адрес не http(s) или это скатывание с https на http. Cookie уходят только на тот же сайт.
     */
    fun redirect(current: URL, location: String?, withCookie: Boolean): Hop? {
        if (location.isNullOrBlank()) return null
        val next = try {
            URL(current, location)
        } catch (_: Exception) {
            return null
        }
        if (next.protocol != "https" && next.protocol != "http") return null
        if (current.protocol == "https" && next.protocol != "https") return null
        return Hop(next, withCookie && next.host.equals(current.host, ignoreCase = true))
    }

    private fun parseWeb(s: String?): URL? {
        if (s.isNullOrBlank()) return null
        return try {
            URL(s).takeIf { (it.protocol == "http" || it.protocol == "https") && it.host.isNotEmpty() }
        } catch (_: Exception) {
            null
        }
    }

    private fun portOf(u: URL): Int = if (u.port >= 0) u.port else u.defaultPort

    /** Один ли и тот же источник (схема, сайт, порт). Для проверки, что сообщение пришло от сайта, открытого во вкладке. */
    fun sameOrigin(a: String?, b: String?): Boolean {
        val x = parseWeb(a) ?: return false
        val y = parseWeb(b) ?: return false
        return x.protocol == y.protocol && x.host.equals(y.host, ignoreCase = true) && portOf(x) == portOf(y)
    }
}
