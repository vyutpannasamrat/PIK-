package com.pik.feature.discovery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.DiscoveryCandidate
import com.pik.domain.discovery.DiscoveryPreferences

@Composable
fun DiscoverScreen(
    candidates: List<DiscoveryCandidate> = listOf(
        DiscoveryCandidate("u1", "Rohan", "Bengaluru", "Architect", listOf("Sketching", "Trekking"), true, true, false, false, 4.2),
        DiscoveryCandidate("u2", "Ananya", "Bengaluru", "Product Designer", listOf("Indie Film", "Coffee"), true, true, true, false, 3.1),
        DiscoveryCandidate("u3", "Kabir", "Bengaluru", "Musician", listOf("Jazz", "Cycling"), true, false, false, true, 6.0),
    ),
    modifier: Modifier = Modifier,
) {
    var activeMode by remember { mutableStateOf(ConnectionMode.FRIENDS) }
    var hiddenIds by remember { mutableStateOf(emptySet<String>()) }
    val filter = remember { DiscoveryPolicyFilter() }

    val visible = remember(activeMode, hiddenIds, candidates) {
        filter.filterEligibleCandidates(
            candidates = candidates,
            blockedUserIds = hiddenIds,
            preferences = DiscoveryPreferences(activeMode = activeMode),
        )
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Discover", style = MaterialTheme.typography.headlineSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ConnectionMode.entries.forEach { mode ->
                FilterChip(
                    selected = activeMode == mode,
                    onClick = { activeMode = mode },
                    label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) },
                )
            }
        }

        if (visible.isEmpty()) {
            Text(
                "No profiles match this mode right now. Try widening your filters or switching modes.",
                style = MaterialTheme.typography.bodyMedium,
            )
        } else {
            visible.forEach { candidate ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text("${candidate.displayName} · ${candidate.city}", style = MaterialTheme.typography.titleMedium)
                        candidate.profession?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
                        Text("Shared interests: ${candidate.sharedInterests.joinToString()}", style = MaterialTheme.typography.bodySmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(onClick = {}) { Text("Connect") }
                            OutlinedButton(onClick = { hiddenIds = hiddenIds + candidate.userId }) { Text("Hide") }
                        }
                    }
                }
            }
        }
    }
}
