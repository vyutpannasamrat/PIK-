package com.pik.feature.gifts

import com.pik.core.designsystem.PikUiState
import com.pik.domain.financial.ExperienceRepository
import com.pik.domain.financial.GiftRecord
import com.pik.domain.financial.GiftsBundle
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
class GiftsViewModelTest {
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
    fun `loadGifts and recordGift update gifts and suggestions`() = runTest {
        val gift = GiftRecord("g1", "", "u1", "u2", "Coffee Set", null, "BIRTHDAY")
        coEvery { repo.listGifts("BIRTHDAY") } returns Result.success(GiftsBundle(emptyList(), listOf("Coffee Set")))
        coEvery { repo.recordGift("u2", "BIRTHDAY", "Coffee Set") } returns Result.success(gift)

        val vm = GiftsViewModel(repo)
        vm.loadGifts("BIRTHDAY")
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.suggestions.size)

        vm.recordGift("u2", "BIRTHDAY", "Coffee Set")
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.gifts.size)
    }
}
