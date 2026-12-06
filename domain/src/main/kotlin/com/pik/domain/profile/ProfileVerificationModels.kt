package com.pik.domain.profile

enum class VerificationStatus {
    UNVERIFIED,
    PENDING,
    VERIFIED,
    REJECTED,
    EXPIRED,
}

/**
 * Strictly keeps Age (18+), Identity, and Photo verification separate (AGENTS.md Section 7).
 */
data class VerificationState(
    val age18PlusStatus: VerificationStatus,
    val identityStatus: VerificationStatus,
    val photoStatus: VerificationStatus,
) {
    val canAccessDatingAndAdultsOnly: Boolean
        get() = age18PlusStatus == VerificationStatus.VERIFIED
}

data class UserProfile(
    val userId: String,
    val username: String,
    val displayName: String,
    val bio: String,
    val city: String,
    val profession: String?,
    val interests: List<String>,
    val friendsModeEnabled: Boolean,
    val datingModeEnabled: Boolean,
    val casualModeEnabled: Boolean,
    val verification: VerificationState,
)
