package com.pik.core.security

import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * Per-attachment AES-256-GCM cipher with explicit SecureRandom 96-bit nonce and
 * AAD metadata binding (attachmentId + conversationId) per REM-019 / NG-05.
 */
object AttachmentAesGcmCipher {
    private const val TRANSFORMATION = "AES/GCM/NoPadding"
    private const val NONCE_BYTES = 12
    private const val TAG_BITS = 128
    private val secureRandom = SecureRandom()

    fun generateAttachmentKey(): SecretKey {
        val generator = KeyGenerator.getInstance("AES")
        generator.init(256)
        return generator.generateKey()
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
