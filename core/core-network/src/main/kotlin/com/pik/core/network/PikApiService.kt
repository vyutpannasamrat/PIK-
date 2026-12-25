package com.pik.core.network

import kotlinx.serialization.Serializable
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

@Serializable
data class ApiEnvelopeDto<T>(
    val data: T,
    val correlationId: String,
)

@Serializable
data class HealthResponseDto(
    val status: String,
    val service: String,
    val version: String,
    val healthy: Boolean = true,
    val persistenceMode: String = "unknown",
    val redisConfigured: Boolean = false,
)

@Serializable
data class RegisterRequestDto(
    val email: String,
    val password: String,
    val displayName: String,
    val dateOfBirth: String,
    val phone: String? = null,
)

@Serializable
data class LoginRequestDto(
    val email: String,
    val password: String,
)

@Serializable
data class RefreshRequestDto(
    val refreshToken: String,
)

@Serializable
data class RecoveryRequestDto(
    val email: String,
)

@Serializable
data class RevokeSessionsRequestDto(
    val sessionId: String? = null,
    val revokeAllOther: Boolean = false,
)

@Serializable
data class RevokeSessionsResponseDto(
    val revoked: Boolean = false,
)

@Serializable
data class AuthSessionDto(
    val sessionId: String,
    val userId: String,
    val accessToken: String,
    val refreshToken: String,
    val expiresInSec: Long,
    val accountStatus: String = "ACTIVE",
    val verificationStatus: String = "PENDING",
    val ageEligible18Plus: Boolean = false,
)

@Serializable
data class RecoveryResponseDto(
    val accepted: Boolean,
    val providerConfigured: Boolean,
    val notice: String,
)

@Serializable
data class DeleteAccountResponseDto(
    val accountStatus: String,
    val deletionRequestedAt: String,
)

@Serializable
data class VerificationResponseDto(
    val status: String = "PENDING",
    val accountStatus: String = "ACTIVE",
    val verificationStatus: String = "PENDING",
    val providerConfigured: Boolean = false,
    val failureReason: String? = null,
    val notice: String? = null,
)

@Serializable
data class ConsentRequestDto(
    val consentType: String,
    val granted: Boolean,
    val policyVersion: String,
)

@Serializable
data class ConsentResponseDto(
    val id: String,
    val userId: String,
    val consentType: String,
    val granted: Boolean,
    val policyVersion: String,
    val recordedAt: String,
)

@Serializable
data class OnboardingSubmitRequestDto(
    val selectedModes: List<String>,
    val questionnaireAnswers: Map<String, String>,
    val profileSetupStep: Int,
)

@Serializable
data class OnboardingSubmitResponseDto(
    val userId: String,
    val selectedModes: List<String>,
    val completedAt: String? = null,
)

@Serializable
data class SupportCategoryDto(
    val slug: String,
    val name: String,
    val isSafetyUrgent: Boolean = false,
)

@Serializable
data class SupportCategoriesPayloadDto(
    val categories: List<SupportCategoryDto>,
)

@Serializable
data class CreateSupportTicketRequestDto(
    val categorySlug: String,
    val subject: String,
    val description: String,
)

@Serializable
data class SupportTicketDto(
    val id: String,
    val ticketNumber: String,
    val categorySlug: String,
    val categoryName: String,
    val subject: String,
    val status: String,
    val priority: String,
    val createdAt: String,
)

@Serializable
data class SupportTicketsPayloadDto(
    val tickets: List<SupportTicketDto> = emptyList(),
)

@Serializable
data class PromiseDto(
    val id: String,
    val title: String,
    val recurrenceRule: String = "NONE",
    val userTimezone: String = "Asia/Kolkata",
    val status: String = "ACTIVE",
    val completed: Boolean = false,
    val createdAt: String = "",
)

@Serializable
data class PromisesListPayloadDto(
    val promises: List<PromiseDto> = emptyList(),
)

@Serializable
data class CreatePromiseRequestDto(
    val title: String,
    val recurrenceRule: String = "NONE",
    val userTimezone: String = "Asia/Kolkata",
)

@Serializable
data class RespondPromiseRequestDto(
    val promiseId: String,
    val action: String,
)

@Serializable
data class SelfCareHabitDto(
    val id: String,
    val title: String,
    val completedCount: Int = 1,
    val nonPunitiveNotice: String = "",
    val createdAt: String = "",
)

@Serializable
data class AchievementBadgeDto(
    val code: String,
    val title: String,
    val earnedAt: String = "",
)

@Serializable
data class SelfCarePayloadDto(
    val habits: List<SelfCareHabitDto> = emptyList(),
    val achievements: List<AchievementBadgeDto> = emptyList(),
)

