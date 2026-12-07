package com.pik.core.security

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import javax.crypto.AEADBadTagException

class SecurityHardeningTest {

    @Test
    fun `KeystoreCryptoManager generateGcmIv produces 12-byte non-zero distinct IVs`() {
        val iv1 = KeystoreCryptoManager.generateGcmIv()
        val iv2 = KeystoreCryptoManager.generateGcmIv()
        assertEquals(12, iv1.size)
        assertEquals(12, iv2.size)
        assertTrue(iv1.any { it != 0.toByte() })
        assertTrue(iv2.any { it != 0.toByte() })
        assertFalse(iv1.contentEquals(iv2))
    }

    @Test
    fun `AttachmentAesGcmCipher enforces 12-byte nonce and rejects tampered AAD`() {
        val key = AttachmentAesGcmCipher.generateAttachmentKey()
        val plaintext = "pik-e2ee-media-payload".toByteArray(Charsets.UTF_8)
        val encrypted = AttachmentAesGcmCipher.encrypt(plaintext, key, "att-1", "conv-1")

        val nonce = encrypted.copyOfRange(0, 12)
        assertTrue(nonce.any { it != 0.toByte() })

        val decrypted = AttachmentAesGcmCipher.decrypt(encrypted, key, "att-1", "conv-1")
        assertArrayEquals(plaintext, decrypted)

        assertThrows(AEADBadTagException::class.java) {
            AttachmentAesGcmCipher.decrypt(encrypted, key, "att-1", "conv-tampered")
        }
    }
}
