package com.pik.feature.chat

/**
 * Multi-image attachment security policy & independent stateful pipeline (F-08 / F-22).
 * Enforces allowlisted MIME types, per-file/aggregate limits, max count, and per-item state isolation.
 */
object MediaAttachmentPolicy {
    const val MAX_IMAGES_PER_MESSAGE = 5
    const val MAX_IMAGE_BYTES = 10L * 1024L * 1024L
    const val MAX_TOTAL_MESSAGE_BYTES = 25L * 1024L * 1024L
    const val MAX_IMAGE_DIMENSION_PX = 8192

    val ALLOWED_IMAGE_MIME_TYPES = setOf("image/jpeg", "image/png", "image/webp")
}

sealed interface AttachmentUploadState {
    data object Pending : AttachmentUploadState
    data object Validating : AttachmentUploadState
    data object Compressing : AttachmentUploadState
    data object Encrypting : AttachmentUploadState
    data object Uploading : AttachmentUploadState
    data class Completed(val remoteObjectId: String) : AttachmentUploadState
    data class Failed(val userMessage: String) : AttachmentUploadState
    data object Cancelled : AttachmentUploadState
}

data class PhotoAttachmentDraft(
    val localId: String,
    val uriString: String,
    val mimeType: String?,
    val sizeBytes: Long,
    val widthPx: Int,
    val heightPx: Int,
    val uploadState: AttachmentUploadState = AttachmentUploadState.Pending,
)

object MultiImageAttachmentValidator {

    fun validateCandidate(
        candidate: PhotoAttachmentDraft,
        existingAccepted: List<PhotoAttachmentDraft>,
    ): PhotoAttachmentDraft {
        if (existingAccepted.size >= MediaAttachmentPolicy.MAX_IMAGES_PER_MESSAGE) {
            return candidate.copy(
                uploadState = AttachmentUploadState.Failed("Maximum ${MediaAttachmentPolicy.MAX_IMAGES_PER_MESSAGE} images per message."),
            )
        }
        val mime = candidate.mimeType?.lowercase()
        if (mime == null || mime !in MediaAttachmentPolicy.ALLOWED_IMAGE_MIME_TYPES) {
            return candidate.copy(uploadState = AttachmentUploadState.Failed("Unsupported image format."))
        }
        if (candidate.sizeBytes <= 0L || candidate.sizeBytes > MediaAttachmentPolicy.MAX_IMAGE_BYTES) {
            return candidate.copy(uploadState = AttachmentUploadState.Failed("Image must be between 1 B and 10 MB."))
        }
        if (candidate.widthPx <= 0 || candidate.heightPx <= 0 ||
            candidate.widthPx > MediaAttachmentPolicy.MAX_IMAGE_DIMENSION_PX ||
            candidate.heightPx > MediaAttachmentPolicy.MAX_IMAGE_DIMENSION_PX
        ) {
            return candidate.copy(uploadState = AttachmentUploadState.Failed("Image dimensions exceed safe limits."))
        }
        val currentTotal = existingAccepted.sumOf { it.sizeBytes }
        if (currentTotal + candidate.sizeBytes > MediaAttachmentPolicy.MAX_TOTAL_MESSAGE_BYTES) {
            return candidate.copy(uploadState = AttachmentUploadState.Failed("Total message attachments exceed 25 MB."))
        }
        return candidate.copy(uploadState = AttachmentUploadState.Pending)
    }

    fun validateBatch(
        candidates: List<PhotoAttachmentDraft>,
        existingAccepted: List<PhotoAttachmentDraft> = emptyList(),
    ): List<PhotoAttachmentDraft> {
        val acceptedSoFar = existingAccepted.toMutableList()
        return candidates.map { item ->
            val validated = validateCandidate(item, acceptedSoFar)
            if (validated.uploadState !is AttachmentUploadState.Failed) {
                acceptedSoFar.add(validated)
            }
            validated
        }
    }
}
