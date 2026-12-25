package com.pik.data.chat

import com.pik.core.database.E2eeKeyDao
import com.pik.core.database.E2eePreKeyEntity
import com.pik.core.database.E2eeSessionEntity
import com.pik.core.database.UserSessionDao
import com.pik.core.database.UserSessionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import com.pik.core.network.ApiEnvelopeDto
import com.pik.core.network.ChatMessageDto
import com.pik.core.network.ChatMessagesPayloadDto
import com.pik.core.network.PikApiService
import com.pik.core.network.PreKeyBundleDto
import com.pik.core.network.SendChatMessageRequestDto
import com.pik.core.network.UploadPreKeyBundleRequestDto
import com.pik.core.network.UploadPreKeyBundleResponseDto
import com.pik.core.security.KeystoreCryptoManager
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Base64
import javax.crypto.AEADBadTagException

class DefaultE2eeCipherTest {

    @Test
    fun `HKDF-SHA256 ratchet step derives distinct chain and message keys across counters`() {
        val initialChain = ByteArray(32) { (it + 1).toByte() }
        val (chain1, msgKey1) = DefaultE2eeCipher.ratchetStep(initialChain, 0L)
        val (chain2, msgKey2) = DefaultE2eeCipher.ratchetStep(chain1, 1L)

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

        val encrypted = DefaultE2eeCipher.aesGcmEncrypt(plaintext, key, aad)
        val decrypted = DefaultE2eeCipher.aesGcmDecrypt(encrypted, key, aad)
        assertEquals("Hello Pik E2EE", String(decrypted, Charsets.UTF_8))

        assertThrows(AEADBadTagException::class.java) {
            DefaultE2eeCipher.aesGcmDecrypt(encrypted, key, "conv-other|0".toByteArray(Charsets.UTF_8))
        }
    }

    @Test
    fun `EC P-256 ECDSA signature verification and ECDH key agreement match across peers`() {
        val alice = DefaultE2eeCipher.generateEcKeyPair()
        val bobId = DefaultE2eeCipher.generateEcKeyPair()
        val bobSpk = DefaultE2eeCipher.generateEcKeyPair()

        val sig = DefaultE2eeCipher.signEcdsa(bobId.private, bobSpk.public.encoded)
        assertTrue(DefaultE2eeCipher.verifyEcdsa(bobId.public, bobSpk.public.encoded, sig))
        assertFalse(DefaultE2eeCipher.verifyEcdsa(alice.public, bobSpk.public.encoded, sig))

        val secretA = DefaultE2eeCipher.ecdhSharedSecret(alice.private, bobSpk.public)
        val secretB = DefaultE2eeCipher.ecdhSharedSecret(bobSpk.private, alice.public)
        assertArrayEquals(secretA, secretB)
    }

