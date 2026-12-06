package com.pik.feature.chat

import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.MessageDeliveryState
import com.pik.domain.chat.PrimaryReaction

/**
 * Deterministic, idempotent message state reducer for Pik Chat (F-08 / F-22 Phase 1).
 * Enforces PENDING -> SENT -> DELIVERED -> READ (+ FAILED retry), sequence ordering,
 * and clientIdempotencyKey deduplication.
 */
object ChatMessageStateMachine {

    fun upsertMessage(existing: List<ChatMessage>, incoming: ChatMessage): List<ChatMessage> {
        val withoutDuplicate = existing.filterNot {
            it.id == incoming.id || it.clientIdempotencyKey == incoming.clientIdempotencyKey
        }
        return (withoutDuplicate + incoming).sortedWith(
            compareBy<ChatMessage> { it.sequenceNumber }.thenBy { it.createdAtEpochMs },
        )
    }

    fun transitionState(
        current: MessageDeliveryState,
        target: MessageDeliveryState,
    ): MessageDeliveryState {
        val allowed = when (current) {
            MessageDeliveryState.PENDING -> setOf(MessageDeliveryState.SENT, MessageDeliveryState.FAILED)
            MessageDeliveryState.SENT -> setOf(MessageDeliveryState.DELIVERED, MessageDeliveryState.READ)
            MessageDeliveryState.DELIVERED -> setOf(MessageDeliveryState.READ)
            MessageDeliveryState.READ -> emptySet()
            MessageDeliveryState.FAILED -> setOf(MessageDeliveryState.PENDING)
        }
        return if (target in allowed) target else current
    }

    fun applyReaction(
        message: ChatMessage,
        userId: String,
        reaction: PrimaryReaction?,
    ): ChatMessage {
        val updated = message.reactions.toMutableMap()
        if (reaction == null) {
            updated.remove(userId)
        } else {
            updated[userId] = reaction
        }
        return message.copy(reactions = updated)
    }
}
