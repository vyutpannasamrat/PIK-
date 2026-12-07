package com.pik.core.notifications

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PikFirebaseMessagingServiceTest {

    @Test
    fun `parsePushPayload defaults to privacy-safe lock screen and chat channel`() {
        val payload = PikFirebaseMessagingService.parsePushPayload(
            data = mapOf("senderDisplayName" to "Aarav"),
            fallbackMessageId = "fcm-msg-1",
        )
        requireNotNull(payload)
        assertEquals("fcm-msg-1", payload.messageId)
        assertEquals(PikNotificationChannels.CHANNEL_CHAT, payload.channelId)
        assertEquals("Aarav", payload.senderDisplayName)
        assertTrue(payload.hideContentOnLockScreen)
    }

    @Test
    fun `parsePushPayload returns null when both messageId and fallback are missing`() {
        assertNull(PikFirebaseMessagingService.parsePushPayload(emptyMap(), null))
        assertNull(PikFirebaseMessagingService.parsePushPayload(mapOf("messageId" to " "), " "))
    }

    @Test
    fun `parsePushPayload respects explicit channelId and hideContentOnLockScreen`() {
        val payload = PikFirebaseMessagingService.parsePushPayload(
            data = mapOf(
                "messageId" to "msg-42",
                "channelId" to PikNotificationChannels.CHANNEL_MATCHES,
                "senderDisplayName" to "Diya",
                "hideContentOnLockScreen" to "false",
            ),
            fallbackMessageId = null,
        )
        requireNotNull(payload)
        assertEquals("msg-42", payload.messageId)
        assertEquals(PikNotificationChannels.CHANNEL_MATCHES, payload.channelId)
        assertEquals("Diya", payload.senderDisplayName)
        assertEquals(false, payload.hideContentOnLockScreen)
    }
}
