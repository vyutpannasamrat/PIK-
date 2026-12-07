package com.pik.feature.chat

import android.content.Context
import android.net.Uri
import androidx.work.BackoffPolicy
import androidx.work.Constraints
import androidx.work.CoroutineWorker
import androidx.work.Data
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkerParameters
import com.pik.core.security.AttachmentAesGcmCipher
import com.pik.core.security.KeystoreCryptoManager
import java.util.concurrent.TimeUnit

interface AttachmentSignedUrlUploader {
    suspend fun uploadEncryptedBytes(
        attachmentId: String,
        conversationId: String,
        ciphertext: ByteArray,
        wrappedAttachmentKey: ByteArray,
    ): Result<String>
}

/**
 * Background WorkManager CoroutineWorker for attachment sanitization, AES-256-GCM encryption,
 * Keystore key wrapping, and signed-URL upload (REM-016 / REM-018 / REM-004).
 */
class AttachmentUploadWorker(
    appContext: Context,
    params: WorkerParameters,
    private val keystoreCryptoManager: KeystoreCryptoManager,
    private val uploader: AttachmentSignedUrlUploader,
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        val uriString = inputData.getString(KEY_URI) ?: return Result.failure()
        val attachmentId = inputData.getString(KEY_ATTACHMENT_ID) ?: return Result.failure()
        val conversationId = inputData.getString(KEY_CONVERSATION_ID) ?: return Result.failure()

        val uri = Uri.parse(uriString)
        val sanitizedBytes = runCatching {
            ExifMetadataStripper.decodeAndStripMetadata(applicationContext.contentResolver, uri)
        }.getOrElse { return Result.failure() }

        val attachmentKey = AttachmentAesGcmCipher.generateAttachmentKey()
        val ciphertext = AttachmentAesGcmCipher.encrypt(
            plaintext = sanitizedBytes,
            key = attachmentKey,
            attachmentId = attachmentId,
            conversationId = conversationId,
        )
        val wrappedKey = AttachmentAesGcmCipher.wrapAttachmentKey(attachmentKey, keystoreCryptoManager)

        return uploader.uploadEncryptedBytes(
            attachmentId = attachmentId,
            conversationId = conversationId,
            ciphertext = ciphertext,
            wrappedAttachmentKey = wrappedKey,
        ).fold(
            onSuccess = { remoteObjectKey ->
                Result.success(Data.Builder().putString(KEY_REMOTE_OBJECT_KEY, remoteObjectKey).build())
            },
            onFailure = {
                if (runAttemptCount >= MAX_RETRY_ATTEMPTS) Result.failure() else Result.retry()
            },
        )
    }

    companion object {
        const val MAX_RETRY_ATTEMPTS = 5
        const val KEY_URI = "uri"
        const val KEY_ATTACHMENT_ID = "attachment_id"
        const val KEY_CONVERSATION_ID = "conversation_id"
        const val KEY_REMOTE_OBJECT_KEY = "remote_object_key"

        fun buildRequest(uri: Uri, attachmentId: String, conversationId: String): OneTimeWorkRequest {
            val data = Data.Builder()
                .putString(KEY_URI, uri.toString())
                .putString(KEY_ATTACHMENT_ID, attachmentId)
                .putString(KEY_CONVERSATION_ID, conversationId)
                .build()
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()
            return OneTimeWorkRequestBuilder<AttachmentUploadWorker>()
                .setInputData(data)
                .setConstraints(constraints)
                .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 15_000L, TimeUnit.MILLISECONDS)
                .build()
        }
    }
}
