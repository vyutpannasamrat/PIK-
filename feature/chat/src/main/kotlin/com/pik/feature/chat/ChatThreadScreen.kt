package com.pik.feature.chat

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikUiState
import com.pik.core.security.SensitiveClipboardHelper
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
    val context = LocalContext.current
    var themeMode by remember { mutableStateOf(ChatThemeMode.DARK_UNIVERSE) }
    var searchQuery by remember { mutableStateOf("") }
    var replyToId by remember { mutableStateOf<String?>(null) }
    var editingMessageId by remember { mutableStateOf<String?>(null) }
    var editingMessageText by remember { mutableStateOf("") }
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia(MediaAttachmentPolicy.MAX_IMAGES_PER_MESSAGE),
    ) { uris ->
        if (uris.isNotEmpty()) {
            uris.forEach { uri ->
                PersistableUriHelper.takePersistableReadPermission(context.contentResolver, uri)
            }
            viewModel.attachUris(conversationId, uris, context.contentResolver)
        }
    }

    if (editingMessageId != null) {
        AlertDialog(
            onDismissRequest = { editingMessageId = null },
            title = { Text("Edit Encrypted Message") },
            text = {
                OutlinedTextField(
                    value = editingMessageText,
                    onValueChange = { editingMessageText = it },
                    label = { Text("Updated message (re-encrypted on device)") },
                    modifier = Modifier.fillMaxWidth(),
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        editingMessageId?.let { id ->
                            viewModel.editMessage(conversationId, id, editingMessageText)
                        }
                        editingMessageId = null
                    },
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingMessageId = null }) { Text("Cancel") }
            },
        )
    }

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
                val allMessages = state.data.messages
                val messages = if (searchQuery.isBlank()) {
                    allMessages
                } else {
                    allMessages.filter { it.decryptedBody.contains(searchQuery, ignoreCase = true) }
                }
                val activeMembers = state.data.conversations.firstOrNull { it.id == conversationId }?.members ?: emptyList()

                state.data.statusMessage?.let { status ->
                    Text(status, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    label = { Text("Search decrypted messages (on-device)") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .semantics { contentDescription = "Search messages in thread" },
                )

                if (messages.isEmpty()) {
                    Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            if (searchQuery.isBlank()) {
                                "No messages in this conversation yet."
                            } else {
                                "No messages match \"$searchQuery\"."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        if (state.data.hasMoreMessages) {
                            item(key = "load_earlier") {
                                OutlinedButton(
                                    onClick = { viewModel.loadEarlierMessages(conversationId) },
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Text("Load earlier messages")
                                }
                            }
                        }
                        items(messages, key = { it.id }, contentType = { "chat_message" }) { msg ->
                            val selectedReaction = msg.reactions.values.firstOrNull()
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    msg.replyToMessageId?.let { rid ->
                                        Text("Replying to #$rid", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                    }
                                    Text(msg.decryptedBody, style = MaterialTheme.typography.bodyLarge)
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            if (msg.editedAt != null) "${msg.deliveryState.name} · edited" else msg.deliveryState.name,
                                            style = MaterialTheme.typography.labelSmall,
                                        )
                                        if (!msg.deletedForAll) {
                                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                                TextButton(onClick = { replyToId = msg.id }) { Text("Reply") }
                                                TextButton(
                                                    onClick = {
                                                        SensitiveClipboardHelper.copySensitive(
                                                            context = context,
                                                            label = "Pik Message",
                                                            secretText = msg.decryptedBody,
                                                        )
                                                    },
                                                ) { Text("Copy") }
                                                TextButton(
                                                    onClick = {
                                                        editingMessageId = msg.id
                                                        editingMessageText = msg.decryptedBody
                                                    },
                                                ) { Text("Edit") }
                                                OutlinedButton(
                                                    onClick = { viewModel.deleteMessage(msg.id) },
                                                    modifier = Modifier
                                                        .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                                                        .semantics { contentDescription = "Delete message" },
                                                ) {
                                                    Text("Delete")
                                                }
                                            }
                                        }
                                    }
                                    AnimatedVisibility(visible = selectedReaction != null, enter = fadeIn(), exit = fadeOut()) {
                                        Text("Reaction: ${selectedReaction?.name.orEmpty()}", style = MaterialTheme.typography.labelMedium)
                                    }
                                    if (!msg.deletedForAll) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            PrimaryReaction.entries.forEach { reaction ->
                                                val label = reaction.name.lowercase().replaceFirstChar { it.uppercase() }
                                                AssistChip(
                                                    onClick = { viewModel.reactToMessage(msg.id, reaction) },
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
                }

                state.data.pendingFailedSend?.let { failed ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                "Send failed: ${failed.errorMessage}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.error,
                                modifier = Modifier.weight(1f),
                            )
                            TextButton(onClick = { viewModel.retryFailedSend() }) { Text("Retry") }
                            TextButton(onClick = { viewModel.dismissFailedSend() }) { Text("Dismiss") }
                        }
                    }
                }
                if (state.data.attachments.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        state.data.attachments.forEach { item ->
                            val statusLabel = when (val st = item.status) {
                                ComposerAttachmentStatus.Selected -> "Selected"
                                ComposerAttachmentStatus.Validating -> "Stripping EXIF & encrypting..."
                                ComposerAttachmentStatus.Ready -> "Ready"
                                is ComposerAttachmentStatus.Uploading -> "Uploading encrypted..."
                                is ComposerAttachmentStatus.Uploaded -> "Encrypted & uploaded"
                                is ComposerAttachmentStatus.Failed -> "Failed: ${st.message}"
                                ComposerAttachmentStatus.Cancelled -> "Cancelled"
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(statusLabel, style = MaterialTheme.typography.labelSmall, modifier = Modifier.weight(1f))
                                if (item.status is ComposerAttachmentStatus.Failed) {
                                    TextButton(
                                        onClick = {
                                            viewModel.retryAttachment(conversationId, item.id, context.contentResolver)
                                        },
                                    ) { Text("Retry") }
                                }
                                TextButton(onClick = { viewModel.removeAttachment(item.id) }) { Text("Remove") }
                            }
                        }
                    }
                }
                replyToId?.let { rid ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text("Replying to #$rid", style = MaterialTheme.typography.labelMedium)
                        TextButton(onClick = { replyToId = null }) { Text("Cancel") }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    OutlinedButton(
                        onClick = {
                            photoPickerLauncher.launch(
                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly),
                            )
                        },
                        modifier = Modifier
                            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                            .semantics { contentDescription = "Attach encrypted photo" },
                    ) {
                        Text("+")
                    }
                    OutlinedTextField(
                        value = state.data.draftText,
                        onValueChange = { viewModel.updateDraft(conversationId, it) },
                        placeholder = { Text("Message (E2EE, Gboard compatible)") },
                        modifier = Modifier.weight(1f),
                        maxLines = 4,
                    )
                    Button(
                        enabled = state.data.draftText.isNotBlank() && state.data.canSendWithAttachments,
                        modifier = Modifier
                            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                            .semantics { contentDescription = "Send encrypted message" },
                        onClick = {
                            val textToSend = state.data.draftText.trim()
                            viewModel.sendMessage(
                                conversationId = conversationId,
                                members = activeMembers,
                                plaintextForLocalCipher = textToSend,
                                replyToMessageId = replyToId,
                            )
                            replyToId = null
                        },
                    ) {
                        Text("Send")
                    }
                }
            }
        }
    }
}
