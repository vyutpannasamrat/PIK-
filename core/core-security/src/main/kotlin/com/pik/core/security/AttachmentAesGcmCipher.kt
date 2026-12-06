package com.pik.core.security

import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * Per-attachment AES-256-GCM cipher with explicit SecureRandom 96-bit nonce,
 * AAD metadata binding (attachmentId + conversationId), and Keystore key wrapping (SEC-06 / REM-018 / REM-019).
 */
object AttachmentAesGcmCipher {
    private const val TRANSFORMATION = "AES/GCM/NoPadding"
    private const val NONCE_BYTES = 12
    private const val TAG_BITS = 128
    private const val ATTACHMENT_WRAP_ALIAS = "pik_attachment_wrap_key"
    private val secureRandom = SecureRandom()

    fun generateAttachmentKey(): SecretKey {
        val generator = KeyGenerator.getInstance("AES")
        generator.init(256, secureRandom)
        return generator.generateKey()
    }

    fun wrapAttachmentKey(
        attachmentKey: SecretKey,
        keystoreCryptoManager: KeystoreCryptoManager,
    ): ByteArray {
        return keystoreCryptoManager.encrypt(ATTACHMENT_WRAP_ALIAS, attachmentKey.encoded)
    }

    fun unwrapAttachmentKey(
        wrappedKey: ByteArray,
        keystoreCryptoManager: KeystoreCryptoManager,
    ): SecretKey {
        val raw = keystoreCryptoManager.decrypt(ATTACHMENT_WRAP_ALIAS, wrappedKey)
        return try {
            SecretKeySpec(raw, "AES")
        } finally {
            raw.fill(0)
        }
    }

    fun encrypt(
        plaintext: ByteArray,
        key: SecretKey,
        attachmentId: String,
        conversationId: String,
    ): ByteArray {
        val nonce = ByteArray(NONCE_BYTES).also { secureRandom.nextBytes(it) }
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.ENCRYPT_MODE, key, GCMParameterSpec(TAG_BITS, nonce))
        cipher.updateAAD("$attachmentId|$conversationId".toByteArray(Charsets.UTF_8))
        return nonce + cipher.doFinal(plaintext)
    }

    fun decrypt(
        nonceAndCiphertext: ByteArray,
        key: SecretKey,
        attachmentId: String,
        conversationId: String,
    ): ByteArray {
        require(nonceAndCiphertext.size > NONCE_BYTES) { "Ciphertext too short" }
        val nonce = nonceAndCiphertext.copyOfRange(0, NONCE_BYTES)
        val ciphertext = nonceAndCiphertext.copyOfRange(NONCE_BYTES, nonceAndCiphertext.size)
        val cipher = Cipher.getInstance(TRANSFORMATION)
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(TAG_BITS, nonce))
        cipher.updateAAD("$attachmentId|$conversationId".toByteArray(Charsets.UTF_8))
        return cipher.doFinal(ciphertext)
    }
}
