package com.pik.feature.chat

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikUiState
import com.pik.domain.chat.ChatThemeMode
import com.pik.domain.chat.PrimaryReaction

@Composable
fun ChatThreadScreen(
    conversationId: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    viewModel: ChatViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var themeMode by remember { mutableStateOf(ChatThemeMode.DARK_UNIVERSE) }
    var draftText by remember { mutableStateOf("") }
    var localReactions by remember { mutableStateOf<Map<String, PrimaryReaction>>(emptyMap()) }

    LaunchedEffect(conversationId) {
        viewModel.loadMessages(conversationId)
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                if (onBack != null) {
                    OutlinedButton(onClick = onBack) { Text("Back") }
                }
                Text("Pik Chat · E2EE", style = MaterialTheme.typography.titleLarge)
            }
            FilterChip(
                selected = themeMode == ChatThemeMode.DARK_UNIVERSE,
                onClick = {
                    themeMode = if (themeMode == ChatThemeMode.DARK_UNIVERSE) ChatThemeMode.CLEAN_LIGHT else ChatThemeMode.DARK_UNIVERSE
                },
                label = { Text(themeMode.name.replace('_', ' ')) },
                modifier = Modifier
                    .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                    .semantics { contentDescription = "Toggle chat theme" },
            )
        }

        when (val state = uiState) {
            is PikUiState.Loading -> {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is PikUiState.Error -> {
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = { viewModel.loadMessages(conversationId) }) {
                        Text("Retry")
                    }
                }
            }
            is PikUiState.Empty -> {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("No messages in this conversation yet.", style = MaterialTheme.typography.bodyMedium)
                }
            }
            is PikUiState.Offline -> {
                Column(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Offline. Connect to load and send messages.")
                    Button(onClick = { viewModel.loadMessages(conversationId) }) {
                        Text("Retry")
                    }
                }
            }
            is PikUiState.Disabled -> {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text("This conversation is disabled or blocked.")
                }
            }
            is PikUiState.Success -> {
                val messages = state.data.messages
                val activeMembers = state.data.conversations.firstOrNull { it.id == conversationId }?.members ?: emptyList()

                if (messages.isEmpty()) {
                    Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text("No messages in this conversation yet.", style = MaterialTheme.typography.bodyMedium)
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(messages, key = { it.id }, contentType = { "chat_message" }) { msg ->
                            val selectedReaction = localReactions[msg.id] ?: msg.reactions.values.firstOrNull()
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(msg.decryptedBody, style = MaterialTheme.typography.bodyLarge)
                                    Text(msg.deliveryState.name, style = MaterialTheme.typography.labelSmall)
                                    AnimatedVisibility(visible = selectedReaction != null, enter = fadeIn(), exit = fadeOut()) {
                                        Text("Reaction: ${selectedReaction?.name.orEmpty()}", style = MaterialTheme.typography.labelMedium)
                                    }
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                        PrimaryReaction.entries.forEach { reaction ->
                                            val label = reaction.name.lowercase().replaceFirstChar { it.uppercase() }
                                            AssistChip(
                                                onClick = { localReactions = localReactions + (msg.id to reaction) },
                                                label = { Text(label) },
                                                modifier = Modifier
                                                    .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                                                    .semantics { contentDescription = "React $label" },
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = draftText,
                        onValueChange = { draftText = it },
                        placeholder = { Text("Message (E2EE, Gboard compatible)") },
                        modifier = Modifier.weight(1f),
                        maxLines = 4,
                    )
                    Button(
                        enabled = draftText.isNotBlank(),
                        modifier = Modifier
                            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                            .semantics { contentDescription = "Send encrypted message" },
                        onClick = {
                            viewModel.sendMessage(conversationId, activeMembers, draftText.trim())
                            draftText = ""
                        },
                    ) {
                        Text("Send")
                    }
                }
            }
        }
    }
}
