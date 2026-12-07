package com.pik.feature.stories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikStateContainer

@Composable
fun StoriesScreen(
    viewModel: StoriesViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var caption by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadStories()
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("24-Hour Stories", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = caption,
            onValueChange = { caption = it },
            label = { Text("Share a 24-hour moment") },
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            enabled = caption.isNotBlank(),
            onClick = {
                viewModel.postStory(caption)
                caption = ""
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Publish Story")
        }

        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.loadStories() },
        ) { data ->
            data.statusMessage?.let { msg ->
                Text(msg, style = MaterialTheme.typography.labelMedium)
            }
            if (data.stories.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No active stories right now.", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(data.stories, key = { it.id }) { story ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("Story by ${story.authorId}", style = MaterialTheme.typography.titleMedium)
                                Text(story.caption, style = MaterialTheme.typography.bodyMedium)
                                Text("Expires at ${story.expiresAtMs}", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
