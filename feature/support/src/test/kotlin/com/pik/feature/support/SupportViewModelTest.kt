package com.pik.feature.support

import com.pik.core.designsystem.PikUiState
import com.pik.domain.support.SupportRepository
import com.pik.domain.support.SupportTicketItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SupportViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `submitTicket delegates to SupportRepository and prepends created ticket`() = runTest {
        val fakeRepo = object : SupportRepository {
            override suspend fun listTickets(): Result<List<SupportTicketItem>> = Result.success(emptyList())
            override suspend fun createTicket(
                categorySlug: String,
                subject: String,
                description: String,
            ): Result<SupportTicketItem> = Result.success(
                SupportTicketItem(
                    id = "t-1",
                    ticketNumber = "PIK-SUP-1001",
                    categorySlug = categorySlug,
                    categoryName = "Account & Login",
                    subject = subject,
                    status = "SUBMITTED",
                    priority = "NORMAL",
                    createdAt = "2026-12-07T00:00:00Z",
                ),
            )
        }
        val vm = SupportViewModel(fakeRepo)
        vm.submitTicket(SupportCategory.ACCOUNT_LOGIN, "Login issue", "Cannot refresh token")
        val state = vm.uiState.value as PikUiState.Success
        assertEquals(1, state.data.tickets.size)
        assertEquals("PIK-SUP-1001", state.data.tickets.first().ticketNumber)
        assertTrue(state.data.statusMessage?.contains("PIK-SUP-1001") == true)
    }
}
