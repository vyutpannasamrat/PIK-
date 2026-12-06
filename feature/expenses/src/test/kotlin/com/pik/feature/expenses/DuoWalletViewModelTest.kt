package com.pik.feature.expenses

import com.pik.core.designsystem.PikUiState
import com.pik.domain.financial.DuoExpenseRepository
import com.pik.domain.financial.ExpenseRecord
import com.pik.domain.financial.ExpenseShare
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
import java.math.BigDecimal

@OptIn(ExperimentalCoroutinesApi::class)
class DuoWalletViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repo: DuoExpenseRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `addSharedExpense and confirmSettlement use exact BigDecimal math`() = runTest {
        val shares = listOf(
            ExpenseShare("u1", BigDecimal("75.13"), false),
            ExpenseShare("u2", BigDecimal("75.12"), false),
        )
        val rec = ExpenseRecord("e1", "c1", "u1", BigDecimal("150.25"), "INR", "Dinner", true, shares)
        coEvery { repo.createExpense("c1", "Dinner", BigDecimal("150.25"), shares, any()) } returns Result.success(rec)
        coEvery { repo.confirmSettlement("c1") } returns Result.success(BigDecimal("75.12"))

        val vm = DuoWalletViewModel(repo)
        vm.addSharedExpense("c1", "Dinner", BigDecimal("150.25"), shares)
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.expenses.size)

        vm.confirmSettlement("c1")
        advanceUntilIdle()
        assertEquals(BigDecimal.ZERO, (vm.uiState.value as PikUiState.Success).data.netAgreedBalance)
    }
}
