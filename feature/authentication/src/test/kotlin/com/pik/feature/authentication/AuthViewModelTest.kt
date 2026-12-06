package com.pik.feature.authentication

import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AuthMethod
import com.pik.domain.auth.AuthRepository
import com.pik.domain.auth.AuthSession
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
        coEvery { repository.requestOtp("+919876543210", AuthMethod.PHONE_OTP) } returns Result.success(Unit)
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
}
