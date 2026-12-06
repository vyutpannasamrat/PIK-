package com.pik.feature.verification

import com.pik.domain.profile.VerificationState
import com.pik.domain.profile.VerificationStatus

/**
 * Enforces Model A (18+ adult boundary) fail-closed rule (ADR-024 / PIK-AGE-001).
 * Never treats Identity or Photo verification as a substitute for Age verification.
 */
object AgeGateEvaluator {
    fun canEnterPlatform(state: VerificationState): Boolean =
        state.age18PlusStatus == VerificationStatus.VERIFIED

    fun canEnterDatingDiscovery(state: VerificationState): Boolean =
        state.age18PlusStatus == VerificationStatus.VERIFIED
}

/**
 * Third-party age/identity/selfie verification contract.
 * Production integration is BLOCKED until regulated vendor credentials are provisioned (AGENTS.md).
 */
interface VerificationProvider {
    suspend fun startAgeVerification(userId: String): Result<String>
    suspend fun startPhotoSelfieVerification(userId: String): Result<String>
}
