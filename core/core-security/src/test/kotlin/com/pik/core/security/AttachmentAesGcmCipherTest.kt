package com.pik.core.security

import org.junit.Assert.assertArrayEquals
import org.junit.Test
import javax.crypto.AEADBadTagException

class AttachmentAesGcmCipherTest {
    @Test
    fun `encrypts and decrypts with AAD binding and rejects tampered metadata`() {
        val key = AttachmentAesGcmCipher.generateAttachmentKey()
        val plaintext = "pik-e2ee-photo-bytes".toByteArray()

        val encrypted = AttachmentAesGcmCipher.encrypt(plaintext, key, "att-1", "conv-1")
        val decrypted = AttachmentAesGcmCipher.decrypt(encrypted, key, "att-1", "conv-1")
        assertArrayEquals(plaintext, decrypted)

        var rejected = false
        try {
            AttachmentAesGcmCipher.decrypt(encrypted, key, "att-1", "wrong-conv")
        } catch (_: AEADBadTagException) {
            rejected = true
        }
        org.junit.Assert.assertTrue(rejected)
    }
}
