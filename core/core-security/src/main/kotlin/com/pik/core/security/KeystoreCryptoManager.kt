package com.pik.core.security

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.security.keystore.StrongBoxUnavailableException
import dagger.hilt.android.qualifiers.ApplicationContext
import java.security.KeyStore
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Hardware-backed Android Keystore / StrongBox AEAD key manager (OWASP MASVS-CRYPTO).
 * Gracefully falls back to TEE/Keystore when StrongBoxUnavailableException is thrown.
 * Uses fixed-size payload format: [12-byte GCM IV][ciphertext + 16-byte tag] (SEC-05 / Report 5).
 */
@Singleton
class KeystoreCryptoManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val keyStore: KeyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply { load(null) }

    fun encrypt(alias: String, plaintext: ByteArray, aad: ByteArray? = null): ByteArray {
        val secretKey = getOrCreateAesKey(alias)
        val iv = generateGcmIv()
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, GCMParameterSpec(GCM_TAG_BITS, iv))
        if (aad != null && aad.isNotEmpty()) {
            cipher.updateAAD(aad)
        }
        val ciphertext = cipher.doFinal(plaintext)
        return iv + ciphertext
    }

    fun decrypt(alias: String, payload: ByteArray, aad: ByteArray? = null): ByteArray {
        require(payload.size > GCM_IV_BYTES + GCM_TAG_BYTES) { "Invalid encrypted payload" }
        val iv = payload.copyOfRange(0, GCM_IV_BYTES)
        val ciphertext = payload.copyOfRange(GCM_IV_BYTES, payload.size)
        val secretKey = getOrCreateAesKey(alias)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, secretKey, GCMParameterSpec(GCM_TAG_BITS, iv))
        if (aad != null && aad.isNotEmpty()) {
            cipher.updateAAD(aad)
        }
        return cipher.doFinal(ciphertext)
    }

    fun generateRandomBytes(length: Int = 32): ByteArray {
        return ByteArray(length).also { SecureRandom().nextBytes(it) }
    }

    private fun getOrCreateAesKey(alias: String): SecretKey {
        val existing = (keyStore.getEntry(alias, null) as? KeyStore.SecretKeyEntry)?.secretKey
        if (existing != null) return existing

        val hasStrongBox = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P &&
            context.packageManager.hasSystemFeature(PackageManager.FEATURE_STRONGBOX_KEYSTORE)

        return if (hasStrongBox) {
            try {
                generateAesKey(alias, requireStrongBox = true)
            } catch (_: StrongBoxUnavailableException) {
                generateAesKey(alias, requireStrongBox = false)
            }
        } else {
            generateAesKey(alias, requireStrongBox = false)
        }
    }

    private fun generateAesKey(alias: String, requireStrongBox: Boolean): SecretKey {
        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, ANDROID_KEYSTORE)
        val builder = KeyGenParameterSpec.Builder(
            alias,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT,
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setRandomizedEncryptionRequired(false)
            .setKeySize(256)

        if (requireStrongBox && Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            builder.setIsStrongBoxBacked(true)
        }

        generator.init(builder.build())
        return generator.generateKey()
    }

    companion object {
        private const val ANDROID_KEYSTORE = "AndroidKeyStore"
        private const val TRANSFORMATION = "AES/GCM/NoPadding"
        private const val GCM_IV_BYTES = 12
        private const val GCM_TAG_BYTES = 16
        private const val GCM_TAG_BITS = 128
        private val secureRandom = SecureRandom()

        fun generateGcmIv(): ByteArray {
            val iv = ByteArray(GCM_IV_BYTES)
            secureRandom.nextBytes(iv)
            require(iv.any { it != 0.toByte() }) { "Generated GCM IV must not be all zeros" }
            return iv
        }
    }
}
