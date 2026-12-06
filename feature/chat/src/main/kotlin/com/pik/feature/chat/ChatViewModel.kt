package com.pik.feature.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pik.core.designsystem.PikUiState
import com.pik.domain.chat.ChatConversation
import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatRepository
import com.pik.domain.chat.MessageDeliveryState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Base64
import java.util.UUID
import javax.inject.Inject

data class ChatUiData(
    val conversations: List<ChatConversation> = emptyList(),
    val messages: List<ChatMessage> = emptyList(),
    val statusMessage: String? = null,
)

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val chatRepository: ChatRepository,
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
            chatRepository.getMessages(conversationId)
                .onSuccess { msgs ->
                    _uiState.value = PikUiState.Success(prev.copy(messages = msgs))
                }
                .onFailure { err ->
                    _uiState.value = PikUiState.Error(
                        err.message ?: "Conversation unavailable (unauthorized, deleted, or blocked).",
                    )
                }
        }
    }

    fun sendMessage(conversationId: String, members: List<String>, plaintextForLocalCipher: String) {
        if (plaintextForLocalCipher.isBlank()) return
        val ciphertextB64 = Base64.getEncoder().encodeToString(plaintextForLocalCipher.toByteArray())
        val prev = current()
        viewModelScope.launch {
            chatRepository.sendEncryptedMessage(
                conversationId = conversationId,
                members = members,
                clientIdempotencyKey = UUID.randomUUID().toString(),
                ciphertextB64 = ciphertextB64,
            ).onSuccess { saved ->
                _uiState.value = PikUiState.Success(
                    prev.copy(messages = prev.messages + saved, statusMessage = "Sent"),
                )
            }.onFailure {
                _uiState.value = PikUiState.Error("Message blocked or failed to send.")
            }
        }
    }

    fun markRead(messageId: String) {
        val prev = current()
        viewModelScope.launch {
            chatRepository.markDeliveryState(messageId, MessageDeliveryState.READ).onSuccess { updated ->
                _uiState.value = PikUiState.Success(
                    prev.copy(messages = prev.messages.map { if (it.id == messageId) updated else it }),
                )
            }
        }
    }

    fun deleteMessage(messageId: String) {
        val prev = current()
        viewModelScope.launch {
            chatRepository.deleteMessage(messageId).onSuccess { deleted ->
                _uiState.value = PikUiState.Success(
                    prev.copy(messages = prev.messages.map { if (it.id == messageId) deleted else it }),
                )
            }
        }
    }
}
