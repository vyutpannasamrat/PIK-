package com.pik.data.auth

import com.pik.core.database.UserSessionDao
import com.pik.core.database.UserSessionEntity
import com.pik.core.network.AuthSessionDto
import com.pik.core.network.ConsentRequestDto
import com.pik.core.network.MutableAuthTokenProvider
import com.pik.core.network.LoginRequestDto
import com.pik.core.network.OnboardingSubmitRequestDto
import com.pik.core.network.PikApiService
import com.pik.core.network.RecoveryRequestDto
import com.pik.core.network.RefreshRequestDto
import com.pik.core.network.RegisterRequestDto
import com.pik.core.network.RevokeSessionsRequestDto
import com.pik.domain.auth.AccountStatus
import com.pik.domain.auth.AuthMethod
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.AuthSession
import com.pik.domain.auth.ConsentRecord
import com.pik.domain.auth.OnboardingSubmission
import com.pik.domain.auth.VerificationOutcome
import com.pik.domain.auth.VerificationSnapshot
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Production-structured AuthRepository backed by PikApiService + SQLCipher Room UserSessionDao.
 * SMS/Passkey external providers remain honestly BLOCKED until vendor credentials are provisioned.
 */
@Singleton
class DefaultAuthRepository @Inject constructor(
    private val apiService: PikApiService,
    private val tokenProvider: MutableAuthTokenProvider,
    private val userSessionDao: UserSessionDao,
) : AuthRepository {

    override suspend fun requestOtp(destination: String, method: AuthMethod): Result<Unit> {
        return Result.failure(
            IllegalStateException("OTP provider credentials not configured (BLOCKED for production)."),
        )
    }

    override suspend fun verifyOtp(destination: String, code: String): Result<AuthSession> {
        return Result.failure(
            IllegalStateException("OTP verification requires live backend credentials (BLOCKED)."),
        )
    }

    override suspend fun signInWithPasskey(challengeResponseJson: String): Result<AuthSession> {
        return Result.failure(
            IllegalStateException("Passkey RP server endpoint not yet configured (BLOCKED)."),
        )
    }

    override suspend fun revokeSession(sessionId: String): Result<Unit> = runCatching {
        require(sessionId.isNotBlank()) { "sessionId must not be blank" }
        apiService.revokeSessions(RevokeSessionsRequestDto(sessionId = sessionId))
    }

    override suspend fun revokeAllOtherSessions(): Result<Unit> = runCatching {
        apiService.revokeSessions(RevokeSessionsRequestDto(revokeAllOther = true))
    }

    override suspend fun register(
        email: String,
        password: String,
        displayName: String,
        dateOfBirthIso: String,
        phone: String?,
    ): Result<AuthSession> = runCatching {
        val dto = apiService.register(
            RegisterRequestDto(
                email = email,
                password = password,
                displayName = displayName,
                dateOfBirth = dateOfBirthIso,
                phone = phone,
            ),
        ).data
        persistSession(dto, displayName)
    }

    override suspend fun login(email: String, password: String): Result<AuthSession> = runCatching {
        val dto = apiService.login(LoginRequestDto(email = email, password = password)).data
        persistSession(dto, email.substringBefore("@"))
    }

    override suspend fun refreshSession(refreshToken: String): Result<AuthSession> = runCatching {
        val dto = apiService.refreshSession(RefreshRequestDto(refreshToken = refreshToken)).data
        persistSession(dto, "Pik Member")
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        runCatching { apiService.logout() }
        tokenProvider.clearSessionTokens()
        userSessionDao.clearAll()
    }

    override suspend fun requestRecovery(email: String): Result<String> = runCatching {
        apiService.requestRecovery(RecoveryRequestDto(email = email)).data.notice
    }

    override suspend fun initiateAccountDeletion(): Result<AccountStatus> = runCatching {
        val dto = apiService.deleteAccount().data
        tokenProvider.clearSessionTokens()
        userSessionDao.clearAll()
        parseAccountStatus(dto.accountStatus)
    }

    override suspend fun startAgeVerification(): Result<VerificationSnapshot> = runCatching {
        val dto = apiService.startVerification().data
        VerificationSnapshot(
            accountStatus = parseAccountStatus(dto.accountStatus),
            verificationOutcome = parseVerificationOutcome(dto.status),
            providerConfigured = dto.providerConfigured,
            failureReason = dto.failureReason,
            notice = dto.notice,
        )
    }

    override suspend fun getVerificationStatus(): Result<VerificationSnapshot> = runCatching {
        val dto = apiService.getVerificationStatus().data
        VerificationSnapshot(
            accountStatus = parseAccountStatus(dto.accountStatus),
            verificationOutcome = parseVerificationOutcome(dto.verificationStatus),
            providerConfigured = dto.providerConfigured,
            failureReason = dto.failureReason,
            notice = dto.notice,
        )
    }

    override suspend fun recordConsent(
        consentType: String,
        granted: Boolean,
        policyVersion: String,
    ): Result<ConsentRecord> = runCatching {
        val dto = apiService.recordConsent(
            ConsentRequestDto(
                consentType = consentType,
                granted = granted,
                policyVersion = policyVersion,
            ),
        ).data
        ConsentRecord(
            consentType = dto.consentType,
            granted = dto.granted,
            policyVersion = dto.policyVersion,
            recordedAt = dto.recordedAt,
        )
    }

    override suspend fun submitOnboarding(submission: OnboardingSubmission): Result<String> = runCatching {
        val dto = apiService.submitOnboarding(
            OnboardingSubmitRequestDto(
                selectedModes = submission.selectedModes.toList(),
                questionnaireAnswers = submission.questionnaireAnswers,
                profileSetupStep = submission.profileSetupStep,
            ),
        ).data
        dto.completedAt ?: ""
    }

    private suspend fun persistSession(dto: AuthSessionDto, displayName: String): AuthSession {
        tokenProvider.persistSessionTokens(
            accessToken = dto.accessToken,
            refreshToken = dto.refreshToken,
            tokenFamilyId = dto.sessionId,
        )
        userSessionDao.upsert(
            UserSessionEntity(
                userId = dto.userId,
                displayName = displayName,
                activeMode = "FRIENDS",
                isAgeVerified = dto.ageEligible18Plus,
                updatedAtEpochMs = System.currentTimeMillis(),
            ),
        )
        return AuthSession(
            sessionId = dto.sessionId,
            userId = dto.userId,
            ageEligible18Plus = dto.ageEligible18Plus,
            mfaEnabled = false,
            accessToken = dto.accessToken,
            refreshToken = dto.refreshToken,
            accountStatus = parseAccountStatus(dto.accountStatus),
            verificationOutcome = parseVerificationOutcome(dto.verificationStatus),
        )
    }

    private fun parseAccountStatus(raw: String): AccountStatus =
        AccountStatus.entries.firstOrNull { it.name == raw } ?: AccountStatus.ACTIVE

    private fun parseVerificationOutcome(raw: String): VerificationOutcome =
        VerificationOutcome.entries.firstOrNull { it.name == raw } ?: VerificationOutcome.PENDING
}