@Serializable
data class LogHabitRequestDto(
    val title: String,
)

@Serializable
data class LogHabitResponseDto(
    val habit: SelfCareHabitDto,
    val achievements: List<AchievementBadgeDto> = emptyList(),
)

@Serializable
data class ConnectionRankPayloadDto(
    val id: String,
    val userA: String,
    val userB: String,
    val currentRank: String,
    val status: String = "ACTIVE",
)

@Serializable
data class ConnectionRankRequestDto(
    val connection: ConnectionRankPayloadDto,
    val targetRank: String,
    val bothConfirmed: Boolean,
    val confirmExclusive: Boolean = false,
)

@Serializable
data class ConnectionRankResponseDto(
    val id: String = "",
    val currentRank: String = "",
    val status: String = "ACTIVE",
    val exclusiveConfirmed: Boolean = false,
    val externalDiscoveryPaused: Boolean = false,
)

@Serializable
data class ProfilePhotoDto(
    val id: String,
    val objectKey: String,
    val mimeType: String,
    val sizeBytes: Long,
    val position: Int,
)

@Serializable
data class ModePreferencesDto(
    val distanceKm: Int = 25,
    val sameProfessionOnly: Boolean = false,
)

@Serializable
data class ModeConfigDto(
    val mode: String,
    val enabled: Boolean,
    val consentGranted: Boolean,
    val visibility: String,
    val preferences: ModePreferencesDto = ModePreferencesDto(),
)

@Serializable
data class VerificationStateDto(
    val age18PlusStatus: String = "PENDING",
    val identityStatus: String = "UNVERIFIED",
    val photoStatus: String = "UNVERIFIED",
)

@Serializable
data class UserProfileDto(
    val userId: String,
    val displayName: String = "",
    val bio: String = "",
    val city: String = "",
    val profession: String? = null,
    val interests: List<String> = emptyList(),
    val visibility: String = "PUBLIC",
    val photos: List<ProfilePhotoDto> = emptyList(),
    val modes: Map<String, ModeConfigDto> = emptyMap(),
    val verification: VerificationStateDto = VerificationStateDto(),
    val completionPercent: Int = 0,
)

@Serializable
data class UpdateProfileRequestDto(
    val displayName: String,
    val bio: String,
    val city: String,
    val profession: String? = null,
    val interests: List<String>,
    val visibility: String,
)

@Serializable
data class AddPhotoRequestDto(
    val objectKey: String,
    val mimeType: String,
    val sizeBytes: Long,
)

@Serializable
data class PhotosPayloadDto(
    val photos: List<ProfilePhotoDto>,
)

@Serializable
data class ReorderPhotosRequestDto(
    val photoIds: List<String>,
)

@Serializable
data class DeletePhotoRequestDto(
    val photoId: String,
)

@Serializable
data class ConfigureModeRequestDto(
    val mode: String,
    val enabled: Boolean,
    val consentGranted: Boolean,
    val visibility: String,
    val preferences: ModePreferencesDto,
)

@Serializable
data class ConfigureModeResponseDto(
    val mode: ModeConfigDto,
    val modes: Map<String, ModeConfigDto>,
)

@Serializable
data class QuestionItemDto(
    val id: String,
    val version: Int = 1,
    val category: String,
    val promptText: String,
    val answerType: String,
    val options: List<String> = emptyList(),
    val isPrivateOnly: Boolean = true,
)

@Serializable
data class ProfileMetricsDto(
    val profileCompleteness: Double = 0.0,
    val evidenceConfidence: Double = 0.0,
    val preferenceStability: Double = 0.0,
    val profileFreshness: Double = 0.0,
)

@Serializable
data class NextQuestionResponseDto(
    val question: QuestionItemDto? = null,
    val metrics: ProfileMetricsDto = ProfileMetricsDto(),
)

@Serializable
data class SubmitQuestionResponseRequestDto(
    val questionId: String,
    val selectedValues: List<String> = emptyList(),
    val freeText: String? = null,
    val skipped: Boolean = false,
    val isPrivate: Boolean = true,
)

@Serializable
data class SubmitQuestionResponseResultDto(
    val metrics: ProfileMetricsDto = ProfileMetricsDto(),
)

@Serializable
data class BlockUserRequestDto(
    val targetUserId: String,
)

@Serializable
data class ReportProfileRequestDto(
    val targetUserId: String,
    val mode: String,
    val reason: String,
    val details: String,
)

