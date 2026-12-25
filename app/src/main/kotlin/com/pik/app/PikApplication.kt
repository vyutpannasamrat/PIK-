package com.pik.app

import android.app.Application
import android.content.pm.ApplicationInfo
import android.os.StrictMode
import android.util.Log
import com.pik.core.analytics.PikTelemetryTracker
import com.pik.core.notifications.PikNotificationChannels
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class PikApplication : Application() {
    private val telemetryTracker = PikTelemetryTracker()

    override fun onCreate() {
        super.onCreate()
        val isDebuggable = (applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE) != 0
        if (isDebuggable) {
            StrictMode.setThreadPolicy(
                StrictMode.ThreadPolicy.Builder()
                    .detectAll()
                    .penaltyLog()
                    .build(),
            )
            StrictMode.setVmPolicy(
                StrictMode.VmPolicy.Builder()
                    .detectLeakedClosableObjects()
                    .detectLeakedSqlLiteObjects()
                    .penaltyLog()
                    .build(),
            )
        }
        PikNotificationChannels.ensureCreated(this)
        val bootEvent = telemetryTracker.sanitizeAttributes(
            mapOf("event" to "app_start", "debuggable" to isDebuggable.toString()),
        )
        if (isDebuggable) {
            Log.d("PikTelemetry", "boot=$bootEvent")
        }
    }
}
