package com.pik.feature.discovery

import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.DiscoveryCandidate
import com.pik.domain.discovery.DiscoveryRepository
import com.pik.domain.discovery.MatchingRepository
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
class DiscoverViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val discoveryRepo: DiscoveryRepository = mockk()
    private val matchingRepo: MatchingRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadCandidates and sendConnectionRequest update UI state`() = runTest {
        val candidate = DiscoveryCandidate(
            userId = "u2",
            displayName = "Ananya",
            city = "Bengaluru",
            profession = "Designer",
            sharedInterests = listOf("Coffee"),
            ageVerified18Plus = true,
            friendsEnabled = true,
            datingEnabled = true,
            casualEnabled = false,
            explanation = "FRIENDS mode match · 1 shared interest(s)",
        )
        coEvery { discoveryRepo.discoverCandidates(any(), any(), any(), any()) } returns Result.success(listOf(candidate))
        coEvery { matchingRepo.sendConnectionRequest("u2", ConnectionMode.FRIENDS, "") } returns Result.success("PENDING_ONE_SIDED")

        val vm = DiscoverViewModel(discoveryRepo, matchingRepo)
        vm.loadCandidates(listOf(candidate))
        advanceUntilIdle()

        val loaded = vm.uiState.value as PikUiState.Success
        assertEquals(1, loaded.data.candidates.size)

        vm.sendConnectionRequest("u2")
        advanceUntilIdle()
        val afterReq = vm.uiState.value as PikUiState.Success
        assertEquals("Connection request sent.", afterReq.data.statusMessage)
    }
}
