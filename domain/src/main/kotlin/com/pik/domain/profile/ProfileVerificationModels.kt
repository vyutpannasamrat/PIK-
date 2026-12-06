package com.pik.domain.profile

import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.questionnaire.ProfileMetrics
import com.pik.domain.questionnaire.QuestionItem
import com.pik.domain.questionnaire.QuestionResponse

enum class VerificationStatus {
    UNVERIFIED,
    PENDING,
    VERIFIED,
    REJECTED,
    EXPIRED,
}

enum class ProfileVisibility {
    PUBLIC,
    CONNECTIONS_ONLY,
    HIDDEN,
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

data class ProfilePhoto(
    val id: String,
    val objectKey: String,
    val mimeType: String,
    val sizeBytes: Long,
    val position: Int,
)

data class ModeConfig(
    val mode: ConnectionMode,
    val enabled: Boolean,
    val consentGranted: Boolean,
    val visibility: ProfileVisibility,
    val distanceKm: Int = 25,
    val sameProfessionOnly: Boolean = false,
)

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
    val visibility: ProfileVisibility = ProfileVisibility.PUBLIC,
    val photos: List<ProfilePhoto> = emptyList(),
    val modeConfigs: Map<ConnectionMode, ModeConfig> = emptyMap(),
    val completionPercent: Int = 0,
)

data class NextQuestionResult(
    val question: QuestionItem?,
    val metrics: ProfileMetrics,
)

interface ProfileRepository {
    suspend fun getOwnProfile(): Result<UserProfile>
    suspend fun updateOwnProfile(
        displayName: String,
        bio: String,
        city: String,
        profession: String?,
        interests: List<String>,
        visibility: ProfileVisibility,
    ): Result<UserProfile>

    suspend fun addPhoto(objectKey: String, mimeType: String, sizeBytes: Long): Result<List<ProfilePhoto>>
    suspend fun reorderPhotos(photoIds: List<String>): Result<List<ProfilePhoto>>
    suspend fun deletePhoto(photoId: String): Result<List<ProfilePhoto>>

    suspend fun configureMode(
        mode: ConnectionMode,
        enabled: Boolean,
        consentGranted: Boolean,
        visibility: ProfileVisibility,
        distanceKm: Int,
        sameProfessionOnly: Boolean,
    ): Result<Map<ConnectionMode, ModeConfig>>

    suspend fun getNextQuestion(category: String? = null): Result<NextQuestionResult>
    suspend fun submitQuestionResponse(response: QuestionResponse): Result<ProfileMetrics>
    suspend fun blockUser(targetUserId: String): Result<Unit>
    suspend fun reportProfile(targetUserId: String, mode: ConnectionMode, reason: String, details: String): Result<Unit>
}
