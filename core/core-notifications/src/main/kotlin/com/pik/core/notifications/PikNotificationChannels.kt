package com.pik.core.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

/**
 * Notification channels with lock-screen privacy defaults (REM-034).
 */
object PikNotificationChannels {
    const val CHANNEL_CHAT = "pik_chat_messages"
    const val CHANNEL_MATCHES = "pik_matches"
    const val CHANNEL_SAFETY = "pik_safety_alerts"
    const val CHANNEL_QUIET = "pik_quiet_digest"

    fun ensureCreated(context: Context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return

        val channels = listOf(
            NotificationChannel(
                CHANNEL_CHAT,
                "Chat Messages",
                NotificationManager.IMPORTANCE_HIGH,
            ).apply {
                description = "Encrypted private messages"
                lockscreenVisibility = android.app.Notification.VISIBILITY_PRIVATE
            },
            NotificationChannel(
                CHANNEL_MATCHES,
                "Matches & Connections",
                NotificationManager.IMPORTANCE_DEFAULT,
            ).apply {
                description = "New mutual matches and connection updates"
                lockscreenVisibility = android.app.Notification.VISIBILITY_PRIVATE
            },
            NotificationChannel(
                CHANNEL_SAFETY,
                "Safety & Account Alerts",
                NotificationManager.IMPORTANCE_HIGH,
            ).apply {
                description = "Security, login, and moderation alerts"
                lockscreenVisibility = android.app.Notification.VISIBILITY_PRIVATE
            },
            NotificationChannel(
                CHANNEL_QUIET,
                "Scheduled Digest",
                NotificationManager.IMPORTANCE_LOW,
            ).apply {
                description = "Quiet and scheduled delivery summaries"
                lockscreenVisibility = android.app.Notification.VISIBILITY_PRIVATE
            },
        )
        manager.createNotificationChannels(channels)
    }
}