@Serializable
data class DiscoveryCandidateDto(
    val userId: String,
    val displayName: String,
    val city: String,
    val profession: String? = null,
    val sharedInterests: List<String> = emptyList(),
    val ageEligible18Plus: Boolean = true,
    val friendsEnabled: Boolean = false,
    val datingEnabled: Boolean = false,
    val casualEnabled: Boolean = false,
    val distanceKm: Double? = null,
    val pulseScore: Double = 0.0,
    val explanation: String = "",
)

@Serializable
data class DiscoveryRequestDto(
    val candidates: List<DiscoveryCandidateDto>,
    val blockedUserIds: List<String> = emptyList(),
    val consents: Map<String, Boolean> = emptyMap(),
    val locationOptIn: Boolean = false,
    val maxDistanceKm: Double? = null,
    val sameProfessionOnly: Boolean = false,
    val viewerProfession: String? = null,
    val viewerCity: String? = null,
    val searchQuery: String = "",
)

@Serializable
data class DiscoveryResponseDto(
    val mode: String,
    val candidates: List<DiscoveryCandidateDto>,
)

@Serializable
data class SendMatchRequestDto(
    val targetUserId: String,
    val mode: String,
    val note: String = "",
)

@Serializable
data class ConnectionRequestDto(
    val id: String,
    val senderUserId: String,
    val targetUserId: String,
    val mode: String,
    val note: String = "",
    val status: String,
    val createdAt: String,
)

@Serializable
data class MatchActionResponseDto(
    val outcome: String = "",
    val request: ConnectionRequestDto? = null,
)

@Serializable
data class RespondMatchRequestDto(
    val requestId: String,
    val decision: String,
)

@Serializable
data class CancelMatchRequestDto(
    val requestId: String,
)

@Serializable
data class RequestsBundleDto(
    val incoming: List<ConnectionRequestDto>,
    val outgoing: List<ConnectionRequestDto>,
)

@Serializable
data class MutualConnectionDto(
    val id: String,
    val userA: String,
    val userB: String,
    val mode: String,
    val status: String,
    val createdAt: String,
)

@Serializable
data class MatchesPayloadDto(
    val matches: List<MutualConnectionDto>,
)

@Serializable
data class ChatConversationDto(
    val id: String,
    val members: List<String>,
    val updatedAt: String,
)

@Serializable
data class ConversationsPayloadDto(
    val conversations: List<ChatConversationDto>,
)

@Serializable
data class ChatMessageDto(
    val id: String,
    val conversationId: String,
    val senderId: String,
    val clientIdempotencyKey: String,
    val sequenceNumber: Long,
    val ciphertextB64: String = "",
    val deliveryState: String = "SENT",
    val reactions: Map<String, String> = emptyMap(),
    val replyToMessageId: String? = null,
    val editedAt: String? = null,
    val deletedForAll: Boolean = false,
)

@Serializable
data class ChatMessagesPayloadDto(
    val conversationId: String,
    val messages: List<ChatMessageDto>,
    val hasMore: Boolean = false,
)

@Serializable
data class SendChatMessageRequestDto(
    val conversationId: String,
    val conversationMembers: List<String>,
    val clientIdempotencyKey: String,
    val ciphertextB64: String,
    val replyToMessageId: String? = null,
)

@Serializable
data class EditChatMessageRequestDto(
    val messageId: String,
    val ciphertextB64: String,
)

@Serializable
data class UpdateMessageStateRequestDto(
    val messageId: String,
    val state: String,
)

@Serializable
data class DeleteMessageRequestDto(
    val messageId: String,
)

@Serializable
data class ReactChatMessageRequestDto(
    val messageId: String,
    val reaction: String,
)

@Serializable
data class UploadPreKeyBundleRequestDto(
    val identityKeyPublicB64: String,
    val signedPreKeyPublicB64: String,
    val signedPreKeySignatureB64: String,
    val oneTimePreKeys: List<String> = emptyList(),
)

@Serializable
data class UploadPreKeyBundleResponseDto(
    val uploaded: Boolean,
    val availableOneTimePreKeys: Int,
)

@Serializable
data class PreKeyBundleDto(
    val userId: String,
    val identityKeyPublicB64: String,
    val signedPreKeyPublicB64: String,
    val signedPreKeySignatureB64: String,
    val oneTimePreKey: String? = null,
)

@Serializable
data class BlockedUsersPayloadDto(
    val blockedUserIds: List<String>,
)

@Serializable
data class SafetyReportRequestDto(
    val targetUserId: String,
    val targetContentId: String? = null,
    val category: String,
    val description: String,
)

