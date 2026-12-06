package com.pik.feature.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

sealed interface ComposerAttachmentStatus {
    data object Selected : ComposerAttachmentStatus
    data object Validating : ComposerAttachmentStatus
    data object Ready : ComposerAttachmentStatus
    data class Uploading(val bytesSent: Long, val totalBytes: Long?) : ComposerAttachmentStatus
    data class Uploaded(val remoteMediaId: String) : ComposerAttachmentStatus
    data class Failed(val message: String, val retryable: Boolean) : ComposerAttachmentStatus
    data object Cancelled : ComposerAttachmentStatus
}

data class ComposerAttachmentItem(
    val id: String,
    val uriString: String,
    val status: ComposerAttachmentStatus = ComposerAttachmentStatus.Selected,
)

data class ComposerAttachmentUiState(
    val items: List<ComposerAttachmentItem> = emptyList(),
) {
    /** Option A send policy (PIK-ANDROID-MEDIA-05): send allowed once all attached items are Uploaded. */
    val canSendWithAttachments: Boolean
        get() = items.isEmpty() || items.all { it.status is ComposerAttachmentStatus.Uploaded }
}

interface ChatMediaRepository {
    suspend fun validateUri(uriString: String): Result<Unit>
    suspend fun uploadEncrypted(
        attachmentId: String,
        uriString: String,
        onProgress: (sent: Long, total: Long?) -> Unit,
    ): Result<String>

    suspend fun cleanupTemporaryData(attachmentId: String)
    fun isRetryable(error: Throwable): Boolean
}

/**
 * Manages independent per-attachment validation, E2EE upload, retry, cancellation,
 * and Option A send-readiness (PIK-ANDROID-MEDIA-05 / ADR-036).
 */
class ChatAttachmentViewModel(
    private val repository: ChatMediaRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(ComposerAttachmentUiState())
    val state: StateFlow<ComposerAttachmentUiState> = _state.asStateFlow()

    private val activeJobs = mutableMapOf<String, Job>()

    fun addUris(uriStrings: List<String>) {
        val current = _state.value.items
        val remaining = (MediaAttachmentPolicy.MAX_IMAGES_PER_MESSAGE - current.size).coerceAtLeast(0)
        if (remaining == 0) return

        val newItems = uriStrings.take(remaining).map { uri ->
            ComposerAttachmentItem(id = UUID.randomUUID().toString(), uriString = uri)
        }
        _state.update { it.copy(items = it.items + newItems) }
        newItems.forEach { startUpload(it.id) }
    }

    fun remove(id: String) {
        activeJobs.remove(id)?.cancel()
        _state.update { current -> current.copy(items = current.items.filterNot { it.id == id }) }
        viewModelScope.launch { repository.cleanupTemporaryData(id) }
    }

    fun retry(id: String) {
        val item = _state.value.items.firstOrNull { it.id == id } ?: return
        val failed = item.status as? ComposerAttachmentStatus.Failed ?: return
        if (failed.retryable) startUpload(id)
    }

    private fun startUpload(id: String) {
        if (activeJobs[id]?.isActive == true) return
        val item = _state.value.items.firstOrNull { it.id == id } ?: return

        activeJobs[id] = viewModelScope.launch {
            updateStatus(id, ComposerAttachmentStatus.Validating)
            try {
                repository.validateUri(item.uriString).getOrThrow()
                updateStatus(id, ComposerAttachmentStatus.Ready)

                val remoteId = repository.uploadEncrypted(item.id, item.uriString) { sent, total ->
                    updateStatus(id, ComposerAttachmentStatus.Uploading(sent, total))
                }.getOrThrow()

                updateStatus(id, ComposerAttachmentStatus.Uploaded(remoteId))
            } catch (cancelled: CancellationException) {
                updateStatus(id, ComposerAttachmentStatus.Cancelled)
                throw cancelled
            } catch (error: Throwable) {
                updateStatus(
                    id,
                    ComposerAttachmentStatus.Failed(
                        message = "Unable to upload attachment. Please retry or remove.",
                        retryable = repository.isRetryable(error),
                    ),
                )
            }
        }
    }

    private fun updateStatus(id: String, status: ComposerAttachmentStatus) {
        _state.update { current ->
            current.copy(items = current.items.map { if (it.id == id) it.copy(status = status) else it })
        }
    }

    override fun onCleared() {
        activeJobs.values.forEach(Job::cancel)
        activeJobs.clear()
        super.onCleared()
    }
}
