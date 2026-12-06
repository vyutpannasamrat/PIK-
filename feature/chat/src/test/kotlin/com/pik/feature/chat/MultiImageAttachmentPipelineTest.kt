package com.pik.feature.chat

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MultiImageAttachmentPipelineTest {
    @Test
    fun `validates each image independently without failing valid siblings`() {
        val good = PhotoAttachmentDraft("1", "content://1", "image/webp", 2_000_000L, 1080, 1080)
        val badMime = PhotoAttachmentDraft("2", "content://2", "image/svg+xml", 10_000L, 500, 500)
        val oversized = PhotoAttachmentDraft("3", "content://3", "image/jpeg", 15_000_000L, 1080, 1080)

        val results = MultiImageAttachmentValidator.validateBatch(listOf(good, badMime, oversized))

        assertTrue(results[0].uploadState is AttachmentUploadState.Pending)
        assertTrue(results[1].uploadState is AttachmentUploadState.Failed)
        assertTrue(results[2].uploadState is AttachmentUploadState.Failed)
    }

    @Test
    fun `enforces max 5 images per message`() {
        val six = (1..6).map { idx ->
            PhotoAttachmentDraft("$idx", "content://$idx", "image/jpeg", 1_000_000L, 800, 800)
        }
        val results = MultiImageAttachmentValidator.validateBatch(six)
        assertEquals(5, results.count { it.uploadState is AttachmentUploadState.Pending })
        assertTrue(results[5].uploadState is AttachmentUploadState.Failed)
    }
}
