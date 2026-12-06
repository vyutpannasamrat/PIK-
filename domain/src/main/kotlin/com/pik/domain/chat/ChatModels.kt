package com.pik.domain.chat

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
    val plaintextBody: String, // Decrypted locally; server only sees ciphertext
    val deliveryState: MessageDeliveryState,
    val reactions: Map<String, PrimaryReaction> = emptyMap(),
    val createdAtEpochMs: Long,
)
