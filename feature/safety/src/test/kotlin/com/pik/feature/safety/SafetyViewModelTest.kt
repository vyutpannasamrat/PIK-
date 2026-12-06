package com.pik.feature.safety

import com.pik.core.designsystem.PikUiState
import com.pik.domain.safety.ModerationCase
import com.pik.domain.safety.ReportCategory
import com.pik.domain.safety.SafetyRepository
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
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SafetyViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val safetyRepo: SafetyRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `blockUser and submitReport update safety state`() = runTest {
        coEvery { safetyRepo.blockUser("u2") } returns Result.success(listOf("u2"))
        coEvery { safetyRepo.submitReport(any()) } returns Result.success(
            ModerationCase("case-1", "u2", "HARASSMENT", "OPEN", null, "2026-12-06T00:00:00Z"),
        )

        val vm = SafetyViewModel(safetyRepo)
        vm.blockUser("u2")
        advanceUntilIdle()
        assertEquals(listOf("u2"), (vm.uiState.value as PikUiState.Success).data.blockedUserIds)

        vm.submitReport("u2", ReportCategory.HARASSMENT, "Abusive messages")
        advanceUntilIdle()
        assertEquals("case-1", (vm.uiState.value as PikUiState.Success).data.lastCreatedCase?.id)
    }
}
