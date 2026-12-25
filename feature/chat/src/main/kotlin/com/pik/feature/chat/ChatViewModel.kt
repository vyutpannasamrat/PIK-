package com.pik.feature.chat

import android.content.ContentResolver
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.database.AttachmentRecordDao
import com.pik.core.database.AttachmentRecordEntity
import com.pik.core.database.LocalDraftDao
import com.pik.core.database.LocalDraftEntity
import com.pik.core.designsystem.PikUiState
import com.pik.core.security.AttachmentAesGcmCipher
import com.pik.core.security.KeystoreCryptoManager
import com.pik.domain.chat.ChatConversation
import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatRepository
import com.pik.domain.chat.MediaUploadRepository
import com.pik.domain.chat.MessageDeliveryState
import com.pik.domain.chat.PrimaryReaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject

data class PendingFailedSend(
    val conversationId: String,
    val members: List<String>,
    val clientIdempotencyKey: String,
    val plaintext: String,
    val replyToMessageId: String? = null,
    val errorMessage: String,
)

data class ChatUiData(
    val conversations: List<ChatConversation> = emptyList(),
    val messages: List<ChatMessage> = emptyList(),
    val hasMoreMessages: Boolean = false,
    val draftText: String = "",
    val attachments: List<ComposerAttachmentItem> = emptyList(),
    val pendingFailedSend: PendingFailedSend? = null,
    val statusMessage: String? = null,
) {
    val canSendWithAttachments: Boolean
        get() = attachments.isEmpty() || attachments.all { it.status is ComposerAttachmentStatus.Uploaded }
}

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
    private val localDraftDao: LocalDraftDao,
    private val mediaUploadRepository: MediaUploadRepository,
    private val keystoreCryptoManager: KeystoreCryptoManager,
    private val attachmentRecordDao: AttachmentRecordDao,
) : ViewModel() {

    private val _uiState = MutableStateFlow<PikUiState<ChatUiData>>(PikUiState.Success(ChatUiData()))
    val uiState: StateFlow<PikUiState<ChatUiData>> = _uiState.asStateFlow()

    private fun current(): ChatUiData =
        (_uiState.value as? PikUiState.Success)?.data ?: ChatUiData()

    fun loadConversations() {
        val prev = current()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            chatRepository.listConversations()
                .onSuccess { convs ->
                    _uiState.value = PikUiState.Success(prev.copy(conversations = convs))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(
                        err.message ?: "Unable to load conversations. Please sign in or retry.",
                    )
                }
        }
    }

    fun loadMessages(conversationId: String) {
        if (conversationId.isBlank()) {
            _uiState.value = PikUiState.Error("Invalid conversation ID.")
            return
        }
        val prev = current()
        _uiState.value = PikUiState.Loading
        viewModelScope.launch {
            val convs = if (prev.conversations.any { it.id == conversationId }) {
                prev.conversations
            } else {
                chatRepository.listConversations().getOrDefault(prev.conversations)
            }
            val savedDraft = runCatching {
                localDraftDao.getByConversation(conversationId)?.draftText
            }.getOrNull().orEmpty()
            chatRepository.getMessagesPage(conversationId, beforeSeq = null, limit = 50)
                .onSuccess { page ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            conversations = convs,
                            messages = page.messages,
                            hasMoreMessages = page.hasMore,
                            draftText = if (prev.draftText.isNotBlank()) prev.draftText else savedDraft,
                            statusMessage = null,
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(
                        err.message ?: "Conversation unavailable (unauthorized, deleted, or blocked).",
                    )
                }
        }
    }

    fun updateDraft(conversationId: String, text: String) {
        val prev = current()
        _uiState.value = PikUiState.Success(prev.copy(draftText = text))
        viewModelScope.launch(Dispatchers.IO) {
            runCatching {
                if (text.isBlank()) {
                    localDraftDao.deleteByConversation(conversationId)
                } else {
                    localDraftDao.upsert(
                        LocalDraftEntity(
                            conversationId = conversationId,
                            draftText = text,
                            updatedAtEpochMs = System.currentTimeMillis(),
                        ),
                    )
                }
            }
        }
    }

    fun loadEarlierMessages(conversationId: String) {
        val prev = current()
        val oldestSeq = prev.messages.minOfOrNull { it.sequenceNumber } ?: return
        viewModelScope.launch {
            chatRepository.getMessagesPage(conversationId, beforeSeq = oldestSeq, limit = 50)
                .onSuccess { page ->
                    val existingIds = prev.messages.mapTo(HashSet()) { it.id }
                    val merged = page.messages.filterNot { it.id in existingIds } + prev.messages
                    _uiState.value = PikUiState.Success(
                        prev.copy(messages = merged, hasMoreMessages = page.hasMore),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to load earlier messages."),
                    )
                }
        }
    }

    fun sendMessage(
        conversationId: String,
        members: List<String>,
        plaintextForLocalCipher: String,
        replyToMessageId: String? = null,
        existingIdempotencyKey: String? = null,
    ) {
        if (plaintextForLocalCipher.isBlank()) return
        val prev = current()
        if (!prev.canSendWithAttachments) {
            _uiState.value = PikUiState.Success(
                prev.copy(statusMessage = "Wait for attachments to upload or remove failed items first."),
            )
            return
        }
        val idemKey = existingIdempotencyKey ?: UUID.randomUUID().toString()
        val resolvedMembers = members.ifEmpty {
            prev.conversations.firstOrNull { it.id == conversationId }?.members.orEmpty()
        }
        viewModelScope.launch {
            chatRepository.sendMessage(
                conversationId = conversationId,
                members = resolvedMembers,
                clientIdempotencyKey = idemKey,
                plaintext = plaintextForLocalCipher,
                replyToMessageId = replyToMessageId,
            ).onSuccess { saved ->
                viewModelScope.launch(Dispatchers.IO) {
                    runCatching { localDraftDao.deleteByConversation(conversationId) }
                }
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        messages = prev.messages + saved,
                        draftText = "",
                        attachments = emptyList(),
                        pendingFailedSend = null,
                        statusMessage = "Sent",
                    ),
                )
            }.onFailure { err ->
                val message = err.message ?: "Message blocked or failed to send. Tap Retry."
                _uiState.value = PikUiState.Success(
                    prev.copy(
                        pendingFailedSend = PendingFailedSend(
                            conversationId = conversationId,
                            members = resolvedMembers,
                            clientIdempotencyKey = idemKey,
                            plaintext = plaintextForLocalCipher,
                            replyToMessageId = replyToMessageId,
                            errorMessage = message,
                        ),
                        statusMessage = message,
                    ),
                )
            }
        }
    }

    fun retryFailedSend() {
        val failed = current().pendingFailedSend ?: return
        sendMessage(
            conversationId = failed.conversationId,
            members = failed.members,
            plaintextForLocalCipher = failed.plaintext,
            replyToMessageId = failed.replyToMessageId,
            existingIdempotencyKey = failed.clientIdempotencyKey,
        )
    }

    fun dismissFailedSend() {
        val prev = current()
        _uiState.value = PikUiState.Success(prev.copy(pendingFailedSend = null, statusMessage = null))
    }

    fun attachUris(conversationId: String, uris: List<Uri>, contentResolver: ContentResolver) {
        val prev = current()
        val remaining = (MediaAttachmentPolicy.MAX_IMAGES_PER_MESSAGE - prev.attachments.size).coerceAtLeast(0)
        if (remaining == 0 || uris.isEmpty()) return

        val added = uris.take(remaining).map { uri ->
            ComposerAttachmentItem(
                id = UUID.randomUUID().toString(),
                uriString = uri.toString(),
                status = ComposerAttachmentStatus.Validating,
            )
        }
        _uiState.value = PikUiState.Success(prev.copy(attachments = prev.attachments + added))
        added.forEach { item ->
            uploadEncryptedAttachment(conversationId, item, contentResolver)
        }
    }

    fun retryAttachment(conversationId: String, attachmentId: String, contentResolver: ContentResolver) {
        val item = current().attachments.firstOrNull { it.id == attachmentId } ?: return
        uploadEncryptedAttachment(conversationId, item, contentResolver)
    }

    fun removeAttachment(attachmentId: String) {
        val prev = current()
        val removed = prev.attachments.firstOrNull { it.id == attachmentId }
        _uiState.value = PikUiState.Success(
            prev.copy(attachments = prev.attachments.filterNot { it.id == attachmentId }),
        )
        viewModelScope.launch(Dispatchers.IO) {
            runCatching { attachmentRecordDao.deleteById(attachmentId) }
            val remoteId = (removed?.status as? ComposerAttachmentStatus.Uploaded)?.remoteMediaId
            if (remoteId != null) {
                mediaUploadRepository.deleteMedia(remoteId)
            }
        }
    }

    private fun uploadEncryptedAttachment(
        conversationId: String,
        item: ComposerAttachmentItem,
        contentResolver: ContentResolver,
    ) {
        viewModelScope.launch {
            updateAttachmentStatus(item.id, ComposerAttachmentStatus.Validating)
            val result = withContext(Dispatchers.IO) {
                runCatching {
                    val uri = Uri.parse(item.uriString)
                    val sanitizedBytes = ExifMetadataStripper.decodeAndStripMetadata(contentResolver, uri)
                    val key = AttachmentAesGcmCipher.generateAttachmentKey()
                    val ciphertext = AttachmentAesGcmCipher.encrypt(
                        plaintext = sanitizedBytes,
                        key = key,
                        attachmentId = item.id,
                        conversationId = conversationId,
                    )
                    // Wrap attachment key with Android Keystore before any persistence (REM-018)
                    AttachmentAesGcmCipher.wrapAttachmentKey(key, keystoreCryptoManager)
                    attachmentRecordDao.upsert(
                        AttachmentRecordEntity(
                            id = item.id,
                            conversationId = conversationId,
                            uriString = item.uriString,
                            mimeType = "application/octet-stream",
                            sizeBytes = ciphertext.size.toLong(),
                            status = "UPLOADING",
                            updatedAtEpochMs = System.currentTimeMillis(),
                        ),
                    )
                    updateAttachmentStatus(item.id, ComposerAttachmentStatus.Uploading(0L, ciphertext.size.toLong()))
                    val remoteId = mediaUploadRepository.authorizeAndUploadEncrypted(
                        purpose = "CHAT_ATTACHMENT",
                        mimeType = "application/octet-stream",
                        ciphertext = ciphertext,
                        idempotencyKey = item.id,
                    ).getOrThrow()
                    attachmentRecordDao.upsert(
                        AttachmentRecordEntity(
                            id = item.id,
                            conversationId = conversationId,
                            uriString = item.uriString,
                            mimeType = "application/octet-stream",
                            sizeBytes = ciphertext.size.toLong(),
                            status = "UPLOADED",
                            encryptedObjectId = remoteId,
                            updatedAtEpochMs = System.currentTimeMillis(),
                        ),
                    )
                    remoteId
                }
            }
            result
                .onSuccess { remoteId ->
                    updateAttachmentStatus(item.id, ComposerAttachmentStatus.Uploaded(remoteId))
                }
                .onFailure { err ->
                    val reason = err.message ?: "Upload failed (storage unavailable)."
                    viewModelScope.launch(Dispatchers.IO) {
                        runCatching {
                            attachmentRecordDao.upsert(
                                AttachmentRecordEntity(
                                    id = item.id,
                                    conversationId = conversationId,
                                    uriString = item.uriString,
                                    mimeType = "application/octet-stream",
                                    sizeBytes = null,
                                    status = "FAILED",
                                    errorCode = reason.take(64),
                                    updatedAtEpochMs = System.currentTimeMillis(),
                                ),
                            )
                        }
                    }
                    updateAttachmentStatus(
                        item.id,
                        ComposerAttachmentStatus.Failed(message = reason, retryable = true),
                    )
                }
        }
    }

    private fun updateAttachmentStatus(id: String, status: ComposerAttachmentStatus) {
        val prev = current()
        _uiState.value = PikUiState.Success(
            prev.copy(attachments = prev.attachments.map { if (it.id == id) it.copy(status = status) else it }),
        )
    }

    fun editMessage(conversationId: String, messageId: String, plaintext: String) {
        if (plaintext.isBlank()) return
        val prev = current()
        viewModelScope.launch {
            chatRepository.editMessage(conversationId, messageId, plaintext.trim())
                .onSuccess { edited ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            messages = prev.messages.map { if (it.id == messageId) edited else it },
                            statusMessage = "Message edited (E2EE)",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Only the sender can edit this message."),
                    )
                }
        }
    }

    fun markRead(messageId: String) {
        val prev = current()
        viewModelScope.launch {
            chatRepository.markDeliveryState(messageId, MessageDeliveryState.READ)
                .onSuccess { updated ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            messages = prev.messages.map {
                                if (it.id == messageId) updated.copy(decryptedBody = it.decryptedBody) else it
                            },
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to update read status."),
                    )
                }
        }
    }

    fun reactToMessage(messageId: String, reaction: PrimaryReaction) {
        val prev = current()
        viewModelScope.launch {
            chatRepository.reactToMessage(messageId, reaction)
                .onSuccess { updated ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            messages = prev.messages.map {
                                if (it.id == messageId) {
                                    updated.copy(decryptedBody = it.decryptedBody)
                                } else {
                                    it
                                }
                            },
                            statusMessage = "Reaction updated",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to save reaction."),
                    )
                }
        }
    }

    fun deleteMessage(messageId: String) {
        val prev = current()
        viewModelScope.launch {
            chatRepository.deleteMessage(messageId)
                .onSuccess { deleted ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(
                            messages = prev.messages.map { if (it.id == messageId) deleted else it },
                            statusMessage = "Message deleted",
                        ),
                    )
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Success(
                        prev.copy(statusMessage = err.message ?: "Failed to delete message."),
                    )
                }
        }
    }
}
