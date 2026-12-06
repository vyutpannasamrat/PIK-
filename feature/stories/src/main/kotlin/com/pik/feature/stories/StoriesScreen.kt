package com.pik.feature.stories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StoriesScreen(
    stories: List<StoryItem> = emptyList(),
    nowEpochMs: Long = System.currentTimeMillis(),
    modifier: Modifier = Modifier,
) {
    val activeStories = StoryExpirationEvaluator.filterActive(stories, nowEpochMs)

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("24-Hour Stories", style = MaterialTheme.typography.headlineSmall)
        if (activeStories.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No active stories right now.", style = MaterialTheme.typography.bodyMedium)
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(activeStories, key = { it.id }) { story ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Story by ${story.authorId}", style = MaterialTheme.typography.titleMedium)
                            Text("Expires at ${story.expiresAtEpochMs}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
