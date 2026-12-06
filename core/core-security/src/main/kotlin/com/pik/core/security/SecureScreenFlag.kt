package com.pik.core.security

import android.app.Activity
import android.view.WindowManager

/**
 * Prevents sensitive screens (E2EE keys, recovery codes, DUO WALLET, auth)
 * from appearing in screenshots or Android recents thumbnails (OWASP MASVS-STORAGE-2).
 */
object SecureScreenFlag {
    fun enable(activity: Activity) {
        activity.window.addFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }

    fun disable(activity: Activity) {
        activity.window.clearFlags(WindowManager.LayoutParams.FLAG_SECURE)
    }
}
