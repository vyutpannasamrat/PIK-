package com.pik.feature.chat

import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Test

class ComposerAttachmentSavedStateTest {
    @Test
    fun `stores deduplicated attachment IDs capped at 5 in SavedStateHandle`() {
        val state = ComposerAttachmentSavedState(SavedStateHandle())
        state.addIds(listOf("a1", "a2", "a1", "a3", "a4", "a5", "a6"))

        assertEquals(listOf("a1", "a2", "a3", "a4", "a5"), state.attachmentIds.value)

        state.removeId("a3")
        assertEquals(listOf("a1", "a2", "a4", "a5"), state.attachmentIds.value)
    }
}
