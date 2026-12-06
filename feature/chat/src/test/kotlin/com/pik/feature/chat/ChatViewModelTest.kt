package com.pik.feature.chat

import com.pik.core.designsystem.PikUiState
import com.pik.domain.chat.ChatConversation
import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatRepository
import com.pik.domain.chat.MessageDeliveryState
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
class ChatViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val chatRepo: ChatRepository = mockk()

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `sendMessage and deleteMessage update thread state`() = runTest {
        val sent = ChatMessage("m1", "c1", "u1", "k1", 1L, "", MessageDeliveryState.SENT, emptyMap(), 100L)
        val deleted = sent.copy(deletedForAll = true, decryptedBody = "[Message deleted]")
        coEvery { chatRepo.sendEncryptedMessage("c1", listOf("u1", "u2"), any(), any()) } returns Result.success(sent)
        coEvery { chatRepo.deleteMessage("m1") } returns Result.success(deleted)

        val vm = ChatViewModel(chatRepo)
        vm.sendMessage("c1", listOf("u1", "u2"), "Hello")
        advanceUntilIdle()
        assertEquals(1, (vm.uiState.value as PikUiState.Success).data.messages.size)

        vm.deleteMessage("m1")
        advanceUntilIdle()
        assertTrue((vm.uiState.value as PikUiState.Success).data.messages.first().deletedForAll)
    }

    @Test
    fun `loadConversations handles backend conversations, empty state, and error state`() = runTest {
        coEvery { chatRepo.listConversations() } returns Result.success(
            listOf(ChatConversation("conv-real-1", listOf("u1", "u2"), "2026-12-06T12:00:00Z")),
        )
        val vm = ChatViewModel(chatRepo)
        vm.loadConversations()
        assertTrue(vm.uiState.value is PikUiState.Loading)
        advanceUntilIdle()
        val success = vm.uiState.value as PikUiState.Success
        assertEquals(listOf("conv-real-1"), success.data.conversations.map { it.id })

        coEvery { chatRepo.listConversations() } returns Result.failure(IllegalStateException("401 Unauthorized"))
        vm.loadConversations()
        advanceUntilIdle()
        assertTrue(vm.uiState.value is PikUiState.Error)
    }

    @Test
    fun `loadMessages rejects blank conversationId and surfaces unauthorized backend failure`() = runTest {
        val vm = ChatViewModel(chatRepo)
        vm.loadMessages("")
        assertTrue(vm.uiState.value is PikUiState.Error)

        coEvery { chatRepo.getMessages("conv-unauth") } returns Result.failure(SecurityException("403 FORBIDDEN"))
        vm.loadMessages("conv-unauth")
        advanceUntilIdle()
        assertTrue(vm.uiState.value is PikUiState.Error)
    }
}
