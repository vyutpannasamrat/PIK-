package com.pik.data.chat

import com.pik.core.network.BlockUserRequestDto
import com.pik.core.network.ChatMessageDto
import com.pik.core.network.DeleteMessageRequestDto
import com.pik.core.network.PikApiService
import com.pik.core.network.SafetyReportRequestDto
import com.pik.core.network.ModerationAppealRequestDto
import com.pik.core.network.SendChatMessageRequestDto
import com.pik.core.network.UpdateMessageStateRequestDto
import com.pik.domain.chat.ChatConversation
import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatRepository
import com.pik.domain.chat.E2eeCipher
import com.pik.domain.chat.MessageDeliveryState
import com.pik.domain.safety.ModerationCase
import com.pik.domain.safety.SafetyReportRequest
import com.pik.domain.safety.SafetyRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultChatRepository @Inject constructor(
    private val apiService: PikApiService,
    private val e2eeCipher: E2eeCipher,
) : ChatRepository {

    override suspend fun listConversations(): Result<List<ChatConversation>> = runCatching {
        apiService.listConversations().data.conversations.map {
            ChatConversation(id = it.id, members = it.members, updatedAt = it.updatedAt)
        }
    }

    override suspend fun getMessages(conversationId: String): Result<List<ChatMessage>> = runCatching {
        apiService.getChatMessages(conversationId).data.messages.map { dto ->
            val decrypted = if (dto.deletedForAll) {
                "[Message deleted]"
            } else if (dto.ciphertextB64.isNotBlank()) {
                e2eeCipher.decryptForConversation(conversationId, dto.ciphertextB64).getOrDefault("")
            } else {
                ""
            }
            dto.toDomain(decryptedBody = decrypted)
        }
    }

    override suspend fun sendMessage(
        conversationId: String,
        members: List<String>,
        clientIdempotencyKey: String,
        plaintext: String,
    ): Result<ChatMessage> = runCatching {
        e2eeCipher.ensureDevicePreKeysPublished()
        members.firstOrNull()?.let { peerId ->
            e2eeCipher.establishSessionWithPeer(conversationId, peerId)
        }
        val ciphertextB64 = e2eeCipher.encryptForConversation(conversationId, plaintext).getOrThrow()
        apiService.sendChatMessage(
            SendChatMessageRequestDto(
                conversationId = conversationId,
                conversationMembers = members,
                clientIdempotencyKey = clientIdempotencyKey,
                ciphertextB64 = ciphertextB64,
            ),
        ).data.toDomain(decryptedBody = plaintext)
    }

    override suspend fun sendEncryptedMessage(
        conversationId: String,
        members: List<String>,
        clientIdempotencyKey: String,
        ciphertextB64: String,
    ): Result<ChatMessage> = runCatching {
        apiService.sendChatMessage(
            SendChatMessageRequestDto(
                conversationId = conversationId,
                conversationMembers = members,
                clientIdempotencyKey = clientIdempotencyKey,
                ciphertextB64 = ciphertextB64,
            ),
        ).data.toDomain()
    }

    override suspend fun markDeliveryState(messageId: String, state: MessageDeliveryState): Result<ChatMessage> =
        runCatching {
            apiService.updateMessageState(UpdateMessageStateRequestDto(messageId, state.name)).data.toDomain()
        }

    override suspend fun deleteMessage(messageId: String): Result<ChatMessage> = runCatching {
        apiService.deleteChatMessage(DeleteMessageRequestDto(messageId)).data.toDomain()
    }

    private fun ChatMessageDto.toDomain(decryptedBody: String? = null): ChatMessage = ChatMessage(
        id = id,
        conversationId = conversationId,
        senderId = senderId,
        clientIdempotencyKey = clientIdempotencyKey,
        sequenceNumber = sequenceNumber,
        decryptedBody = when {
            deletedForAll -> "[Message deleted]"
            decryptedBody != null -> decryptedBody
            else -> ""
        },
        deliveryState = MessageDeliveryState.entries.firstOrNull { it.name == deliveryState }
            ?: MessageDeliveryState.SENT,
        createdAtEpochMs = System.currentTimeMillis(),
        deletedForAll = deletedForAll,
    )
}

@Singleton
class DefaultSafetyRepository @Inject constructor(
    private val apiService: PikApiService,
) : SafetyRepository {

    override suspend fun blockUser(targetUserId: String): Result<List<String>> = runCatching {
        apiService.safetyBlockUser(BlockUserRequestDto(targetUserId)).data.blockedUserIds
    }

    override suspend fun unblockUser(targetUserId: String): Result<List<String>> = runCatching {
        apiService.safetyUnblockUser(BlockUserRequestDto(targetUserId)).data.blockedUserIds
    }

    override suspend fun listBlockedUsers(): Result<List<String>> = runCatching {
        apiService.safetyListBlocks().data.blockedUserIds
    }

    override suspend fun submitReport(request: SafetyReportRequest): Result<ModerationCase> = runCatching {
        val dto = apiService.safetyCreateReport(
            SafetyReportRequestDto(
                targetUserId = request.targetUserId ?: "",
                targetContentId = request.targetMessageId,
                category = request.category.name,
                description = request.notes,
            ),
        ).data
        ModerationCase(
            id = dto.id,
            targetUserId = dto.targetUserId,
            category = dto.category,
            status = dto.status,
            decision = dto.decision,
            createdAt = dto.createdAt,
        )
    }

    override suspend fun submitAppeal(caseId: String, reason: String): Result<Unit> = runCatching {
        apiService.safetySubmitAppeal(ModerationAppealRequestDto(caseId, reason))
    }
}
