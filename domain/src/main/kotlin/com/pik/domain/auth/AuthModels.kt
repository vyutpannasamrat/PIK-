package com.pik.domain.auth

enum class AuthMethod {
    PHONE_OTP,
    EMAIL_PASSWORD,
    GOOGLE_SIGN_IN,
    PASSKEY_FIDO2,
}

data class AuthSession(
    val sessionId: String,
    val userId: String,
    val ageEligible18Plus: Boolean,
    val mfaEnabled: Boolean,
)

interface AuthRepository {
    suspend fun requestOtp(destination: String, method: AuthMethod): Result<Unit>
    suspend fun verifyOtp(destination: String, code: String): Result<AuthSession>
    suspend fun signInWithPasskey(challengeResponseJson: String): Result<AuthSession>
    suspend fun revokeSession(sessionId: String): Result<Unit>
    suspend fun revokeAllOtherSessions(): Result<Unit>
}
