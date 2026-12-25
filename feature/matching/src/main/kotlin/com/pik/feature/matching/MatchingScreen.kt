package com.pik.feature.matching

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikSecondaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard

@Composable
fun MatchingScreen(
    modifier: Modifier = Modifier,
    viewModel: MatchingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.refresh()
    }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.refresh() },
        modifier = modifier,
    ) { data ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Connections & Requests", style = MaterialTheme.typography.headlineSmall)
                data.statusMessage?.let { msg ->
                    Text(msg, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }

            if (data.incoming.isEmpty() && data.outgoing.isEmpty() && data.matches.isEmpty()) {
                item {
                    PikSurfaceCard {
                        Text("No pending requests or matches yet.", style = MaterialTheme.typography.titleSmall)
                        Text("Explore Discover to send your first connection request.")
                    }
                }
            }

            if (data.incoming.isNotEmpty()) {
                item { Text("Incoming Requests", style = MaterialTheme.typography.titleMedium) }
                items(data.incoming, key = { it.id }) { req ->
                    PikSurfaceCard {
                        Text("From: ${req.senderUserId} · ${req.mode.name}")
                        if (req.note.isNotBlank()) Text(req.note, style = MaterialTheme.typography.bodySmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            PikPrimaryButton(text = "Accept", onClick = { viewModel.respond(req.id, true) })
                            PikSecondaryButton(text = "Decline", onClick = { viewModel.respond(req.id, false) })
                        }
                    }
                }
            }

            if (data.outgoing.isNotEmpty()) {
                item { Text("Sent Requests", style = MaterialTheme.typography.titleMedium) }
                items(data.outgoing, key = { it.id }) { req ->
                    PikSurfaceCard {
                        Text("To: ${req.targetUserId} · ${req.mode.name} · ${req.status}")
                        if (req.status == "PENDING") {
                            TextButton(onClick = { viewModel.cancel(req.id) }) { Text("Cancel Request") }
                        }
                    }
                }
            }

            if (data.matches.isNotEmpty()) {
                item { Text("Mutual Connections", style = MaterialTheme.typography.titleMedium) }
                items(data.matches, key = { it.id }) { match ->
                    PikSurfaceCard {
                        Text("Connected (${match.mode.name}) · ${match.status}")
                    }
                }
            }
        }
    }
}