@Serializable
data class ModerationCaseDto(
    val id: String,
    val targetUserId: String,
    val category: String,
    val status: String,
    val decision: String? = null,
    val createdAt: String,
)

@Serializable
data class ModerationAppealRequestDto(
    val caseId: String,
    val reason: String,
)

@Serializable
data class PostCommentDto(
    val id: String,
    val postId: String,
    val authorId: String,
    val body: String,
    val createdAt: String,
)

@Serializable
data class FeedPostDto(
    val id: String,
    val authorId: String,
    val mode: String,
    val audience: String,
    val body: String,
    val reactionsByUser: Map<String, String> = emptyMap(),
    val comments: List<PostCommentDto> = emptyList(),
    val createdAt: String,
)

@Serializable
data class FeedPayloadDto(
    val mode: String,
    val posts: List<FeedPostDto>,
)

@Serializable
data class CreatePostRequestDto(
    val body: String,
    val audience: String,
    val mode: String,
)

@Serializable
data class EditPostRequestDto(
    val postId: String,
    val body: String? = null,
    val audience: String? = null,
)

@Serializable
data class DeletePostRequestDto(
    val postId: String,
)

@Serializable
data class SavePostRequestDto(
    val postId: String,
)

@Serializable
data class SavedPostsPayloadDto(
    val posts: List<FeedPostDto> = emptyList(),
)

@Serializable
data class ReactPostRequestDto(
    val postId: String,
    val reaction: String,
)

@Serializable
data class AddCommentRequestDto(
    val postId: String,
    val body: String,
)

@Serializable
data class SocialStoryDto(
    val id: String,
    val authorId: String,
    val mediaKey: String,
    val caption: String,
    val audience: String,
    val expiresAtMs: Long,
)

@Serializable
data class StoriesPayloadDto(
    val stories: List<SocialStoryDto>,
)

@Serializable
data class CreateStoryRequestDto(
    val mediaKey: String,
    val caption: String,
    val audience: String,
)

@Serializable
data class CommunityGroupDto(
    val id: String,
    val name: String,
    val description: String,
    val privacy: String,
    val mode: String,
    val membersByUserId: Map<String, String> = emptyMap(),
)

@Serializable
data class GroupsPayloadDto(
    val groups: List<CommunityGroupDto>,
)

@Serializable
data class CreateGroupRequestDto(
    val name: String,
    val description: String,
    val privacy: String,
    val mode: String,
)

@Serializable
data class GroupActionRequestDto(
    val groupId: String,
)

@Serializable
data class GroupPostDto(
    val id: String,
    val groupId: String,
    val authorId: String,
    val body: String,
    val createdAt: String,
)

@Serializable
data class GroupPostsPayloadDto(
    val groupId: String,
    val posts: List<GroupPostDto>,
)

@Serializable
data class CreateGroupPostRequestDto(
    val groupId: String,
    val body: String,
)

@Serializable
data class ExpenseShareDto(
    val participantId: String,
    val shareAmount: String,
    val isSettled: Boolean = false,
)

@Serializable
data class CreateExpenseRequestDto(
    val connectionId: String,
    val title: String,
    val totalAmount: String,
    val shares: List<ExpenseShareDto>,
    val idempotencyKey: String,
)

@Serializable
data class ExpenseDto(
    val id: String,
    val connectionId: String,
    val payerId: String,
    val title: String,
    val currency: String = "INR",
    val totalAmount: String,
    val shares: List<ExpenseShareDto> = emptyList(),
    val mutualAgreementConfirmed: Boolean = true,
)

@Serializable
data class ExpensesPayloadDto(
    val connectionId: String,
    val netAgreedBalance: String,
    val expenses: List<ExpenseDto>,
)

@Serializable
data class ConfirmSettlementRequestDto(
    val connectionId: String,
)

@Serializable
data class SettlementResultDto(
    val connectionId: String,
    val settledNetBalance: String,
)

@Serializable
data class CreateProposalRequestDto(
    val title: String,
    val category: String,
    val partnerUserId: String,
)

@Serializable
data class RespondProposalRequestDto(
    val proposalId: String,
    val action: String,
)

@Serializable
data class ExperienceProposalDto(
    val id: String,
    val title: String,
    val category: String,
    val partnerUserId: String,
    val status: String,
)

@Serializable
data class ProposalsPayloadDto(
    val proposals: List<ExperienceProposalDto> = emptyList(),
)

@Serializable
data class CelebrationOverlapRequestDto(
    val prefsA: List<String>,
    val prefsB: List<String>,
)

@Serializable
data class CelebrationOverlapResponseDto(
    val overlapScore: Double = 0.0,
    val modelId: String = "MOD-0008",
    val personalBeliefUsed: Boolean = false,
    val disclaimer: String = "",
)

