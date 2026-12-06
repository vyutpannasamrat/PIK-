package com.pik.core.security

/**
 * Defines Pik's biometric & re-authentication policy (ADR-037 / OWASP MASVS-AUTH).
 * BiometricPrompt controls local access; it never replaces E2EE or server-side auth.
 */
enum class SensitiveAction(val requiresMandatoryReauth: Boolean) {
    OPEN_APP(requiresMandatoryReauth = false),
    OPEN_PRIVATE_CHAT(requiresMandatoryReauth = false),
    VIEW_PROTECTED_MEDIA(requiresMandatoryReauth = false),
    CHANGE_PASSWORD(requiresMandatoryReauth = true),
    EXPORT_PRIVATE_DATA(requiresMandatoryReauth = true),
    REVEAL_RECOVERY_CREDENTIALS(requiresMandatoryReauth = true),
    DELETE_ACCOUNT(requiresMandatoryReauth = true),
}

object BiometricAuthPolicy {
    fun shouldPromptUser(
        action: SensitiveAction,
        optionalAppLockEnabled: Boolean,
        optionalPrivateChatLockEnabled: Boolean,
    ): Boolean {
        if (action.requiresMandatoryReauth) return true
        return when (action) {
            SensitiveAction.OPEN_APP -> optionalAppLockEnabled
            SensitiveAction.OPEN_PRIVATE_CHAT, SensitiveAction.VIEW_PROTECTED_MEDIA -> optionalPrivateChatLockEnabled
            else -> true
        }
    }
}
