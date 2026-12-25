package com.pik.domain.chat

import kotlinx.serialization.Transient

enum class MessageDeliveryState {
    PENDING,
    SENT,
    DELIVERED,
    READ,
    FAILED,
}

/** Four primary expressive reactions with fading animations (AGENTS.md Section 2). */
enum class PrimaryReaction {
    HAPPY,
    SAD,
    ROSE,
    ANGRY,
}

enum class ChatThemeMode {
    DARK_UNIVERSE,
    CLEAN_LIGHT,
    PLAYFUL_CHAT,
    PERSONAL_UNIVERSE,
}

enum class NotificationMode {
    INSTANT,
    QUIET,
    WHILE_USING_PIK,
    SCHEDULED,
    PRIORITY,
    OFF,
}

data class ChatMessage(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val clientIdempotencyKey: String,
    val sequenceNumber: Long,
    @Transient val decryptedBody: String = "", // Local-only decrypted text; never serialized or persisted unencrypted (REM-061)
    val deliveryState: MessageDeliveryState,
    val reactions: Map<String, PrimaryReaction> = emptyMap(),
    val createdAtEpochMs: Long,
    val deletedForAll: Boolean = false,
    val replyToMessageId: String? = null,
    val editedAt: String? = null,
)

data class ChatMessagesPage(
    val messages: List<ChatMessage>,
    val hasMore: Boolean,
)

data class ChatConversation(
    val id: String,
    val members: List<String>,
    val updatedAt: String,
)

interface E2eeCipher {
    suspend fun ensureDevicePreKeysPublished(): Result<Unit>
    suspend fun establishSessionWithPeer(conversationId: String, peerUserId: String): Result<Unit>
    suspend fun encryptForConversation(conversationId: String, plaintext: String): Result<String>
    suspend fun decryptForConversation(conversationId: String, ciphertextBase64: String): Result<String>
}

interface ChatRepository {
    suspend fun listConversations(): Result<List<ChatConversation>>
    suspend fun getMessages(conversationId: String): Result<List<ChatMessage>>
    suspend fun getMessagesPage(
        conversationId: String,
        beforeSeq: Long? = null,
        limit: Int = 50,
    ): Result<ChatMessagesPage> = getMessages(conversationId).map { ChatMessagesPage(it, hasMore = false) }
    suspend fun sendMessage(
        conversationId: String,
        members: List<String>,
        clientIdempotencyKey: String,
        plaintext: String,
        replyToMessageId: String? = null,
    ): Result<ChatMessage>
    suspend fun sendEncryptedMessage(
        conversationId: String,
        members: List<String>,
        clientIdempotencyKey: String,
        ciphertextB64: String,
    ): Result<ChatMessage>
    suspend fun editMessage(
        conversationId: String,
        messageId: String,
        plaintext: String,
    ): Result<ChatMessage>
    suspend fun markDeliveryState(messageId: String, state: MessageDeliveryState): Result<ChatMessage>
    suspend fun reactToMessage(messageId: String, reaction: PrimaryReaction): Result<ChatMessage>
    suspend fun deleteMessage(messageId: String): Result<ChatMessage>
}

interface MediaUploadRepository {
    suspend fun authorizeAndUploadEncrypted(
        purpose: String,
        mimeType: String,
        ciphertext: ByteArray,
        idempotencyKey: String,
    ): Result<String>

    suspend fun deleteMedia(mediaId: String): Result<Unit>
}
