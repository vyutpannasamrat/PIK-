package com.pik.feature.settings

import com.pik.core.designsystem.PikUiState
import com.pik.domain.settings.AccountSettings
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
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SettingsViewModelTest {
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
    fun `updateSettings and exportData update state`() = runTest {
        val updated = AccountSettings(notificationMode = "QUIET")
        coEvery { repo.updateSettings(updated) } returns Result.success(updated)
        coEvery { repo.exportDsarData() } returns Result.success("Exported for u1")

        val vm = SettingsViewModel(repo)
        vm.updateSettings(updated)
        advanceUntilIdle()
        assertEquals("QUIET", (vm.uiState.value as PikUiState.Success).data.settings.notificationMode)

        vm.exportData()
        advanceUntilIdle()
        assertEquals("Exported for u1", (vm.uiState.value as PikUiState.Success).data.exportStatus)
    }

    @Test
    fun `loadSettings and mutation failures surface honest errors without wiping state`() = runTest {
        coEvery { repo.getSettings() } returns Result.failure(IllegalStateException("Network down"))
        val vm = SettingsViewModel(repo)
        vm.loadSettings()
        advanceUntilIdle()
        assertTrue(vm.uiState.value is PikUiState.Error)

        val initial = AccountSettings(notificationMode = "QUIET")
        coEvery { repo.getSettings() } returns Result.success(initial)
        vm.loadSettings()
        advanceUntilIdle()

        coEvery { repo.updateSettings(any()) } returns Result.failure(IllegalStateException("503 unavailable"))
        vm.updateSettings(AccountSettings(notificationMode = "OFF"))
        advanceUntilIdle()
        val afterFail = (vm.uiState.value as PikUiState.Success).data
        assertEquals("QUIET", afterFail.settings.notificationMode)
        assertTrue(afterFail.statusMessage!!.contains("503"))
    }
}
