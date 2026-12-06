package com.pik.core.security

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BiometricAuthPolicyTest {
    @Test
    fun `mandatory high-risk actions always require reauth even when optional locks are off`() {
        assertTrue(BiometricAuthPolicy.shouldPromptUser(SensitiveAction.DELETE_ACCOUNT, false, false))
        assertTrue(BiometricAuthPolicy.shouldPromptUser(SensitiveAction.EXPORT_PRIVATE_DATA, false, false))
        assertTrue(BiometricAuthPolicy.shouldPromptUser(SensitiveAction.REVEAL_RECOVERY_CREDENTIALS, false, false))
        assertFalse(BiometricAuthPolicy.shouldPromptUser(SensitiveAction.OPEN_APP, false, false))
        assertTrue(BiometricAuthPolicy.shouldPromptUser(SensitiveAction.OPEN_APP, true, false))
    }
}
