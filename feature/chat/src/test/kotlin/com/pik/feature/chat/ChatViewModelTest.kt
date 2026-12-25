package com.pik.feature.chat

import com.pik.core.database.AttachmentRecordDao
import com.pik.core.database.LocalDraftDao
import com.pik.core.database.LocalDraftEntity
import com.pik.core.designsystem.PikUiState
import com.pik.core.security.KeystoreCryptoManager
import com.pik.domain.chat.ChatConversation
import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatMessagesPage
import com.pik.domain.chat.ChatRepository
import com.pik.domain.chat.MediaUploadRepository
import com.pik.domain.chat.MessageDeliveryState
import com.pik.domain.chat.PrimaryReaction
import io.mockk.coEvery
import io.mockk.coVerify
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val chatRepo: ChatRepository = mockk()
    private val localDraftDao: LocalDraftDao = mockk(relaxed = true)
    private val mediaUploadRepo: MediaUploadRepository = mockk(relaxed = true)
    private val keystore: KeystoreCryptoManager = mockk(relaxed = true)
    private val attachmentDao: AttachmentRecordDao = mockk(relaxed = true)

    private fun newVm() = ChatViewModel(
        chatRepository = chatRepo,
        localDraftDao = localDraftDao,
        mediaUploadRepository = mediaUploadRepo,
        keystoreCryptoManager = keystore,
        attachmentRecordDao = attachmentDao,
    )

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
        coEvery { chatRepo.listConversations() } returns Result.success(emptyList())
        coEvery { localDraftDao.getByConversation(any()) } returns null
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `sendMessage and deleteMessage update thread state`() = runTest {
        val sent = ChatMessage("m1", "c1", "u1", "k1", 1L, "", MessageDeliveryState.SENT, emptyMap(), 100L)
        val deleted = sent.copy(deletedForAll = true, decryptedBody = "[Message deleted]")
        coEvery { chatRepo.sendMessage("c1", listOf("u1", "u2"), any(), "Hello", null) } returns Result.success(sent)
        coEvery { chatRepo.deleteMessage("m1") } returns Result.success(deleted)

        val vm = newVm()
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
        val vm = newVm()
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
    fun `loadMessages rejects blank conversationId, loads members and saved draft, and surfaces backend failure`() = runTest {
        val vm = newVm()
        vm.loadMessages("")
        assertTrue(vm.uiState.value is PikUiState.Error)

        coEvery { chatRepo.getMessagesPage("conv-unauth", null, 50) } returns Result.failure(SecurityException("403 FORBIDDEN"))
        vm.loadMessages("conv-unauth")
        advanceUntilIdle()
        assertTrue(vm.uiState.value is PikUiState.Error)

        coEvery { chatRepo.listConversations() } returns Result.success(
            listOf(ChatConversation("c-members", listOf("u1", "u2"), "2026-12-25T10:00:00Z")),
        )
        coEvery { localDraftDao.getByConversation("c-members") } returns LocalDraftEntity("c-members", "Saved draft", 1L)
        coEvery { chatRepo.getMessagesPage("c-members", null, 50) } returns Result.success(ChatMessagesPage(emptyList(), false))
        vm.loadMessages("c-members")
        advanceUntilIdle()
        val loaded = (vm.uiState.value as PikUiState.Success).data
        assertEquals(listOf("u1", "u2"), loaded.conversations.single().members)
        assertEquals("Saved draft", loaded.draftText)
    }

    @Test
    fun `failed send preserves thread and retries with identical idempotency key`() = runTest {
        val existing = ChatMessage("m0", "c1", "u2", "k0", 1L, "Hi", MessageDeliveryState.READ, emptyMap(), 50L)
        val sent = ChatMessage("m1", "c1", "u1", "k1", 2L, "Retry me", MessageDeliveryState.SENT, emptyMap(), 100L)
        val capturedKeys = mutableListOf<String>()
        coEvery { chatRepo.getMessagesPage("c1", null, 50) } returns Result.success(ChatMessagesPage(listOf(existing), false))
        coEvery {
            chatRepo.sendMessage("c1", listOf("u1", "u2"), capture(capturedKeys), "Retry me", null)
        } returnsMany listOf(Result.failure(RuntimeException("Offline")), Result.success(sent))

        val vm = newVm()
        vm.loadMessages("c1")
        advanceUntilIdle()

        vm.sendMessage("c1", listOf("u1", "u2"), "Retry me")
        advanceUntilIdle()
        val afterFail = (vm.uiState.value as PikUiState.Success).data
        assertEquals(listOf("m0"), afterFail.messages.map { it.id })
        assertNotNull(afterFail.pendingFailedSend)

        vm.retryFailedSend()
        advanceUntilIdle()
        val afterRetry = (vm.uiState.value as PikUiState.Success).data
        assertEquals(listOf("m0", "m1"), afterRetry.messages.map { it.id })
        assertNull(afterRetry.pendingFailedSend)
        assertEquals(capturedKeys[0], capturedKeys[1])
        coVerify { localDraftDao.deleteByConversation("c1") }
    }

    @Test
    fun `reactToMessage persists reaction via repository while preserving decryptedBody`() = runTest {
        val sent = ChatMessage("m1", "c1", "u1", "k1", 1L, "Hello E2EE", MessageDeliveryState.SENT, emptyMap(), createdAtEpochMs = 100L)
        val reacted = sent.copy(decryptedBody = "", reactions = mapOf("u1" to PrimaryReaction.ROSE))
        coEvery { chatRepo.sendMessage("c1", listOf("u1", "u2"), any(), "Hello E2EE", null) } returns Result.success(sent)
        coEvery { chatRepo.reactToMessage("m1", PrimaryReaction.ROSE) } returns Result.success(reacted)

        val vm = newVm()
        vm.sendMessage("c1", listOf("u1", "u2"), "Hello E2EE")
        advanceUntilIdle()

        vm.reactToMessage("m1", PrimaryReaction.ROSE)
        advanceUntilIdle()

        val msg = (vm.uiState.value as PikUiState.Success).data.messages.single()
        assertEquals("Hello E2EE", msg.decryptedBody)
        assertEquals(PrimaryReaction.ROSE, msg.reactions["u1"])
    }

    @Test
    fun `editMessage and loadEarlierMessages update E2EE thread and cursor pagination`() = runTest {
        val m2 = ChatMessage("m2", "c1", "u1", "k2", 2L, "Second", MessageDeliveryState.SENT, emptyMap(), createdAtEpochMs = 200L)
        val m1 = ChatMessage("m1", "c1", "u2", "k1", 1L, "First", MessageDeliveryState.READ, emptyMap(), createdAtEpochMs = 100L)
        val m2Edited = m2.copy(decryptedBody = "Second Edited", editedAt = "2026-12-23T12:00:00Z")
        coEvery { chatRepo.getMessagesPage("c1", null, 50) } returns Result.success(ChatMessagesPage(listOf(m2), hasMore = true))
        coEvery { chatRepo.getMessagesPage("c1", 2L, 50) } returns Result.success(ChatMessagesPage(listOf(m1), hasMore = false))
        coEvery { chatRepo.editMessage("c1", "m2", "Second Edited") } returns Result.success(m2Edited)

        val vm = newVm()
        vm.loadMessages("c1")
        advanceUntilIdle()
        assertTrue((vm.uiState.value as PikUiState.Success).data.hasMoreMessages)

        vm.loadEarlierMessages("c1")
        advanceUntilIdle()
        val paged = (vm.uiState.value as PikUiState.Success).data
        assertEquals(listOf("m1", "m2"), paged.messages.map { it.id })
        assertEquals(false, paged.hasMoreMessages)

        vm.editMessage("c1", "m2", "Second Edited")
        advanceUntilIdle()
        val updated = (vm.uiState.value as PikUiState.Success).data.messages.last()
        assertEquals("Second Edited", updated.decryptedBody)
        assertEquals("2026-12-23T12:00:00Z", updated.editedAt)
    }
}
