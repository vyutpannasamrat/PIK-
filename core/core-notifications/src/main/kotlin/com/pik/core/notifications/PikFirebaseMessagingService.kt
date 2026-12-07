package com.pik.core.notifications

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Firebase Cloud Messaging service (REM-008):
 * - Forwards rotated/refreshed FCM device tokens to [FcmTokenRepository].
 * - Dispatches incoming data messages through [PikPushNotificationHandler.showPrivacySafeNotification]
 *   without ever exposing plaintext E2EE message bodies on the lock screen.
 */
@AndroidEntryPoint
class PikFirebaseMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var fcmTokenRepository: FcmTokenRepository

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        if (token.isBlank() || !::fcmTokenRepository.isInitialized) return
        serviceScope.launch {
            fcmTokenRepository.registerToken(token)
        }
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        val payload = parsePushPayload(message.data, message.messageId) ?: return
        PikPushNotificationHandler.showPrivacySafeNotification(applicationContext, payload)
    }

    override fun onDestroy() {
        serviceScope.cancel()
        super.onDestroy()
    }

    companion object {
        internal fun parsePushPayload(
            data: Map<String, String>,
            fallbackMessageId: String?,
        ): PushMessagePayload? {
            val messageId = data["messageId"]?.takeIf { it.isNotBlank() }
                ?: fallbackMessageId?.takeIf { it.isNotBlank() }
                ?: return null
            val channelId = data["channelId"]?.takeIf { it.isNotBlank() }
                ?: PikNotificationChannels.CHANNEL_CHAT
            val senderDisplayName = data["senderDisplayName"]?.takeIf { it.isNotBlank() }
                ?: "Pik Connection"
            val hideContent = data["hideContentOnLockScreen"]?.toBooleanStrictOrNull() ?: true
            return PushMessagePayload(
                messageId = messageId,
                channelId = channelId,
                senderDisplayName = senderDisplayName,
                hideContentOnLockScreen = hideContent,
            )
        }
    }
}
