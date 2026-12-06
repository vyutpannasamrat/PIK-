package com.pik.domain.auth

enum class AuthMethod {
    PHONE_OTP,
    EMAIL_PASSWORD,
    GOOGLE_SIGN_IN,
    PASSKEY_FIDO2,
}

enum class AccountStatus {
    ACTIVE,
    PENDING_VERIFICATION,
    RESTRICTED,
    SUSPENDED,
    UNDERAGE_REJECTED,
    DELETION_PENDING,
}

enum class VerificationOutcome {
    PENDING,
    VERIFIED,
    FAILED,
}

data class AuthSession(
    val sessionId: String,
    val userId: String,
    val ageEligible18Plus: Boolean,
    val mfaEnabled: Boolean,
    val accessToken: String = "",
    val refreshToken: String = "",
    val accountStatus: AccountStatus = AccountStatus.ACTIVE,
    val verificationOutcome: VerificationOutcome = VerificationOutcome.PENDING,
)

data class VerificationSnapshot(
    val accountStatus: AccountStatus,
    val verificationOutcome: VerificationOutcome,
    val providerConfigured: Boolean,
    val failureReason: String? = null,
    val notice: String? = null,
)

data class ConsentRecord(
    val consentType: String,
    val granted: Boolean,
    val policyVersion: String,
    val recordedAt: String,
)

data class OnboardingSubmission(
    val selectedModes: Set<String>,
    val questionnaireAnswers: Map<String, String>,
    val profileSetupStep: Int,
)

interface AuthRepository {
    suspend fun requestOtp(destination: String, method: AuthMethod): Result<Unit>
    suspend fun verifyOtp(destination: String, code: String): Result<AuthSession>
    suspend fun signInWithPasskey(challengeResponseJson: String): Result<AuthSession>
    suspend fun revokeSession(sessionId: String): Result<Unit>
    suspend fun revokeAllOtherSessions(): Result<Unit>

    suspend fun register(
        email: String,
        password: String,
        displayName: String,
        dateOfBirthIso: String,
        phone: String? = null,
    ): Result<AuthSession>

    suspend fun login(email: String, password: String): Result<AuthSession>
    suspend fun refreshSession(refreshToken: String): Result<AuthSession>
    suspend fun logout(): Result<Unit>
    suspend fun requestRecovery(email: String): Result<String>
    suspend fun initiateAccountDeletion(): Result<AccountStatus>
    suspend fun startAgeVerification(): Result<VerificationSnapshot>
    suspend fun getVerificationStatus(): Result<VerificationSnapshot>
    suspend fun recordConsent(consentType: String, granted: Boolean, policyVersion: String): Result<ConsentRecord>
    suspend fun submitOnboarding(submission: OnboardingSubmission): Result<String>
}
