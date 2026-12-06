package com.pik.app

/**
 * In-app update enforcement policy (REM-060) for Play In-App Updates (`AppUpdateManager`).
 * Security patches force IMMEDIATE update; feature updates allow FLEXIBLE update.
 */
enum class UpdateEnforcementMode {
    NONE,
    FLEXIBLE,
    IMMEDIATE,
}

object InAppUpdatePolicy {
    fun evaluate(
        installedVersionCode: Int,
        latestVersionCode: Int,
        minimumSecurityVersionCode: Int,
    ): UpdateEnforcementMode {
        if (installedVersionCode >= latestVersionCode) return UpdateEnforcementMode.NONE
        return if (installedVersionCode < minimumSecurityVersionCode) {
            UpdateEnforcementMode.IMMEDIATE
        } else {
            UpdateEnforcementMode.FLEXIBLE
        }
    }
}
