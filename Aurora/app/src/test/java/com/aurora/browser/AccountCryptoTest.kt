package com.aurora.browser

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AccountCryptoTest {
    private val salt = ByteArray(16) { it.toByte() }
    private val plain = "пароли, карты и история".toByteArray(Charsets.UTF_8)

    @Test
    fun roundTrip() {
        val key = AccountCrypto.deriveKey("correct horse battery", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        assertArrayEquals(plain, AccountCrypto.unseal(key, sealed))
    }

    @Test
    fun wrongPasswordDoesNotDecrypt() {
        val sealed = AccountCrypto.seal(AccountCrypto.deriveKey("one", salt), salt, plain)
        assertNull(AccountCrypto.unseal(AccountCrypto.deriveKey("two", salt), sealed))
    }

    @Test
    fun tamperedCiphertextIsRejected() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        sealed[sealed.size - 5] = (sealed[sealed.size - 5].toInt() xor 1).toByte()
        assertNull(AccountCrypto.unseal(key, sealed))
    }

    @Test
    fun truncatedDataIsRejected() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        assertNull(AccountCrypto.unseal(key, sealed.copyOf(20)))
        assertNull(AccountCrypto.unseal(key, ByteArray(0)))
    }

    @Test
    fun everySealUsesNewIv() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val a = AccountCrypto.seal(key, salt, plain)
        val b = AccountCrypto.seal(key, salt, plain)
        assertFalse(a.contentEquals(b))
    }

    @Test
    fun formatHeaderAndSalt() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        assertEquals("SIVO1", String(sealed, 0, 5))
        assertTrue(AccountCrypto.isSivo(sealed))
        assertArrayEquals(salt, AccountCrypto.saltOf(sealed))
        assertFalse(AccountCrypto.isSivo("not a sivo file at all, just text".toByteArray()))
        assertFalse(AccountCrypto.isSivo(ByteArray(0)))
    }

    @Test
    fun keyDependsOnSaltAndPassword() {
        val k1 = AccountCrypto.deriveKey("pass", salt)
        val k2 = AccountCrypto.deriveKey("pass", ByteArray(16) { 9 })
        val k3 = AccountCrypto.deriveKey("pass2", salt)
        assertEquals(32, k1.size)
        assertFalse(k1.contentEquals(k2))
        assertFalse(k1.contentEquals(k3))
        assertArrayEquals(k1, AccountCrypto.deriveKey("pass", salt))
    }

    @Test
    fun authSecretIsStableAndCaseInsensitiveForUser() {
        val a = AccountCrypto.authSecret("Alice", "long password 123")
        val b = AccountCrypto.authSecret(" alice ", "long password 123")
        assertEquals(a, b)
        assertEquals(64, a.length)
        assertTrue(a.all { it in '0'..'9' || it in 'a'..'f' })
    }

    @Test
    fun authSecretDiffersByUserAndPassword() {
        val base = AccountCrypto.authSecret("alice", "long password 123")
        assertNotEquals(base, AccountCrypto.authSecret("bob", "long password 123"))
        assertNotEquals(base, AccountCrypto.authSecret("alice", "long password 124"))
    }

    @Test
    fun authSecretCannotBeUsedAsEncryptionKey() {
        // значение для входа уходит на сервер: оно не должно совпадать с ключом шифрования
        val secret = AccountCrypto.authSecret("alice", "long password 123")
        val key = AccountCrypto.deriveKey("long password 123", salt)
        val keyHex = key.joinToString("") { String.format("%02x", it) }
        assertNotNull(secret)
        assertNotEquals(keyHex, secret)
    }

    @Test
    fun wrongMagicIsRejected() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        sealed[0] = 'X'.code.toByte()
        assertFalse(AccountCrypto.isSivo(sealed))
        assertNull(AccountCrypto.unseal(key, sealed))
    }

    @Test
    fun tamperedIvIsRejected() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        val ivPos = "SIVO1".length + 16
        sealed[ivPos] = (sealed[ivPos].toInt() xor 1).toByte()
        assertNull(AccountCrypto.unseal(key, sealed))
    }

    @Test
    fun everySingleByteFlipIsRejected() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        // соль (байты 5..20) в расшифровке не участвует: её подмена ловится на ключе, поэтому проверяем всё остальное
        for (i in sealed.indices) {
            if (i in 5 until 21) continue
            val copy = sealed.copyOf()
            copy[i] = (copy[i].toInt() xor 1).toByte()
            assertNull("байт $i", AccountCrypto.unseal(key, copy))
        }
    }

    @Test
    fun tamperedSaltGivesDifferentKeyAndFails() {
        val key = AccountCrypto.deriveKey("pass", salt)
        val sealed = AccountCrypto.seal(key, salt, plain)
        sealed[6] = (sealed[6].toInt() xor 1).toByte()
        val newKey = AccountCrypto.deriveKey("pass", AccountCrypto.saltOf(sealed))
        assertNull(AccountCrypto.unseal(newKey, sealed))
    }

    @Test
    fun garbageInputNeverThrows() {
        val key = AccountCrypto.deriveKey("pass", salt)
        assertNull(AccountCrypto.unseal(key, ByteArray(200) { it.toByte() }))
        assertNull(AccountCrypto.unseal(key, "SIVO1".toByteArray()))
        assertNull(AccountCrypto.unseal(key, ("SIVO1" + "x".repeat(100)).toByteArray()))
    }
}