@Serializable
data class RecordGiftRequestDto(
    val recipientUserId: String,
    val occasion: String,
    val title: String,
)

@Serializable
data class GiftDto(
    val id: String,
    val giverUserId: String,
    val recipientUserId: String,
    val occasion: String,
    val title: String,
)

@Serializable
data class GiftsPayloadDto(
    val gifts: List<GiftDto>,
    val suggestions: List<String>,
)

@Serializable
data class AccessibilityPrefsDto(
    val highContrast: Boolean = false,
    val largeText: Boolean = false,
    val reduceMotion: Boolean = false,
)

@Serializable
data class AccountSettingsDto(
    val notificationMode: String = "INSTANT",
    val readReceiptsEnabled: Boolean = true,
    val discoverableInFriends: Boolean = true,
    val discoverableInDating: Boolean = false,
    val discoverableInCasual: Boolean = false,
    val accessibility: AccessibilityPrefsDto = AccessibilityPrefsDto(),
)

@Serializable
data class RelationshipInsightsDto(
    val deterministicOnly: Boolean = true,
    val aiUsed: Boolean = false,
    val privateBalanceHint: String? = null,
    val disclaimer: String = "",
)

@Serializable
data class DsarExportDto(
    val exportedAt: String,
    val userId: String,
)

@Serializable
data class EvaluateEligibilityRequestDto(
    val featureKey: String,
    val activeMode: String,
)

@Serializable
data class EvaluateEligibilityResponseDto(
    val allowed: Boolean,
    val reasonCode: String,
    val usedInternalOverride: Boolean = false,
)

@Serializable
data class RegisterDeviceRequestDto(
    val deviceToken: String,
    val platform: String = "ANDROID",
)

@Serializable
data class MediaUploadRequestDto(
    val purpose: String,
    val mimeType: String,
    val sizeBytes: Long,
    val visibility: String = "PRIVATE",
)

@Serializable
data class MediaUploadUrlResponseDto(
    val mediaId: String,
    val uploadSignature: String,
    val expiresAtMs: Long,
    val objectStorageConfigured: Boolean = false,
)

@Serializable
data class MediaUploadBytesRequestDto(
    val mediaId: String,
    val contentBase64: String,
    val uploadSignature: String,
    val expiresAtMs: Long,
)

@Serializable
data class MediaObjectDto(
    val id: String,
    val objectKey: String = "",
    val mimeType: String = "",
    val sizeBytes: Long = 0L,
    val status: String = "",
)

@Serializable
data class MediaSignedUrlResponseDto(
    val mediaId: String,
    val signedUrl: String,
    val expiresAtMs: Long,
)

@Serializable
data class MediaDeleteRequestDto(
    val mediaId: String,
)

/**
 * Retrofit contract for Pik API v1 endpoints.
 */
interface PikApiService {
    @GET("/api/v1/health")
    suspend fun getHealth(): ApiEnvelopeDto<HealthResponseDto>

    @POST("/api/v1/auth/register")
    suspend fun register(@Body request: RegisterRequestDto): ApiEnvelopeDto<AuthSessionDto>

    @POST("/api/v1/auth/login")
    suspend fun login(@Body request: LoginRequestDto): ApiEnvelopeDto<AuthSessionDto>

    @POST("/api/v1/auth/refresh")
    suspend fun refreshSession(@Body request: RefreshRequestDto): ApiEnvelopeDto<AuthSessionDto>

    @POST("/api/v1/auth/logout")
    suspend fun logout(): ApiEnvelopeDto<Map<String, Boolean>>

    @POST("/api/v1/auth/sessions/revoke")
    suspend fun revokeSessions(@Body request: RevokeSessionsRequestDto): ApiEnvelopeDto<RevokeSessionsResponseDto>

    @POST("/api/v1/auth/recovery/request")
    suspend fun requestRecovery(@Body request: RecoveryRequestDto): ApiEnvelopeDto<RecoveryResponseDto>

    @POST("/api/v1/auth/delete-account")
    suspend fun deleteAccount(): ApiEnvelopeDto<DeleteAccountResponseDto>

    @POST("/api/v1/auth/verification/start")
    suspend fun startVerification(): ApiEnvelopeDto<VerificationResponseDto>

    @GET("/api/v1/auth/verification/status")
    suspend fun getVerificationStatus(): ApiEnvelopeDto<VerificationResponseDto>

    @POST("/api/v1/consents")
    suspend fun recordConsent(@Body request: ConsentRequestDto): ApiEnvelopeDto<ConsentResponseDto>

