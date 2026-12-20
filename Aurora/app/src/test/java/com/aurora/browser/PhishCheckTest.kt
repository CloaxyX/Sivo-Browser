package com.aurora.browser

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PhishCheckTest {
    private fun check(host: String, userInfo: String? = null, allowed: Set<String> = emptySet()) =
        PhishCheck.check(host, userInfo, allowed)

    // ── настоящие адреса не трогаем ──

    @Test
    fun realSitesAreNotFlagged() {
        assertNull(check("paypal.com"))
        assertNull(check("www.google.com"))
        assertNull(check("accounts.google.com"))
        assertNull(check("mail.yandex.ru"))
        assertNull(check("example.com"))
        assertNull(check("my-shop.co.uk"))
        assertNull(check("a.b.c.d.example.com"))
    }

    @Test
    fun localAndNumericHostsAreNotFlagged() {
        assertNull(check("localhost"))
        assertNull(check("printer.local"))
        assertNull(check("192.168.1.1"))
    }

    @Test
    fun safeListAndUserAllowedSitesAreNotFlagged() {
        assertNull(check("google-analytics.com"))
        assertNotNull(check("paypal.com.evil.net"))
        assertNull(check("paypal.com.evil.net", allowed = setOf("evil.net")))
    }

    // ── подделки ──

    @Test
    fun brandHiddenInSubdomainIsFlagged() {
        val why = check("paypal.com.evil.net")
        assertNotNull(why)
        assertTrue(why!!.contains("evil.net"))
    }

    @Test
    fun brandWithHyphenIsFlagged() {
        assertNotNull(check("login-paypal.com"))
    }

    @Test
    fun brandWithKeywordIsFlagged() {
        assertNotNull(check("paypalsecure.com"))
    }

    @Test
    fun oneLetterTypoIsFlagged() {
        val why = check("paypa1.com")
        assertNotNull(why)
        assertTrue(why!!.contains("одной буквой"))
    }

    @Test
    fun mixedAlphabetsInPunycodeAreFlagged() {
        // «pаypal» с кириллической «а»
        val why = check("xn--pypal-4ve.com")
        assertNotNull(why)
        assertTrue(why!!.contains("разных алфавитов"))
    }

    @Test
    fun userInfoWithDomainIsFlagged() {
        val why = check("evil.net", userInfo = "paypal.com")
        assertNotNull(why)
        assertTrue(why!!.contains("@"))
        assertNull(check("evil.net", userInfo = "user"))
    }

    @Test
    fun longHostWithLoginWordsIsFlagged() {
        val why = check("secure.login.a.b.evil.net")
        assertNotNull(why)
        assertTrue(why!!.contains("длинный"))
    }

    // ── вспомогательное ──

    @Test
    fun registrableDomain() {
        assertEquals("example.com", PhishCheck.regDomain("www.example.com"))
        assertEquals("example.co.uk", PhishCheck.regDomain("a.b.example.co.uk"))
        assertEquals("example.com", PhishCheck.regDomain("example.com."))
        assertEquals("example.com", PhishCheck.regDomain("EXAMPLE.COM"))
        assertEquals("localhost", PhishCheck.regDomain("localhost"))
    }
}
