package com.pik.data.auth

import com.pik.core.database.UserSessionDao
import com.pik.core.database.UserSessionEntity
import com.pik.core.network.ApiEnvelopeDto
import com.pik.core.network.MutableAuthTokenProvider
import com.pik.core.network.PikApiService
import com.pik.core.network.RevokeSessionsRequestDto
import com.pik.core.network.RevokeSessionsResponseDto
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertTrue
import org.junit.Test

class DefaultAuthRepositoryTest {

    @Test
    fun `revokeSession calls backend revoke endpoint for targeted sessionId without clearing current device`() = runTest {
        val apiService = mockk<PikApiService>()
        val tokenProvider = mockk<MutableAuthTokenProvider>(relaxed = true)
        val sessionDao = mockk<UserSessionDao>(relaxed = true)
        coEvery { apiService.revokeSessions(any()) } returns ApiEnvelopeDto(
            data = RevokeSessionsResponseDto(revoked = true),
            correlationId = "c-rev-1",
        )

        val repo = DefaultAuthRepository(apiService, tokenProvider, sessionDao)
        val result = repo.revokeSession("session-other-device")

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { apiService.revokeSessions(RevokeSessionsRequestDto(sessionId = "session-other-device", revokeAllOther = false)) }
        coVerify(exactly = 0) { apiService.logout() }
        coVerify(exactly = 0) { tokenProvider.clearSessionTokens() }
    }

    @Test
    fun `revokeAllOtherSessions calls backend revoke endpoint with revokeAllOther true`() = runTest {
        val apiService = mockk<PikApiService>()
        val tokenProvider = mockk<MutableAuthTokenProvider>(relaxed = true)
        val sessionDao = mockk<UserSessionDao>(relaxed = true)
        coEvery { apiService.revokeSessions(any()) } returns ApiEnvelopeDto(
            data = RevokeSessionsResponseDto(revoked = true),
            correlationId = "c-rev-2",
        )

        val repo = DefaultAuthRepository(apiService, tokenProvider, sessionDao)
        val result = repo.revokeAllOtherSessions()

        assertTrue(result.isSuccess)
        coVerify(exactly = 1) { apiService.revokeSessions(RevokeSessionsRequestDto(sessionId = null, revokeAllOther = true)) }
    }
}