    @POST("/api/v1/onboarding/submit")
    suspend fun submitOnboarding(@Body request: OnboardingSubmitRequestDto): ApiEnvelopeDto<OnboardingSubmitResponseDto>

    @GET("/api/v1/profiles/me")
    suspend fun getOwnProfile(): ApiEnvelopeDto<UserProfileDto>

    @PUT("/api/v1/profiles/me")
    suspend fun updateOwnProfile(@Body request: UpdateProfileRequestDto): ApiEnvelopeDto<UserProfileDto>

    @POST("/api/v1/profiles/me/photos")
    suspend fun addProfilePhoto(@Body request: AddPhotoRequestDto): ApiEnvelopeDto<PhotosPayloadDto>

    @POST("/api/v1/profiles/me/photos/reorder")
    suspend fun reorderProfilePhotos(@Body request: ReorderPhotosRequestDto): ApiEnvelopeDto<PhotosPayloadDto>

    @POST("/api/v1/profiles/me/photos/delete")
    suspend fun deleteProfilePhoto(@Body request: DeletePhotoRequestDto): ApiEnvelopeDto<PhotosPayloadDto>

    @PUT("/api/v1/profiles/me/modes")
    suspend fun configureMode(@Body request: ConfigureModeRequestDto): ApiEnvelopeDto<ConfigureModeResponseDto>

    @GET("/api/v1/questionnaire/next")
    suspend fun getNextQuestion(@Query("category") category: String? = null): ApiEnvelopeDto<NextQuestionResponseDto>

    @POST("/api/v1/questionnaire/responses")
    suspend fun submitQuestionResponse(
        @Body request: SubmitQuestionResponseRequestDto,
    ): ApiEnvelopeDto<SubmitQuestionResponseResultDto>

    @POST("/api/v1/profiles/block")
    suspend fun blockUser(@Body request: BlockUserRequestDto): ApiEnvelopeDto<Map<String, List<String>>>

    @POST("/api/v1/profiles/report")
    suspend fun reportProfile(@Body request: ReportProfileRequestDto): ApiEnvelopeDto<Map<String, String>>

    @POST("/api/v1/discovery")
    suspend fun queryDiscovery(
        @Query("mode") mode: String,
        @Body request: DiscoveryRequestDto,
    ): ApiEnvelopeDto<DiscoveryResponseDto>

    @POST("/api/v1/matches/requests")
    suspend fun sendConnectionRequest(@Body request: SendMatchRequestDto): ApiEnvelopeDto<MatchActionResponseDto>

    @POST("/api/v1/matches/requests/respond")
    suspend fun respondConnectionRequest(@Body request: RespondMatchRequestDto): ApiEnvelopeDto<MatchActionResponseDto>

    @POST("/api/v1/matches/requests/cancel")
    suspend fun cancelConnectionRequest(@Body request: CancelMatchRequestDto): ApiEnvelopeDto<MatchActionResponseDto>

    @GET("/api/v1/matches/requests")
    suspend fun listConnectionRequests(): ApiEnvelopeDto<RequestsBundleDto>

    @GET("/api/v1/matches")
    suspend fun listMatches(): ApiEnvelopeDto<MatchesPayloadDto>

    @GET("/api/v1/chat/conversations")
    suspend fun listConversations(): ApiEnvelopeDto<ConversationsPayloadDto>

    @GET("/api/v1/chat/messages")
    suspend fun getChatMessages(
        @Query("conversationId") conversationId: String,
        @Query("beforeSeq") beforeSeq: Long? = null,
        @Query("limit") limit: Int? = null,
    ): ApiEnvelopeDto<ChatMessagesPayloadDto>

    @POST("/api/v1/chat/messages")
    suspend fun sendChatMessage(@Body request: SendChatMessageRequestDto): ApiEnvelopeDto<ChatMessageDto>

    @POST("/api/v1/chat/messages/status")
    suspend fun updateMessageState(@Body request: UpdateMessageStateRequestDto): ApiEnvelopeDto<ChatMessageDto>

    @POST("/api/v1/chat/messages/edit")
    suspend fun editChatMessage(@Body request: EditChatMessageRequestDto): ApiEnvelopeDto<ChatMessageDto>

    @POST("/api/v1/chat/messages/react")
    suspend fun reactToChatMessage(@Body request: ReactChatMessageRequestDto): ApiEnvelopeDto<ChatMessageDto>

    @POST("/api/v1/chat/messages/delete")
    suspend fun deleteChatMessage(@Body request: DeleteMessageRequestDto): ApiEnvelopeDto<ChatMessageDto>

