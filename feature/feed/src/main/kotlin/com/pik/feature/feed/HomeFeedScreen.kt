package com.pik.feature.feed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField
import com.pik.domain.chat.PrimaryReaction
import com.pik.domain.social.SocialAudience

data class FeedPostUi(
    val id: String,
    val authorName: String,
    val body: String,
    val whyThis: String,
)

@Composable
fun HomeFeedScreen(
    stories: List<String> = emptyList(),
    posts: List<FeedPostUi> = emptyList(),
    modifier: Modifier = Modifier,
    viewModel: FeedViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var composerText by remember { mutableStateOf("") }
    var audience by remember { mutableStateOf(SocialAudience.PUBLIC) }
    var selectedStory by remember { mutableStateOf<String?>(null) }
    var editingPostId by remember { mutableStateOf<String?>(null) }
    var editingPostBody by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    if (editingPostId != null) {
        AlertDialog(
            onDismissRequest = { editingPostId = null },
            title = { Text("Edit Post") },
            text = {
                PikTextField(
                    value = editingPostBody,
                    onValueChange = { editingPostBody = it },
                    label = "Updated text",
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        editingPostId?.let { id -> viewModel.editPost(id, editingPostBody) }
                        editingPostId = null
                    },
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingPostId = null }) { Text("Cancel") }
            },
        )
    }

    selectedStory?.let { story ->
        AlertDialog(
            onDismissRequest = { selectedStory = null },
            title = { Text("Story Preview") },
            text = { Text(story) },
            confirmButton = {
                TextButton(onClick = { selectedStory = null }) { Text("Close") }
            },
        )
    }

    PikStateContainer(state = uiState, onRetry = { viewModel.refresh() }, modifier = modifier) { data ->
        val storyLabels = if (data.stories.isNotEmpty()) data.stories.map { it.caption.ifBlank { it.mediaKey } } else stories

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text("Stories", style = MaterialTheme.typography.titleMedium)
                    FilterChip(
                        selected = data.showingSavedOnly,
                        onClick = { viewModel.toggleSavedFilter() },
                        label = { Text(if (data.showingSavedOnly) "Saved Posts" else "All Posts") },
                    )
                }
                data.statusMessage?.let { status ->
                    Text(status, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
                if (storyLabels.isEmpty()) {
                    Text(
                        "No active stories yet. Share a 24-hour story from the + tab.",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(vertical = 8.dp),
                    )
                } else {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 8.dp),
                    ) {
                        items(storyLabels) { label ->
                            AssistChip(onClick = { selectedStory = label }, label = { Text(label) })
                        }
                    }
                }
            }

            item {
                PikSurfaceCard {
                    Text("Share with your Social Circle", style = MaterialTheme.typography.titleSmall)
                    PikTextField(
                        value = composerText,
                        onValueChange = { composerText = it },
                        label = "What's happening?",
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SocialAudience.entries.forEach { aud ->
                            FilterChip(
                                selected = audience == aud,
                                onClick = { audience = aud },
                                label = { Text(aud.name) },
                            )
                        }
                    }
                    PikPrimaryButton(
                        text = "Post",
                        onClick = {
                            viewModel.createPost(composerText, audience)
                            composerText = ""
                        },
                        modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                    )
                }
            }

            if (data.posts.isNotEmpty()) {
                items(data.posts, key = { it.id }, contentType = { "feed_post" }) { post ->
                    var commentInput by remember(post.id) { mutableStateOf("") }
                    PikSurfaceCard {
                        Text("${post.authorId} · ${post.audience.name}", style = MaterialTheme.typography.titleSmall)
                        Text(post.body, style = MaterialTheme.typography.bodyMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            PrimaryReaction.entries.forEach { reaction ->
                                TextButton(onClick = { viewModel.react(post.id, reaction) }) {
                                    Text(reaction.name)
                                }
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            TextButton(onClick = { viewModel.savePost(post.id) }) {
                                Text(if (post.id in data.savedPostIds) "Saved" else "Save")
                            }
                            TextButton(
                                onClick = {
                                    editingPostId = post.id
                                    editingPostBody = post.body
                                },
                            ) { Text("Edit") }
                            TextButton(onClick = { viewModel.deletePost(post.id) }) { Text("Delete") }
                        }
                        post.comments.forEach { c ->
                            Text("${c.authorId}: ${c.body}", style = MaterialTheme.typography.bodySmall)
                        }
                        Row {
                            PikTextField(
                                value = commentInput,
                                onValueChange = { commentInput = it },
                                label = "Reply",
                                modifier = Modifier.weight(1f),
                            )
                            TextButton(
                                onClick = {
                                    viewModel.addComment(post.id, commentInput)
                                    commentInput = ""
                                },
                            ) { Text("Send") }
                        }
                    }
                }
            } else if (posts.isNotEmpty()) {
                items(posts, key = { it.id }) { post ->
                    PikSurfaceCard {
                        Text(post.authorName, style = MaterialTheme.typography.titleSmall)
                        Text(post.body, style = MaterialTheme.typography.bodyMedium)
                        Text(post.whyThis, style = MaterialTheme.typography.labelSmall)
                    }
                }
            } else {
                item {
                    PikSurfaceCard {
                        Text("No posts yet", style = MaterialTheme.typography.titleSmall)
                        Text(
                            "Share an update above or switch modes to see posts from your circle.",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
        }
    }
}
