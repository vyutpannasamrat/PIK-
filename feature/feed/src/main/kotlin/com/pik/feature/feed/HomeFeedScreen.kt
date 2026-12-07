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
    stories: List<String> = listOf("Your Story", "Bengaluru Trek", "Indie Music", "Design Circle"),
    posts: List<FeedPostUi> = listOf(
        FeedPostUi("p1", "Aarav · Friends", "Weekend coffee & book swap in Indiranagar — anyone joining?", "Because you follow Book Clubs"),
        FeedPostUi("p2", "Meera · Social Circle", "Holi colour walk photos from last spring!", "From your Communities"),
    ),
    modifier: Modifier = Modifier,
    viewModel: FeedViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var composerText by remember { mutableStateOf("") }
    var audience by remember { mutableStateOf(SocialAudience.PUBLIC) }

    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    PikStateContainer(state = uiState, onRetry = { viewModel.refresh() }, modifier = modifier) { data ->
        val storyLabels = if (data.stories.isNotEmpty()) data.stories.map { it.caption.ifBlank { it.mediaKey } } else stories

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Stories", style = MaterialTheme.typography.titleMedium)
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 8.dp),
                ) {
                    items(storyLabels) { label ->
                        AssistChip(onClick = {}, label = { Text(label) })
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
            } else {
                items(posts, key = { it.id }) { post ->
                    PikSurfaceCard {
                        Text(post.authorName, style = MaterialTheme.typography.titleSmall)
                        Text(post.body, style = MaterialTheme.typography.bodyMedium)
                        Text(post.whyThis, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}
