package com.pik.feature.onboarding

import com.pik.core.designsystem.PikUiState
import com.pik.domain.auth.AuthRepository
import com.pik.domain.discovery.ConnectionMode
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
class OnboardingViewModelTest {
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
    fun `submitOnboarding completes and sets completedAt`() = runTest {
        coEvery { repository.submitOnboarding(any()) } returns Result.success("2026-12-06T12:00:00Z")
        val viewModel = OnboardingViewModel(repository)

        viewModel.toggleMode(ConnectionMode.DATING)
        viewModel.updateQuestionnaire("Warm", "Books & Chai", "Hello Pik!")
        viewModel.submitOnboarding()
        advanceUntilIdle()

        val state = viewModel.uiState.value as PikUiState.Success
        assertEquals("2026-12-06T12:00:00Z", state.data.completedAt)
        assertTrue(ConnectionMode.DATING in state.data.selectedModes)
    }
}
