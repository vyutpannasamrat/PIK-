package com.pik.feature.chat

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Test
import javax.crypto.AEADBadTagException

class DefaultE2eeCipherProviderTest {

    @Test
    fun `HKDF-SHA256 ratchet step derives distinct chain and message keys across counters`() {
        val initialChain = ByteArray(32) { (it + 1).toByte() }
        val (chain1, msgKey1) = DefaultE2eeCipherProvider.ratchetStep(initialChain, 0L)
        val (chain2, msgKey2) = DefaultE2eeCipherProvider.ratchetStep(chain1, 1L)

        assertFalse(msgKey1.contentEquals(msgKey2))
        assertFalse(chain1.contentEquals(chain2))
        assertEquals(32, msgKey1.size)
        assertEquals(32, msgKey2.size)
    }

    @Test
    fun `AES-256-GCM encrypt and decrypt round-trip with AAD verification`() {
        val key = ByteArray(32) { (it + 7).toByte() }
        val aad = "conv-1|0".toByteArray(Charsets.UTF_8)
        val plaintext = "Hello Pik E2EE".toByteArray(Charsets.UTF_8)

        val encrypted = DefaultE2eeCipherProvider.aesGcmEncrypt(plaintext, key, aad)
        val decrypted = DefaultE2eeCipherProvider.aesGcmDecrypt(encrypted, key, aad)
        assertEquals("Hello Pik E2EE", String(decrypted, Charsets.UTF_8))

        assertThrows(AEADBadTagException::class.java) {
            DefaultE2eeCipherProvider.aesGcmDecrypt(encrypted, key, "conv-other|0".toByteArray(Charsets.UTF_8))
        }
    }
}
