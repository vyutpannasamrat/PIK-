package com.pik.feature.intelligence

import com.pik.core.designsystem.PikUiState
import com.pik.domain.settings.RelationshipInsightSummary
import com.pik.domain.settings.SettingsAndAnalyticsRepository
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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RelationshipInsightsViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repo: SettingsAndAnalyticsRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `enforces consent gate and returns deterministic non-AI summary`() = runTest {
        coEvery { repo.fetchRelationshipInsights(true, 2, 5) } returns Result.success(
            RelationshipInsightSummary(true, false, "2 sent vs 5 received", "Deterministic only"),
        )

        val vm = RelationshipInsightsViewModel(repo)
        vm.loadInsights(false, 2, 5)
        assertTrue(vm.uiState.value is PikUiState.Error)

        vm.loadInsights(true, 2, 5)
        advanceUntilIdle()
        val data = (vm.uiState.value as PikUiState.Success).data
        assertTrue(data.deterministicOnly)
        assertFalse(data.aiUsed)
    }
}
