package com.pik.data.auth

import com.pik.domain.auth.AuthMethod
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.AuthSession
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Local/staging AuthRepository stub until live Supabase Auth & SMS OTP keys are provisioned (BLOCKED).
 * Never stores passwords on device and never returns fake verified 18+ badges in production.
 */
@Singleton
class DefaultAuthRepository @Inject constructor() : AuthRepository {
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

    override suspend fun revokeSession(sessionId: String): Result<Unit> = Result.success(Unit)

    override suspend fun revokeAllOtherSessions(): Result<Unit> = Result.success(Unit)
}
