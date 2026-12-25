package com.pik.feature.expenses

import com.pik.core.database.UserSessionDao
import com.pik.core.database.UserSessionEntity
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.math.BigDecimal

@OptIn(ExperimentalCoroutinesApi::class)
class DuoWalletViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repo: DuoExpenseRepository = mockk()
    private val sessionDao: UserSessionDao = mockk()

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

        val vm = DuoWalletViewModel(repo, sessionDao)
        vm.addSharedExpense("c1", "Dinner", BigDecimal("150.25"), shares)
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.expenses.size)

        vm.confirmSettlement("c1")
        advanceUntilIdle()
        assertEquals(BigDecimal.ZERO, (vm.uiState.value as PikUiState.Success).data.netAgreedBalance)
    }

    @Test
    fun `addSplitExpenseForSignedInUser rejects signed-out state and uses real session userId`() = runTest {
        val vm = DuoWalletViewModel(repo, sessionDao)
        coEvery { sessionDao.getLatest() } returns null
        vm.addSplitExpenseForSignedInUser("conn-real", "Coffee", BigDecimal("100.00"), "u2")
        advanceUntilIdle()
        assertTrue((vm.uiState.value as PikUiState.Success).data.statusMessage!!.contains("sign in"))

        val expectedShares = listOf(
            ExpenseShare("u-real", BigDecimal("50.00"), true),
            ExpenseShare("u2", BigDecimal("50.00"), false),
        )
        val saved = ExpenseRecord("e2", "conn-real", "u-real", BigDecimal("100.00"), "INR", "Coffee", true, expectedShares)
        coEvery { sessionDao.getLatest() } returns UserSessionEntity("u-real", "Alice", "FRIENDS", true, 1L)
        coEvery { repo.createExpense("conn-real", "Coffee", BigDecimal("100.00"), expectedShares, any()) } returns Result.success(saved)
        vm.addSplitExpenseForSignedInUser("conn-real", "Coffee", BigDecimal("100.00"), "u2")
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.expenses.size)
    }
}