    @Test
    fun `DefaultChatRepository encrypts outgoing message with prekey bundle and decrypts incoming ciphertext`() = runTest {
        val sessions = mutableMapOf<String, E2eeSessionEntity>()
        val preKeys = mutableListOf<E2eePreKeyEntity>()
        val dao = object : E2eeKeyDao {
            override suspend fun upsertSession(session: E2eeSessionEntity) {
                sessions[session.conversationId] = session
            }
            override suspend fun getSession(conversationId: String): E2eeSessionEntity? = sessions[conversationId]
            override suspend fun upsertPreKey(preKey: E2eePreKeyEntity) {
                preKeys.add(preKey)
            }
            override suspend fun getUnusedPreKey(): E2eePreKeyEntity? = preKeys.firstOrNull { !it.isUsed }
            override suspend fun markPreKeyUsed(keyId: String) {}
            override suspend fun clearAllSessions() {
                sessions.clear()
            }
        }

        val keystore = mockk<KeystoreCryptoManager>()
        every { keystore.encrypt(any(), any(), any()) } answers { secondArg<ByteArray>().copyOf() }
        every { keystore.decrypt(any(), any(), any()) } answers { secondArg<ByteArray>().copyOf() }
        every { keystore.generateRandomBytes(any()) } answers { ByteArray(firstArg()) { (it + 3).toByte() } }

        val peerId = DefaultE2eeCipher.generateEcKeyPair()
        val peerSpk = DefaultE2eeCipher.generateEcKeyPair()
        val peerOpk = DefaultE2eeCipher.generateEcKeyPair()
        val peerSig = DefaultE2eeCipher.signEcdsa(peerId.private, peerSpk.public.encoded)

        val apiService = mockk<PikApiService>()
        coEvery { apiService.uploadPreKeyBundle(any()) } returns ApiEnvelopeDto(
            data = UploadPreKeyBundleResponseDto(uploaded = true, availableOneTimePreKeys = 5),
            correlationId = "corr-1",
        )
        coEvery { apiService.fetchPreKeyBundle("u2") } returns ApiEnvelopeDto(
            data = PreKeyBundleDto(
                userId = "u2",
                identityKeyPublicB64 = Base64.getEncoder().encodeToString(peerId.public.encoded),
                signedPreKeyPublicB64 = Base64.getEncoder().encodeToString(peerSpk.public.encoded),
                signedPreKeySignatureB64 = Base64.getEncoder().encodeToString(peerSig),
                oneTimePreKey = Base64.getEncoder().encodeToString(peerOpk.public.encoded),
            ),
            correlationId = "corr-2",
        )

        val sentSlot = slot<SendChatMessageRequestDto>()
        coEvery { apiService.sendChatMessage(capture(sentSlot)) } answers {
            val req = sentSlot.captured
            ApiEnvelopeDto(
                data = ChatMessageDto(
                    id = "msg-1",
                    conversationId = req.conversationId,
                    senderId = "u1",
                    clientIdempotencyKey = req.clientIdempotencyKey,
                    sequenceNumber = 1L,
                    ciphertextB64 = req.ciphertextB64,
                ),
                correlationId = "corr-3",
            )
        }

        val sessionDao = object : UserSessionDao {
            override suspend fun upsert(session: UserSessionEntity) {}
            override suspend fun getLatest(): UserSessionEntity? = UserSessionEntity(
                userId = "u1",
                displayName = "Alice",
                activeMode = "FRIENDS",
                isAgeVerified = true,
                updatedAtEpochMs = 1L,
            )
            override fun observeLatest(): Flow<UserSessionEntity?> = flowOf(null)
            override suspend fun clearAll() {}
        }
        val cipher = DefaultE2eeCipher(dao, keystore, apiService)
        val repo = DefaultChatRepository(apiService, cipher, sessionDao)

        val sent = repo.sendMessage("conv-e2ee", listOf("u1", "u2"), "idem-1", "Secret Pik Hello").getOrThrow()
        assertEquals("Secret Pik Hello", sent.decryptedBody)
        assertNotEquals(
            Base64.getEncoder().encodeToString("Secret Pik Hello".toByteArray()),
            sentSlot.captured.ciphertextB64,
        )
        coVerify(exactly = 1) { apiService.uploadPreKeyBundle(any<UploadPreKeyBundleRequestDto>()) }
        coVerify(exactly = 1) { apiService.fetchPreKeyBundle("u2") }

        // Simulate receiving a message encrypted for the conversation's recvChainKey
        val session = sessions["conv-e2ee"]!!
        val recvKey = Base64.getDecoder().decode(session.recvChainKeyWrappedB64)
        val (recvKey1, msgKey0) = DefaultE2eeCipher.ratchetStep(recvKey, 0L)
        val rawEnc0 = DefaultE2eeCipher.aesGcmEncrypt(
            "Direct check".toByteArray(),
            msgKey0,
            "conv-e2ee|0".toByteArray(),
        )
        val wireB640 = Base64.getEncoder().encodeToString(
            java.nio.ByteBuffer.allocate(8 + rawEnc0.size).putLong(0L).put(rawEnc0).array(),
        )
        val res0 = cipher.decryptForConversation("conv-e2ee", wireB640)
        if (res0.isFailure) {
            throw AssertionError(
                "decrypt failed: ${res0.exceptionOrNull()} | recvCounter=${sessions["conv-e2ee"]?.recvCounter} | sameWrapped=${sessions["conv-e2ee"]?.recvChainKeyWrappedB64 == session.recvChainKeyWrappedB64}",
                res0.exceptionOrNull(),
            )
        }
        assertEquals("Direct check", res0.getOrThrow())

        val (_, msgKey1) = DefaultE2eeCipher.ratchetStep(recvKey1, 1L)
        val rawEnc = DefaultE2eeCipher.aesGcmEncrypt(
            "Reply from u2".toByteArray(),
            msgKey1,
            "conv-e2ee|1".toByteArray(),
        )
        val wireB64 = Base64.getEncoder().encodeToString(
            java.nio.ByteBuffer.allocate(8 + rawEnc.size).putLong(1L).put(rawEnc).array(),
        )
        coEvery { apiService.getChatMessages("conv-e2ee", null, 50) } returns ApiEnvelopeDto(
            data = ChatMessagesPayloadDto(
                conversationId = "conv-e2ee",
                messages = listOf(
                    ChatMessageDto("msg-2", "conv-e2ee", "u2", "idem-2", 2L, wireB64),
                ),
            ),
            correlationId = "corr-4",
        )
        val fetched = repo.getMessages("conv-e2ee").getOrThrow()
        assertEquals("Reply from u2", fetched.single().decryptedBody)
    }
}