    @POST("/api/v1/keys/prekeys")
    suspend fun uploadPreKeyBundle(@Body request: UploadPreKeyBundleRequestDto): ApiEnvelopeDto<UploadPreKeyBundleResponseDto>

    @GET("/api/v1/keys/prekeys")
    suspend fun fetchPreKeyBundle(@Query("userId") userId: String): ApiEnvelopeDto<PreKeyBundleDto>

    @POST("/api/v1/safety/block")
    suspend fun safetyBlockUser(@Body request: BlockUserRequestDto): ApiEnvelopeDto<BlockedUsersPayloadDto>

    @POST("/api/v1/safety/unblock")
    suspend fun safetyUnblockUser(@Body request: BlockUserRequestDto): ApiEnvelopeDto<BlockedUsersPayloadDto>

    @GET("/api/v1/safety/blocks")
    suspend fun safetyListBlocks(): ApiEnvelopeDto<BlockedUsersPayloadDto>

    @POST("/api/v1/safety/reports")
    suspend fun safetyCreateReport(@Body request: SafetyReportRequestDto): ApiEnvelopeDto<ModerationCaseDto>

    @POST("/api/v1/safety/moderation/appeal")
    suspend fun safetySubmitAppeal(@Body request: ModerationAppealRequestDto): ApiEnvelopeDto<Map<String, String>>

    @GET("/api/v1/social/feed")
    suspend fun getSocialFeed(@Query("mode") mode: String): ApiEnvelopeDto<FeedPayloadDto>

    @POST("/api/v1/social/posts")
    suspend fun createSocialPost(@Body request: CreatePostRequestDto): ApiEnvelopeDto<FeedPostDto>

    @PUT("/api/v1/social/posts")
    suspend fun editSocialPost(@Body request: EditPostRequestDto): ApiEnvelopeDto<FeedPostDto>

    @POST("/api/v1/social/posts/delete")
    suspend fun deleteSocialPost(@Body request: DeletePostRequestDto): ApiEnvelopeDto<Map<String, Boolean>>

    @POST("/api/v1/social/posts/save")
    suspend fun saveSocialPost(@Body request: SavePostRequestDto): ApiEnvelopeDto<Map<String, List<String>>>

    @GET("/api/v1/social/saved")
    suspend fun listSavedPosts(): ApiEnvelopeDto<SavedPostsPayloadDto>

    @POST("/api/v1/social/posts/react")
    suspend fun reactSocialPost(@Body request: ReactPostRequestDto): ApiEnvelopeDto<FeedPostDto>

    @POST("/api/v1/social/posts/comments")
    suspend fun addPostComment(@Body request: AddCommentRequestDto): ApiEnvelopeDto<PostCommentDto>

    @GET("/api/v1/social/stories")
    suspend fun listStories(): ApiEnvelopeDto<StoriesPayloadDto>

    @POST("/api/v1/social/stories")
    suspend fun createStory(@Body request: CreateStoryRequestDto): ApiEnvelopeDto<SocialStoryDto>

    @GET("/api/v1/social/groups")
    suspend fun listGroups(): ApiEnvelopeDto<GroupsPayloadDto>

    @POST("/api/v1/social/groups")
    suspend fun createGroup(@Body request: CreateGroupRequestDto): ApiEnvelopeDto<CommunityGroupDto>

    @POST("/api/v1/social/groups/join")
    suspend fun joinGroup(@Body request: GroupActionRequestDto): ApiEnvelopeDto<CommunityGroupDto>

    @GET("/api/v1/social/groups/posts")
    suspend fun listGroupPosts(@Query("groupId") groupId: String): ApiEnvelopeDto<GroupPostsPayloadDto>

    @POST("/api/v1/social/groups/posts")
    suspend fun createGroupPost(@Body request: CreateGroupPostRequestDto): ApiEnvelopeDto<GroupPostDto>

    @POST("/api/v1/finance/expenses")
    suspend fun createExpense(@Body request: CreateExpenseRequestDto): ApiEnvelopeDto<ExpenseDto>

    @GET("/api/v1/finance/expenses")
    suspend fun listExpenses(@Query("connectionId") connectionId: String): ApiEnvelopeDto<ExpensesPayloadDto>

    @POST("/api/v1/finance/settlements/confirm")
    suspend fun confirmSettlement(@Body request: ConfirmSettlementRequestDto): ApiEnvelopeDto<SettlementResultDto>

    @GET("/api/v1/experiences/proposals")
    suspend fun listProposals(): ApiEnvelopeDto<ProposalsPayloadDto>

