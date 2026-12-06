package com.pik.feature.chat

import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatThemeMode
import com.pik.domain.chat.NotificationMode
import com.pik.domain.chat.PrimaryReaction

/**
 * E2EE transport contract (ADR-018: E2EE by default for 1:1 & group chats).
 * Server only stores ciphertextBase64; plaintext never leaves the device unencrypted.
 */
interface E2eeCipherProvider {
    suspend fun encryptForConversation(conversationId: String, plaintext: String): Result<String>
    suspend fun decryptForConversation(conversationId: String, ciphertextBase64: String): Result<String>
}

interface ChatRepository {
    suspend fun sendEncryptedMessage(
        conversationId: String,
        clientIdempotencyKey: String,
        ciphertextBase64: String,
    ): Result<ChatMessage>

    suspend fun setNotificationMode(conversationId: String, mode: NotificationMode): Result<Unit>
}

data class ChatThreadUiModel(
    val conversationId: String,
    val messages: List<ChatMessage> = emptyList(),
    val draftText: String = "",
    val themeMode: ChatThemeMode = ChatThemeMode.DARK_UNIVERSE,
    val notificationMode: NotificationMode = NotificationMode.INSTANT,
)

fun ChatThreadUiModel.withReaction(
    messageId: String,
    userId: String,
    reaction: PrimaryReaction?,
): ChatThreadUiModel {
    return copy(
        messages = messages.map { msg ->
            if (msg.id == messageId) ChatMessageStateMachine.applyReaction(msg, userId, reaction) else msg
        },
    )
}
