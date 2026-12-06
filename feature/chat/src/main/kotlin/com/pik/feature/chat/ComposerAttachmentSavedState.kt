package com.pik.feature.chat

import androidx.lifecycle.SavedStateHandle
import kotlinx.coroutines.flow.StateFlow

enum class DurableAttachmentStatus {
    SELECTED,
    VALIDATING,
    READY,
    COPYING,
    COMPRESSING,
    ENCRYPTING,
    QUEUED,
    UPLOADING,
    UPLOADED,
    FAILED,
    ACCESS_REVOKED,
    CANCELLED,
}

/**
 * Restores only lightweight attachment IDs via SavedStateHandle across process death
 * (never raw image bytes, encryption keys, or tokens — ADR-035).
 */
class ComposerAttachmentSavedState(
    private val savedStateHandle: SavedStateHandle,
) {
    val attachmentIds: StateFlow<List<String>> =
        savedStateHandle.getStateFlow(KEY_ATTACHMENT_IDS, emptyList())

    fun addIds(ids: List<String>) {
        val merged = (attachmentIds.value + ids)
            .distinct()
            .take(MediaAttachmentPolicy.MAX_IMAGES_PER_MESSAGE)
        savedStateHandle[KEY_ATTACHMENT_IDS] = merged
    }

    fun removeId(id: String) {
        savedStateHandle[KEY_ATTACHMENT_IDS] = attachmentIds.value.filterNot { it == id }
    }

    fun clear() {
        savedStateHandle[KEY_ATTACHMENT_IDS] = emptyList<String>()
    }

    companion object {
        private const val KEY_ATTACHMENT_IDS = "composer_attachment_ids"
    }
}
