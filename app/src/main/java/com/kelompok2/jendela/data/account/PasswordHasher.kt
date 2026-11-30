package com.kelompok2.jendela.data.account

import android.util.Base64
import java.security.MessageDigest
import java.security.SecureRandom
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

object PasswordHasher {
    private const val ITERATIONS = 210_000
    private const val KEY_LENGTH_BITS = 256

    fun createSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
    }

    fun hash(password: String, salt: String): String {
        val saltBytes = Base64.decode(salt, Base64.NO_WRAP)
        val specification = PBEKeySpec(
            password.toCharArray(),
            saltBytes,
            ITERATIONS,
            KEY_LENGTH_BITS
        )

        return try {
            val bytes = SecretKeyFactory
                .getInstance("PBKDF2WithHmacSHA1")
                .generateSecret(specification)
                .encoded
            Base64.encodeToString(bytes, Base64.NO_WRAP)
        } finally {
            specification.clearPassword()
        }
    }

    fun matches(password: String, salt: String, expectedHash: String): Boolean {
        val actual = Base64.decode(hash(password, salt), Base64.NO_WRAP)
        val expected = Base64.decode(expectedHash, Base64.NO_WRAP)
        return MessageDigest.isEqual(actual, expected)
    }
}