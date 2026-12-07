package com.pik.feature.chat

import com.pik.domain.chat.E2eeCipher
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Feature-layer adapter delegating E2EE operations to the shared [E2eeCipher] in :data (ADR-038 / REM-001).
 */
@Singleton
class DefaultE2eeCipherProvider @Inject constructor(
    private val e2eeCipher: E2eeCipher,
) : E2eeCipherProvider {

    override suspend fun encryptForConversation(conversationId: String, plaintext: String): Result<String> =
        e2eeCipher.encryptForConversation(conversationId, plaintext)

    override suspend fun decryptForConversation(conversationId: String, ciphertextBase64: String): Result<String> =
        e2eeCipher.decryptForConversation(conversationId, ciphertextBase64)
}
