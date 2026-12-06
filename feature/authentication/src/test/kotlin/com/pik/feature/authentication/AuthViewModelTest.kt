package com.pik.feature.authentication

import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AccountStatus
import com.pik.domain.auth.AuthMethod
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.AuthSession
import com.pik.domain.auth.ConsentRecord
import com.pik.domain.auth.VerificationOutcome
import com.pik.domain.auth.VerificationSnapshot
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repository: AuthRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `requestOtp transitions to Success with otpSent when repository succeeds`() = runTest {
        coEvery { repository.requestOtp("+919876543210", AuthMethod.EMAIL_PASSWORD) } returns Result.success(Unit)
        val viewModel = AuthViewModel(repository)

        viewModel.requestOtp("+919876543210")
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is PikUiState.Success && state.data.otpSent)
    }

    @Test
    fun `requestOtp emits non-enumerating error on short input`() = runTest {
        val viewModel = AuthViewModel(repository)
        viewModel.requestOtp("12")

        assertTrue(viewModel.uiState.value is PikUiState.Error)
    }

    @Test
    fun `underage registration routes to ACCOUNT_RESTRICTED`() = runTest {
        coEvery {
            repository.register("young@example.com", "Password123!", "Young", "2012-01-01", null)
        } returns Result.failure(IllegalStateException("UNDERAGE_RESTRICTED"))

        val viewModel = AuthViewModel(repository)
        viewModel.register("young@example.com", "Password123!", "Young", "2012-01-01")
        advanceUntilIdle()

        val state = viewModel.uiState.value as PikUiState.Success
        assertEquals(AuthFlowStep.ACCOUNT_RESTRICTED, state.data.step)
    }

    @Test
    fun `verification failure and consent flow transition correctly`() = runTest {
        coEvery { repository.startAgeVerification() } returns Result.success(
            VerificationSnapshot(
                accountStatus = AccountStatus.ACTIVE,
                verificationOutcome = VerificationOutcome.FAILED,
                providerConfigured = true,
                failureReason = "BLURRY_ID",
            ),
        )
        coEvery { repository.recordConsent("TERMS_OF_SERVICE", true, "2026-12-01") } returns Result.success(
            ConsentRecord("TERMS_OF_SERVICE", true, "2026-12-01", "2026-12-06T00:00:00Z"),
        )
        coEvery { repository.recordConsent("PRIVACY_POLICY", true, "2026-12-01") } returns Result.success(
            ConsentRecord("PRIVACY_POLICY", true, "2026-12-01", "2026-12-06T00:00:00Z"),
        )

        val viewModel = AuthViewModel(repository)
        viewModel.startAgeVerification()
        advanceUntilIdle()
        assertEquals(AuthFlowStep.VERIFICATION_FAILED, (viewModel.uiState.value as PikUiState.Success).data.step)

        viewModel.grantRequiredConsents(termsAccepted = true, privacyAccepted = true)
        advanceUntilIdle()
        assertTrue((viewModel.uiState.value as PikUiState.Success).data.readyForOnboarding)
    }

    @Test
    fun `account deletion moves to ACCOUNT_RESTRICTED and clears session`() = runTest {
        coEvery { repository.initiateAccountDeletion() } returns Result.success(AccountStatus.DELETION_PENDING)
        val viewModel = AuthViewModel(repository)

        viewModel.initiateAccountDeletion()
        advanceUntilIdle()

        val data = (viewModel.uiState.value as PikUiState.Success).data
        assertEquals(AuthFlowStep.ACCOUNT_RESTRICTED, data.step)
        assertEquals(null, data.activeSession)
    }
}
