package com.aurora.browser

import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/**
 * Шифрование аккаунта. Не зависит от Android, поэтому его проверяют обычные unit-тесты (app/src/test).
 *
 * Формат: "SIVO1" + соль (16 байт) + IV (12 байт) + шифртекст AES-256-GCM (с тегом 16 байт).
 * Ключ: PBKDF2-HMAC-SHA256 от пароля, 200 000 итераций.
 */
internal object AccountCrypto {
    const val MAGIC = "SIVO1"
    private const val SALT_LEN = 16
    private const val IV_LEN = 12
    private const val TAG_LEN = 16

    fun deriveKey(pass: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(pass.toCharArray(), salt, 200_000, 256)
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
    }

    fun seal(key: ByteArray, salt: ByteArray, plain: ByteArray): ByteArray {
        val iv = ByteArray(IV_LEN)
        SecureRandom().nextBytes(iv)
        val c = Cipher.getInstance("AES/GCM/NoPadding")
        c.init(Cipher.ENCRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, iv))
        return MAGIC.toByteArray() + salt + iv + c.doFinal(plain)
    }

    /** null, если ключ неверный или данные изменены. */
    fun unseal(key: ByteArray, data: ByteArray): ByteArray? {
        return try {
            if (!isSivo(data)) return null
            val off = MAGIC.length + SALT_LEN
            val iv = data.copyOfRange(off, off + IV_LEN)
            val c = Cipher.getInstance("AES/GCM/NoPadding")
            c.init(Cipher.DECRYPT_MODE, SecretKeySpec(key, "AES"), GCMParameterSpec(128, iv))
            c.doFinal(data, off + IV_LEN, data.size - off - IV_LEN)
        } catch (_: Exception) {
            null
        }
    }

    fun isSivo(d: ByteArray): Boolean =
        d.size > MAGIC.length + SALT_LEN + IV_LEN + TAG_LEN && String(d, 0, MAGIC.length) == MAGIC

    fun saltOf(d: ByteArray): ByteArray = d.copyOfRange(MAGIC.length, MAGIC.length + SALT_LEN)

    /** Значение для входа на сервер. Отдельная соль и меньше итераций: ключ шифрования из него получить нельзя. */
    fun authSecret(user: String, pass: String): String {
        val salt = ("sivo-auth:" + user.trim().lowercase()).toByteArray(Charsets.UTF_8)
        val spec = PBEKeySpec(pass.toCharArray(), salt, 100_000, 256)
        val k = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
        return k.joinToString("") { String.format("%02x", it) }
    }
}
