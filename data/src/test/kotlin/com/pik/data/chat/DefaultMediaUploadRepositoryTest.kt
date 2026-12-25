package com.pik.data.chat

import com.pik.core.network.ApiEnvelopeDto
import com.pik.core.network.MediaDeleteRequestDto
import com.pik.core.network.MediaObjectDto
import com.pik.core.network.MediaUploadBytesRequestDto
import com.pik.core.network.MediaUploadRequestDto
import com.pik.core.network.MediaUploadUrlResponseDto
import com.pik.core.network.PikApiService
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DefaultMediaUploadRepositoryTest {

    @Test
    fun `fails honestly with 503 when object storage is not configured`() = runTest {
        val api = mockk<PikApiService>()
        coEvery { api.requestMediaUploadUrl(any<MediaUploadRequestDto>()) } returns ApiEnvelopeDto(
            data = MediaUploadUrlResponseDto("media-1", "sig-1", 999999L, objectStorageConfigured = false),
            correlationId = "c1",
        )
        val repo = DefaultMediaUploadRepository(api)
        val res = repo.authorizeAndUploadEncrypted("CHAT_ATTACHMENT", "application/octet-stream", ByteArray(48), "idem-1")
        assertTrue(res.isFailure)
        assertTrue(res.exceptionOrNull()!!.message!!.contains("503"))
        coVerify(exactly = 0) { api.uploadMediaBytes(any()) }
    }

    @Test
    fun `uploads encrypted bytes when storage is configured and deletes cleanly`() = runTest {
        val api = mockk<PikApiService>()
        coEvery { api.requestMediaUploadUrl(any<MediaUploadRequestDto>()) } returns ApiEnvelopeDto(
            data = MediaUploadUrlResponseDto("media-2", "sig-2", 999999L, objectStorageConfigured = true),
            correlationId = "c2",
        )
        coEvery { api.uploadMediaBytes(any<MediaUploadBytesRequestDto>()) } returns ApiEnvelopeDto(
            data = MediaObjectDto(id = "media-2", objectKey = "chat_attachment/u1/media-2.enc", sizeBytes = 48, status = "READY"),
            correlationId = "c3",
        )
        coEvery { api.deleteMedia(MediaDeleteRequestDto("media-2")) } returns ApiEnvelopeDto(
            data = mapOf("status" to "DELETED"),
            correlationId = "c4",
        )

        val repo = DefaultMediaUploadRepository(api)
        val uploaded = repo.authorizeAndUploadEncrypted("CHAT_ATTACHMENT", "application/octet-stream", ByteArray(48) { 1 }, "idem-2")
        assertEquals("media-2", uploaded.getOrThrow())
        assertTrue(repo.deleteMedia("media-2").isSuccess)
    }
}
