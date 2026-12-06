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
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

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
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text("Stories", style = MaterialTheme.typography.titleMedium)
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 8.dp),
            ) {
                items(stories) { label ->
                    AssistChip(onClick = {}, label = { Text(label) })
                }
            }
        }
        items(posts, key = { it.id }) { post ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(post.authorName, style = MaterialTheme.typography.titleSmall)
                    Text(post.body, style = MaterialTheme.typography.bodyMedium)
                    Row {
                        AssistChip(onClick = {}, label = { Text("Why this: ${post.whyThis}") })
                    }
                }
            }
        }
    }
}
