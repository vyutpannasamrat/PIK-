package com.pik.feature.chat

import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class ChatAttachmentViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val repo: ChatMediaRepository = mockk(relaxed = true)

    @Before
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `partial failure preserves successful upload and blocks Option A send until removed or retried`() = runTest {
        coEvery { repo.validateUri(any()) } returns Result.success(Unit)
        coEvery { repo.uploadEncrypted(any(), "content://ok", any()) } returns Result.success("remote-ok")
        coEvery { repo.uploadEncrypted(any(), "content://fail", any()) } returns Result.failure(IOException("timeout"))
        every { repo.isRetryable(any()) } returns true

        val vm = ChatAttachmentViewModel(repo)
        vm.addUris(listOf("content://ok", "content://fail"))
        advanceUntilIdle()

        assertEquals(2, vm.state.value.items.size)
        assertTrue(vm.state.value.items[0].status is ComposerAttachmentStatus.Uploaded)
        assertTrue(vm.state.value.items[1].status is ComposerAttachmentStatus.Failed)
        assertFalse(vm.state.value.canSendWithAttachments)

        val failedId = vm.state.value.items[1].id
        vm.remove(failedId)
        advanceUntilIdle()

        assertTrue(vm.state.value.canSendWithAttachments)
        coVerify { repo.cleanupTemporaryData(failedId) }
    }
}
