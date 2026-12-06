package com.pik.feature.chat

import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.MessageDeliveryState
import com.pik.domain.chat.PrimaryReaction
import org.junit.Assert.assertEquals
import org.junit.Test

class ChatMessageStateMachineTest {
    @Test
    fun `deduplicates by clientIdempotencyKey and sorts by sequenceNumber`() {
        val m1 = ChatMessage("id1", "c1", "u1", "k1", 2L, "Second", MessageDeliveryState.SENT, emptyMap(), 200L)
        val m2 = ChatMessage("id2", "c1", "u2", "k2", 1L, "First", MessageDeliveryState.DELIVERED, emptyMap(), 100L)
        val m1Updated = m1.copy(deliveryState = MessageDeliveryState.READ)

        val list = ChatMessageStateMachine.upsertMessage(listOf(m1, m2), m1Updated)
        assertEquals(listOf("First", "Second"), list.map { it.plaintextBody })
        assertEquals(MessageDeliveryState.READ, list[1].deliveryState)
    }

    @Test
    fun `enforces valid delivery state transitions and 4 primary reactions`() {
        assertEquals(
            MessageDeliveryState.SENT,
            ChatMessageStateMachine.transitionState(MessageDeliveryState.PENDING, MessageDeliveryState.SENT),
        )
        assertEquals(
            MessageDeliveryState.READ,
            ChatMessageStateMachine.transitionState(MessageDeliveryState.READ, MessageDeliveryState.PENDING),
        )

        val msg = ChatMessage("id1", "c1", "u1", "k1", 1L, "Hi", MessageDeliveryState.SENT, emptyMap(), 100L)
        val reacted = ChatMessageStateMachine.applyReaction(msg, "u2", PrimaryReaction.ROSE)
        assertEquals(PrimaryReaction.ROSE, reacted.reactions["u2"])
    }
}
