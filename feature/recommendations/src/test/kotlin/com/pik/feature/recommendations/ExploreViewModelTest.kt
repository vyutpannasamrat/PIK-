package com.pik.feature.recommendations

import com.pik.core.designsystem.PikUiState
import com.pik.domain.financial.ExperienceProposal
import com.pik.domain.financial.ExperienceRepository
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
class ExploreViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repo: ExperienceRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `proposeExperience creates proposal and respondToProposal updates status`() = runTest {
        val created = ExperienceProposal("p1", "Indie Film Night", "MOVIE", "u2", "PENDING")
        val confirmed = created.copy(status = "CONFIRMED")
        coEvery { repo.createProposal("Indie Film Night", "MOVIE", "u2") } returns Result.success(created)
        coEvery { repo.respondProposal("p1", true) } returns Result.success(confirmed)

        val vm = ExploreViewModel(repo)
        vm.proposeExperience("Indie Film Night", "MOVIE", "u2")
        advanceUntilIdle()
        assertEquals("PENDING", (vm.uiState.value as PikUiState.Success).data.proposals.first().status)

        vm.respondToProposal("p1", true)
        advanceUntilIdle()
        assertEquals("CONFIRMED", (vm.uiState.value as PikUiState.Success).data.proposals.first().status)
    }

    @Test
    fun `proposeExperience rejects blank fields with error state`() = runTest {
        val vm = ExploreViewModel(repo)
        vm.proposeExperience("", "MOVIE", "")
        assertTrue(vm.uiState.value is PikUiState.Error)
    }

    @Test
    fun `loadProposals and computeOverlap hydrate Explore state without belief inference`() = runTest {
        val p = ExperienceProposal("p2", "Music Walk", "CITY_SECRET", "u3", "PROPOSED")
        coEvery { repo.listProposals() } returns Result.success(listOf(p))
        coEvery { repo.computeCelebrationOverlap(listOf("music", "lights"), listOf("lights", "food")) } returns Result.success(0.3333)

        val vm = ExploreViewModel(repo)
        vm.loadProposals()
        advanceUntilIdle()
        assertEquals(listOf("p2"), (vm.uiState.value as PikUiState.Success).data.proposals.map { it.id })

        vm.computeOverlap(listOf("music", "lights"), listOf("lights", "food"))
        advanceUntilIdle()
        val data = (vm.uiState.value as PikUiState.Success).data
        assertEquals(0.3333, data.overlapScore!!, 0.0001)
        assertTrue(data.statusMessage!!.contains("MOD-0008"))
    }
}
