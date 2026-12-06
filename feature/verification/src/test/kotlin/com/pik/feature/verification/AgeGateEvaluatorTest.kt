package com.pik.feature.verification

import com.pik.domain.profile.VerificationState
import com.pik.domain.profile.VerificationStatus
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AgeGateEvaluatorTest {
    @Test
    fun `photo and identity verification do not bypass 18+ age gate`() {
        val state = VerificationState(
            age18PlusStatus = VerificationStatus.UNVERIFIED,
            identityStatus = VerificationStatus.VERIFIED,
            photoStatus = VerificationStatus.VERIFIED,
        )
        assertFalse(AgeGateEvaluator.canEnterPlatform(state))
        assertFalse(AgeGateEvaluator.canEnterDatingDiscovery(state))
    }

    @Test
    fun `verified 18+ allows platform and dating access`() {
        val state = VerificationState(
            age18PlusStatus = VerificationStatus.VERIFIED,
            identityStatus = VerificationStatus.UNVERIFIED,
            photoStatus = VerificationStatus.UNVERIFIED,
        )
        assertTrue(AgeGateEvaluator.canEnterPlatform(state))
        assertTrue(AgeGateEvaluator.canEnterDatingDiscovery(state))
    }
}
