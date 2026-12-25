package com.pik.data.chat

import com.pik.core.network.MediaDeleteRequestDto
import com.pik.core.network.MediaUploadBytesRequestDto
import com.pik.core.network.MediaUploadRequestDto
import com.pik.core.network.PikApiService
import com.pik.domain.chat.MediaUploadRepository
import java.util.Base64
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Authorizes, validates, and uploads client-side AES-256-GCM encrypted media blobs
 * through the backend signed-upload contract. Fails closed when object storage is unconfigured.
 */
@Singleton
class DefaultMediaUploadRepository @Inject constructor(
    private val apiService: PikApiService,
) : MediaUploadRepository {

    override suspend fun authorizeAndUploadEncrypted(
        purpose: String,
        mimeType: String,
        ciphertext: ByteArray,
        idempotencyKey: String,
    ): Result<String> = runCatching {
        require(ciphertext.isNotEmpty()) { "Cannot upload empty encrypted attachment." }
        val authz = apiService.requestMediaUploadUrl(
            MediaUploadRequestDto(
                purpose = purpose,
                mimeType = mimeType,
                sizeBytes = ciphertext.size.toLong(),
                visibility = "PRIVATE",
            ),
        ).data

        if (!authz.objectStorageConfigured) {
            throw IllegalStateException("Storage unavailable (503): MinIO/S3 object storage is not configured.")
        }

        val uploaded = apiService.uploadMediaBytes(
            MediaUploadBytesRequestDto(
                mediaId = authz.mediaId,
                contentBase64 = Base64.getEncoder().encodeToString(ciphertext),
                uploadSignature = authz.uploadSignature,
                expiresAtMs = authz.expiresAtMs,
            ),
        ).data

        uploaded.id
    }

    override suspend fun deleteMedia(mediaId: String): Result<Unit> = runCatching {
        apiService.deleteMedia(MediaDeleteRequestDto(mediaId = mediaId))
    }
}
