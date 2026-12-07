package com.pik.feature.calls

import com.pik.core.designsystem.PikUiState
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CallsViewModelTest {

    @Test
    fun `deferred TURN provider reports calls unavailable and never generates fake credentials`() = runTest {
        val provider = DefaultDeferredTurnConfigProvider()
        assertFalse(provider.isTurnConfigured())
        assertTrue(provider.getIceServers().isEmpty())

        val vm = CallsViewModel(provider)
        val initial = (vm.uiState.value as PikUiState.Success).data
        assertFalse(initial.callsAvailable)
        assertEquals(CallState.IDLE, initial.callState)
        assertTrue(initial.statusNotice.contains("unavailable", ignoreCase = true))

        vm.startCall("peer-1", videoEnabled = true)
        val afterStart = (vm.uiState.value as PikUiState.Success).data
        assertEquals(CallState.IDLE, afterStart.callState)
        assertFalse(afterStart.callsAvailable)
        assertFalse(afterStart.videoEnabled)
    }

    @Test
    fun `future TurnConfigProvider remains injectable`() = runTest {
        val futureProvider = object : TurnConfigProvider {
            override suspend fun getIceServers(): List<IceServerConfig> =
                listOf(IceServerConfig(urls = listOf("turns:turn.pik.example:5349?transport=tcp"), username = "u", credential = "c"))

            override fun isTurnConfigured(): Boolean = true
        }
        val vm = CallsViewModel(futureProvider)
        val initial = (vm.uiState.value as PikUiState.Success).data
        assertTrue(initial.callsAvailable)
    }
}
