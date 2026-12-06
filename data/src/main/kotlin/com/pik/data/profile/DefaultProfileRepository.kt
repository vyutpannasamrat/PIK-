package com.pik.data.profile

import com.pik.core.network.AddPhotoRequestDto
import com.pik.core.network.BlockUserRequestDto
import com.pik.core.network.ConfigureModeRequestDto
import com.pik.core.network.DeletePhotoRequestDto
import com.pik.core.network.ModeConfigDto
import com.pik.core.network.ModePreferencesDto
import com.pik.core.network.PikApiService
import com.pik.core.network.ProfileMetricsDto
import com.pik.core.network.ProfilePhotoDto
import com.pik.core.network.ReorderPhotosRequestDto
import com.pik.core.network.ReportProfileRequestDto
import com.pik.core.network.SubmitQuestionResponseRequestDto
import com.pik.core.network.UpdateProfileRequestDto
import com.pik.core.network.UserProfileDto
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.profile.ModeConfig
import com.pik.domain.profile.NextQuestionResult
import com.pik.domain.profile.ProfilePhoto
import com.pik.domain.profile.ProfileRepository
import com.pik.domain.profile.ProfileVisibility
import com.pik.domain.profile.UserProfile
import com.pik.domain.profile.VerificationState
import com.pik.domain.profile.VerificationStatus
import com.pik.domain.questionnaire.ProfileMetrics
import com.pik.domain.questionnaire.QuestionAnswerType
import com.pik.domain.questionnaire.QuestionItem
import com.pik.domain.questionnaire.QuestionResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultProfileRepository @Inject constructor(
    private val apiService: PikApiService,
) : ProfileRepository {

    override suspend fun getOwnProfile(): Result<UserProfile> = runCatching {
        apiService.getOwnProfile().data.toDomain()
    }

    override suspend fun updateOwnProfile(
        displayName: String,
        bio: String,
        city: String,
        profession: String?,
        interests: List<String>,
        visibility: ProfileVisibility,
    ): Result<UserProfile> = runCatching {
        apiService.updateOwnProfile(
            UpdateProfileRequestDto(
                displayName = displayName,
                bio = bio,
                city = city,
                profession = profession,
                interests = interests,
                visibility = visibility.name,
            ),
        ).data.toDomain()
    }

    override suspend fun addPhoto(objectKey: String, mimeType: String, sizeBytes: Long): Result<List<ProfilePhoto>> =
        runCatching {
            apiService.addProfilePhoto(AddPhotoRequestDto(objectKey, mimeType, sizeBytes)).data.photos.map { it.toDomain() }
        }

    override suspend fun reorderPhotos(photoIds: List<String>): Result<List<ProfilePhoto>> = runCatching {
        apiService.reorderProfilePhotos(ReorderPhotosRequestDto(photoIds)).data.photos.map { it.toDomain() }
    }

    override suspend fun deletePhoto(photoId: String): Result<List<ProfilePhoto>> = runCatching {
        apiService.deleteProfilePhoto(DeletePhotoRequestDto(photoId)).data.photos.map { it.toDomain() }
    }

    override suspend fun configureMode(
        mode: ConnectionMode,
        enabled: Boolean,
        consentGranted: Boolean,
        visibility: ProfileVisibility,
        distanceKm: Int,
        sameProfessionOnly: Boolean,
    ): Result<Map<ConnectionMode, ModeConfig>> = runCatching {
        apiService.configureMode(
            ConfigureModeRequestDto(
                mode = mode.name,
                enabled = enabled,
                consentGranted = consentGranted,
                visibility = visibility.name,
                preferences = ModePreferencesDto(distanceKm = distanceKm, sameProfessionOnly = sameProfessionOnly),
            ),
        ).data.modes.toDomainModes()
    }

    override suspend fun getNextQuestion(category: String?): Result<NextQuestionResult> = runCatching {
        val dto = apiService.getNextQuestion(category).data
        NextQuestionResult(
            question = dto.question?.let { q ->
                QuestionItem(
                    id = q.id,
                    category = q.category,
                    promptText = q.promptText,
                    answerType = QuestionAnswerType.entries.firstOrNull { it.name == q.answerType }
                        ?: QuestionAnswerType.SINGLE_CHOICE,
                    options = q.options,
                    isPrivateOnly = q.isPrivateOnly,
                )
            },
            metrics = dto.metrics.toDomain(),
        )
    }

    override suspend fun submitQuestionResponse(response: QuestionResponse): Result<ProfileMetrics> = runCatching {
        apiService.submitQuestionResponse(
            SubmitQuestionResponseRequestDto(
                questionId = response.questionId,
                selectedValues = response.selectedValues,
                freeText = response.freeText,
                skipped = response.skipped,
                isPrivate = response.isPrivate,
            ),
        ).data.metrics.toDomain()
    }

    override suspend fun blockUser(targetUserId: String): Result<Unit> = runCatching {
        apiService.blockUser(BlockUserRequestDto(targetUserId))
    }

    override suspend fun reportProfile(
        targetUserId: String,
        mode: ConnectionMode,
        reason: String,
        details: String,
    ): Result<Unit> = runCatching {
        apiService.reportProfile(ReportProfileRequestDto(targetUserId, mode.name, reason, details))
    }

    private fun UserProfileDto.toDomain(): UserProfile {
        val domainModes = modes.toDomainModes()
        return UserProfile(
            userId = userId,
            username = displayName.lowercase().replace(" ", "_"),
            displayName = displayName,
            bio = bio,
            city = city,
            profession = profession,
            interests = interests,
            friendsModeEnabled = domainModes[ConnectionMode.FRIENDS]?.enabled == true,
            datingModeEnabled = domainModes[ConnectionMode.DATING]?.enabled == true,
            casualModeEnabled = domainModes[ConnectionMode.CASUAL]?.enabled == true,
            verification = VerificationState(
                age18PlusStatus = parseVerStatus(verification.age18PlusStatus),
                identityStatus = parseVerStatus(verification.identityStatus),
                photoStatus = parseVerStatus(verification.photoStatus),
            ),
            visibility = ProfileVisibility.entries.firstOrNull { it.name == visibility } ?: ProfileVisibility.PUBLIC,
            photos = photos.map { it.toDomain() },
            modeConfigs = domainModes,
            completionPercent = completionPercent,
        )
    }

    private fun ProfilePhotoDto.toDomain(): ProfilePhoto =
        ProfilePhoto(id = id, objectKey = objectKey, mimeType = mimeType, sizeBytes = sizeBytes, position = position)

    private fun Map<String, ModeConfigDto>.toDomainModes(): Map<ConnectionMode, ModeConfig> =
        entries.mapNotNull { (key, dto) ->
            val mode = ConnectionMode.entries.firstOrNull { it.name == key } ?: return@mapNotNull null
            mode to ModeConfig(
                mode = mode,
                enabled = dto.enabled,
                consentGranted = dto.consentGranted,
                visibility = ProfileVisibility.entries.firstOrNull { it.name == dto.visibility }
                    ?: ProfileVisibility.HIDDEN,
                distanceKm = dto.preferences.distanceKm,
                sameProfessionOnly = dto.preferences.sameProfessionOnly,
            )
        }.toMap()

    private fun ProfileMetricsDto.toDomain(): ProfileMetrics =
        ProfileMetrics(
            profileCompleteness = profileCompleteness,
            evidenceConfidence = evidenceConfidence,
            preferenceStability = preferenceStability,
            profileFreshness = profileFreshness,
        )

    private fun parseVerStatus(raw: String): VerificationStatus =
        VerificationStatus.entries.firstOrNull { it.name == raw } ?: VerificationStatus.PENDING
}
