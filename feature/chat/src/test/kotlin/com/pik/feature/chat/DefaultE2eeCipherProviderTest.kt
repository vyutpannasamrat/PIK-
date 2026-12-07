package com.pik.feature.chat

import com.pik.domain.chat.E2eeCipher
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class DefaultE2eeCipherProviderTest {

    @Test
    fun `delegates encrypt and decrypt to shared E2eeCipher`() = runTest {
        val cipher = mockk<E2eeCipher>()
        coEvery { cipher.encryptForConversation("conv-1", "Hello Pik") } returns Result.success("cipher-b64")
        coEvery { cipher.decryptForConversation("conv-1", "cipher-b64") } returns Result.success("Hello Pik")

        val provider = DefaultE2eeCipherProvider(cipher)
        assertEquals("cipher-b64", provider.encryptForConversation("conv-1", "Hello Pik").getOrThrow())
        assertEquals("Hello Pik", provider.decryptForConversation("conv-1", "cipher-b64").getOrThrow())

        coVerify(exactly = 1) { cipher.encryptForConversation("conv-1", "Hello Pik") }
        coVerify(exactly = 1) { cipher.decryptForConversation("conv-1", "cipher-b64") }
    }
}
