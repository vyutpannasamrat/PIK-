package com.pik.feature.chat

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.pik.domain.chat.ChatMessage
import com.pik.domain.chat.ChatThemeMode
import com.pik.domain.chat.MessageDeliveryState
import com.pik.domain.chat.PrimaryReaction
import java.util.UUID

@Composable
fun ChatThreadScreen(
    conversationId: String = "demo-thread",
    modifier: Modifier = Modifier,
) {
    var thread by remember {
        mutableStateOf(
            ChatThreadUiModel(
                conversationId = conversationId,
                messages = listOf(
                    ChatMessage("m1", conversationId, "friend", "k1", 1L, "Hey! Ready for the indie film night?", MessageDeliveryState.READ, emptyMap(), 100L),
                ),
            ),
        )
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("Pik Chat · E2EE", style = MaterialTheme.typography.titleLarge)
            FilterChip(
                selected = thread.themeMode == ChatThemeMode.DARK_UNIVERSE,
                onClick = {
                    val next = if (thread.themeMode == ChatThemeMode.DARK_UNIVERSE) ChatThemeMode.CLEAN_LIGHT else ChatThemeMode.DARK_UNIVERSE
                    thread = thread.copy(themeMode = next)
                },
                label = { Text(thread.themeMode.name.replace('_', ' ')) },
                modifier = Modifier
                    .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                    .semantics { contentDescription = "Toggle chat theme" },
            )
        }

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            items(thread.messages, key = { it.id }) { msg ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(msg.decryptedBody, style = MaterialTheme.typography.bodyLarge)
                        Text(msg.deliveryState.name, style = MaterialTheme.typography.labelSmall)
                        AnimatedVisibility(visible = msg.reactions.isNotEmpty(), enter = fadeIn(), exit = fadeOut()) {
                            Text("Reactions: ${msg.reactions.values.joinToString()}", style = MaterialTheme.typography.labelMedium)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            PrimaryReaction.entries.forEach { reaction ->
                                val label = reaction.name.lowercase().replaceFirstChar { it.uppercase() }
                                AssistChip(
                                    onClick = { thread = thread.withReaction(msg.id, "me", reaction) },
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

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = thread.draftText,
                onValueChange = { thread = thread.copy(draftText = it) },
                placeholder = { Text("Message (E2EE, Gboard compatible)") },
                modifier = Modifier.weight(1f),
                maxLines = 4,
            )
            Button(
                enabled = thread.draftText.isNotBlank(),
                modifier = Modifier
                    .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                    .semantics { contentDescription = "Send encrypted message" },
                onClick = {
                    val newMsg = ChatMessage(
                        id = UUID.randomUUID().toString(),
                        conversationId = conversationId,
                        senderId = "me",
                        clientIdempotencyKey = UUID.randomUUID().toString(),
                        sequenceNumber = (thread.messages.maxOfOrNull { it.sequenceNumber } ?: 0L) + 1L,
                        decryptedBody = thread.draftText.trim(),
                        deliveryState = MessageDeliveryState.PENDING,
                        createdAtEpochMs = System.currentTimeMillis(),
                    )
                    thread = thread.copy(
                        messages = ChatMessageStateMachine.upsertMessage(thread.messages, newMsg),
                        draftText = "",
                    )
                },
            ) {
                Text("Send")
            }
        }
    }
}
