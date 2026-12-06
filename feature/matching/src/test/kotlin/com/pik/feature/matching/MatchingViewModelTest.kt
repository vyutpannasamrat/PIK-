package com.pik.feature.matching

import com.pik.core.designsystem.PikUiState
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.ConnectionRequest
import com.pik.domain.discovery.ConnectionRequestsBundle
import com.pik.domain.discovery.MatchingRepository
import com.pik.domain.discovery.MutualConnection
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
class MatchingViewModelTest {
    private val dispatcher = StandardTestDispatcher()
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
    fun `refresh and accept request loads mutual match`() = runTest {
        val req = ConnectionRequest("r1", "u1", "u2", ConnectionMode.DATING, "Hi", "PENDING", "2026-12-06T00:00:00Z")
        val match = MutualConnection("c1", "u1", "u2", ConnectionMode.DATING, "ACTIVE", "2026-12-06T00:01:00Z")

        coEvery { matchingRepo.listRequests() } returnsMany listOf(
            Result.success(ConnectionRequestsBundle(listOf(req), emptyList())),
            Result.success(ConnectionRequestsBundle(emptyList(), emptyList())),
        )
        coEvery { matchingRepo.listMatches() } returnsMany listOf(
            Result.success(emptyList()),
            Result.success(listOf(match)),
        )
        coEvery { matchingRepo.respondToRequest("r1", true) } returns Result.success("MUTUAL_MATCH_CREATED")

        val vm = MatchingViewModel(matchingRepo)
        vm.refresh()
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.incoming.size)

        vm.respond("r1", true)
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.matches.size)
    }
}
