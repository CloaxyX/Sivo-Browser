package com.aurora.browser

import java.net.URL
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UrlSafetyTest {
    // ── недоверенные адреса, пришедшие из других приложений ──

    @Test
    fun webUrlsAreAccepted() {
        assertTrue(UrlSafety.isWebUrl("https://example.com"))
        assertTrue(UrlSafety.isWebUrl("http://example.com/path?q=1#frag"))
        assertTrue(UrlSafety.isWebUrl("HTTPS://Example.com"))
        assertTrue(UrlSafety.isWebUrl("https://example.com:8443/x"))
        assertTrue(UrlSafety.isWebUrl("  https://example.com  "))
        assertTrue(UrlSafety.isWebUrl("https://пример.рф/страница"))
    }

    @Test
    fun dangerousSchemesAreRejected() {
        assertFalse(UrlSafety.isWebUrl("javascript:alert(1)"))
        assertFalse(UrlSafety.isWebUrl("JavaScript:alert(1)"))
        assertFalse(UrlSafety.isWebUrl("file:///data/data/io.github.cloaxyx.sivo/shared_prefs/aurora.xml"))
        assertFalse(UrlSafety.isWebUrl("content://com.example.provider/secret"))
        assertFalse(UrlSafety.isWebUrl("data:text/html,<script>alert(1)</script>"))
        assertFalse(UrlSafety.isWebUrl("blob:https://example.com/1234"))
        assertFalse(UrlSafety.isWebUrl("about:blank"))
        assertFalse(UrlSafety.isWebUrl("intent://scan/#Intent;scheme=zxing;end"))
        assertFalse(UrlSafety.isWebUrl("sivo-allow://go?u=https%3A%2F%2Fevil.example&t=x"))
        assertFalse(UrlSafety.isWebUrl("sivo-retry://go?u=https%3A%2F%2Fevil.example&t=x"))
        assertFalse(UrlSafety.isWebUrl("ftp://example.com/file"))
    }

    @Test
    fun malformedWebUrlsAreRejected() {
        assertFalse(UrlSafety.isWebUrl(null))
        assertFalse(UrlSafety.isWebUrl(""))
        assertFalse(UrlSafety.isWebUrl("   "))
        assertFalse(UrlSafety.isWebUrl("https:"))
        assertFalse(UrlSafety.isWebUrl("https:example.com"))
        assertFalse(UrlSafety.isWebUrl("https://"))
        assertFalse(UrlSafety.isWebUrl("https:///path"))
        assertFalse(UrlSafety.isWebUrl("https://:443/"))
        assertFalse(UrlSafety.isWebUrl("https://user@/path"))
        assertFalse(UrlSafety.isWebUrl("example.com"))
        assertFalse(UrlSafety.isWebUrl("://example.com"))
    }

    @Test
    fun controlCharactersAndSpacesAreRejected() {
        assertFalse(UrlSafety.isWebUrl("https://example.com\njavascript:alert(1)"))
        assertFalse(UrlSafety.isWebUrl("https://exa\u0000mple.com"))
        assertFalse(UrlSafety.isWebUrl("https://example.com/a b"))
        assertFalse(UrlSafety.isWebUrl("java\tscript:alert(1)"))
    }

    // ── перенаправления при загрузке файлов ──

    @Test
    fun redirectKeepsCookieOnSameHost() {
        val hop = UrlSafety.redirect(URL("https://files.example.com/a"), "/b?x=1", true)
        assertNotNull(hop)
        assertEquals("https://files.example.com/b?x=1", hop!!.url.toString())
        assertTrue(hop.withCookie)
    }

    @Test
    fun redirectHostCaseDoesNotMatter() {
        val hop = UrlSafety.redirect(URL("https://Files.Example.com/a"), "https://files.example.COM/b", true)
        assertNotNull(hop)
        assertTrue(hop!!.withCookie)
    }

    @Test
    fun redirectToOtherHostDropsCookie() {
        val hop = UrlSafety.redirect(URL("https://example.com/a"), "https://cdn.other.net/file", true)
        assertNotNull(hop)
        assertEquals("cdn.other.net", hop!!.url.host)
        assertFalse(hop.withCookie)
    }

    @Test
    fun lookalikeHostDoesNotGetCookie() {
        val hop = UrlSafety.redirect(URL("https://example.com/a"), "https://example.com.evil.net/file", true)
        assertNotNull(hop)
        assertFalse(hop!!.withCookie)
        val sub = UrlSafety.redirect(URL("https://example.com/a"), "https://evilexample.com/file", true)
        assertFalse(sub!!.withCookie)
    }

    @Test
    fun cookieIsNotReturnedAfterLeavingTheHost() {
        val away = UrlSafety.redirect(URL("https://example.com/a"), "https://cdn.other.net/f", true)!!
        val back = UrlSafety.redirect(away.url, "https://example.com/g", away.withCookie)
        assertNotNull(back)
        assertFalse(back!!.withCookie)
    }

    @Test
    fun httpsToHttpRedirectIsRejected() {
        assertNull(UrlSafety.redirect(URL("https://example.com/a"), "http://example.com/a", true))
        assertNull(UrlSafety.redirect(URL("https://example.com/a"), "http://other.net/a", false))
    }

    @Test
    fun httpToHttpsRedirectIsAllowed() {
        val hop = UrlSafety.redirect(URL("http://example.com/a"), "https://example.com/a", true)
        assertNotNull(hop)
        assertEquals("https", hop!!.url.protocol)
    }

    @Test
    fun nonWebRedirectTargetsAreRejected() {
        val from = URL("https://example.com/a")
        assertNull(UrlSafety.redirect(from, "file:///etc/hosts", true))
        assertNull(UrlSafety.redirect(from, "javascript:alert(1)", true))
        assertNull(UrlSafety.redirect(from, "ftp://example.com/x", true))
        assertNull(UrlSafety.redirect(from, "content://x/y", true))
        assertNull(UrlSafety.redirect(from, null, true))
        assertNull(UrlSafety.redirect(from, "", true))
        assertNull(UrlSafety.redirect(from, "   ", true))
    }

    // ── источник сообщения моста паролей ──

    @Test
    fun sameOriginAcceptsSameSchemeHostPort() {
        assertTrue(UrlSafety.sameOrigin("https://example.com", "https://example.com/login?next=/"))
        assertTrue(UrlSafety.sameOrigin("https://Example.com", "https://example.com/x"))
        assertTrue(UrlSafety.sameOrigin("https://example.com:443", "https://example.com/x"))
        assertTrue(UrlSafety.sameOrigin("http://example.com", "http://example.com:80/x"))
    }

    @Test
    fun sameOriginRejectsOtherSchemeHostPort() {
        assertFalse(UrlSafety.sameOrigin("http://example.com", "https://example.com/x"))
        assertFalse(UrlSafety.sameOrigin("https://evil.example", "https://example.com/x"))
        assertFalse(UrlSafety.sameOrigin("https://example.com.evil.net", "https://example.com/x"))
        assertFalse(UrlSafety.sameOrigin("https://example.com:8443", "https://example.com/x"))
        assertFalse(UrlSafety.sameOrigin("https://sub.example.com", "https://example.com/x"))
    }

    @Test
    fun sameOriginRejectsOpaqueAndMissingValues() {
        assertFalse(UrlSafety.sameOrigin("null", "https://example.com"))
        assertFalse(UrlSafety.sameOrigin(null, "https://example.com"))
        assertFalse(UrlSafety.sameOrigin("https://example.com", null))
        assertFalse(UrlSafety.sameOrigin("", ""))
        assertFalse(UrlSafety.sameOrigin("file:///x", "file:///x"))
        assertFalse(UrlSafety.sameOrigin("about:blank", "about:blank"))
    }
}
