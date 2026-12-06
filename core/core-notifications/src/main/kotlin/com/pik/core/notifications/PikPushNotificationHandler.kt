package com.pik.core.notifications

import android.Manifest
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

interface FcmTokenRepository {
    suspend fun registerToken(token: String): Result<Unit>
    suspend fun deleteTokenOnLogout(): Result<Unit>
}

data class PushMessagePayload(
    val messageId: String,
    val channelId: String,
    val senderDisplayName: String,
    val hideContentOnLockScreen: Boolean = true,
)

/**
 * Privacy-preserving push notification dispatcher (REM-006 / REM-008 / REM-034).
 * Never places plaintext E2EE message bodies into push payloads or lock-screen notifications.
 */
object PikPushNotificationHandler {
    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS,
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun showPrivacySafeNotification(context: Context, payload: PushMessagePayload) {
        if (!hasNotificationPermission(context)) return
        PikNotificationChannels.ensureCreated(context)
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return

        val contentText = if (payload.hideContentOnLockScreen) {
            "New encrypted message"
        } else {
            "New message from ${payload.senderDisplayName}"
        }

        val notification = NotificationCompat.Builder(context, payload.channelId)
            .setSmallIcon(android.R.drawable.stat_notify_chat)
            .setContentTitle(payload.senderDisplayName)
            .setContentText(contentText)
            .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
            .setAutoCancel(true)
            .build()

        manager.notify(payload.messageId.hashCode(), notification)
    }
}