    @POST("/api/v1/experiences/proposals")
    suspend fun createProposal(@Body request: CreateProposalRequestDto): ApiEnvelopeDto<ExperienceProposalDto>

    @POST("/api/v1/experiences/proposals/respond")
    suspend fun respondProposal(@Body request: RespondProposalRequestDto): ApiEnvelopeDto<ExperienceProposalDto>

    @POST("/api/v1/celebrations/overlap")
    suspend fun computeCelebrationOverlap(
        @Body request: CelebrationOverlapRequestDto,
    ): ApiEnvelopeDto<CelebrationOverlapResponseDto>

    @POST("/api/v1/gifts")
    suspend fun recordGift(@Body request: RecordGiftRequestDto): ApiEnvelopeDto<GiftDto>

    @GET("/api/v1/gifts")
    suspend fun listGifts(@Query("occasion") occasion: String): ApiEnvelopeDto<GiftsPayloadDto>

    @GET("/api/v1/settings")
    suspend fun getSettings(): ApiEnvelopeDto<AccountSettingsDto>

    @PUT("/api/v1/settings")
    suspend fun updateSettings(@Body request: AccountSettingsDto): ApiEnvelopeDto<AccountSettingsDto>

    @GET("/api/v1/privacy/dsar/export")
    suspend fun exportDsarData(): ApiEnvelopeDto<DsarExportDto>

    @GET("/api/v1/analytics/insights")
    suspend fun getRelationshipInsights(
        @Query("analyticsConsent") analyticsConsent: Boolean,
        @Query("viewerSentCount") viewerSentCount: Int,
        @Query("otherSentCount") otherSentCount: Int,
    ): ApiEnvelopeDto<RelationshipInsightsDto>

    @POST("/api/v1/eligibility/evaluate")
    suspend fun evaluateEligibility(
        @Body request: EvaluateEligibilityRequestDto,
    ): ApiEnvelopeDto<EvaluateEligibilityResponseDto>

    @POST("/api/v1/notifications/devices")
    suspend fun registerPushDevice(@Body request: RegisterDeviceRequestDto): ApiEnvelopeDto<Map<String, Boolean>>

    @POST("/api/v1/notifications/devices/revoke")
    suspend fun revokePushDevice(@Body request: Map<String, String>): ApiEnvelopeDto<Map<String, Boolean>>

    @POST("/api/v1/media/upload-url")
    suspend fun requestMediaUploadUrl(@Body request: MediaUploadRequestDto): ApiEnvelopeDto<MediaUploadUrlResponseDto>

    @POST("/api/v1/media/blob")
    suspend fun uploadMediaBytes(@Body request: MediaUploadBytesRequestDto): ApiEnvelopeDto<MediaObjectDto>

    @GET("/api/v1/media/signed-url")
    suspend fun getMediaSignedUrl(@Query("mediaId") mediaId: String): ApiEnvelopeDto<MediaSignedUrlResponseDto>

    @POST("/api/v1/media/delete")
    suspend fun deleteMedia(@Body request: MediaDeleteRequestDto): ApiEnvelopeDto<Map<String, String>>

    @GET("/api/v1/support/categories")
    suspend fun getSupportCategories(): ApiEnvelopeDto<SupportCategoriesPayloadDto>

    @GET("/api/v1/support/tickets")
    suspend fun getSupportTickets(): ApiEnvelopeDto<SupportTicketsPayloadDto>

    @POST("/api/v1/support/tickets")
    suspend fun createSupportTicket(
        @Body request: CreateSupportTicketRequestDto,
    ): ApiEnvelopeDto<SupportTicketDto>

    @GET("/api/v1/promises")
    suspend fun getPromises(): ApiEnvelopeDto<PromisesListPayloadDto>

    @POST("/api/v1/promises/create")
    suspend fun createPromise(@Body request: CreatePromiseRequestDto): ApiEnvelopeDto<PromiseDto>

    @POST("/api/v1/promises/respond")
    suspend fun respondPromise(@Body request: RespondPromiseRequestDto): ApiEnvelopeDto<PromiseDto>

    @GET("/api/v1/selfcare")
    suspend fun getSelfCareAndAchievements(): ApiEnvelopeDto<SelfCarePayloadDto>

    @POST("/api/v1/selfcare/habits")
    suspend fun logSelfCareHabit(@Body request: LogHabitRequestDto): ApiEnvelopeDto<LogHabitResponseDto>

    @POST("/api/v1/connections/rank")
    suspend fun transitionConnectionRank(
        @Body request: ConnectionRankRequestDto,
    ): ApiEnvelopeDto<ConnectionRankResponseDto>
}
