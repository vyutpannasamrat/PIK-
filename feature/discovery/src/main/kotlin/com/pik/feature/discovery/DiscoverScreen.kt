package com.pik.feature.discovery

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikModalBottomSheet
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikSecondaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.DiscoveryCandidate

@Composable
fun DiscoverScreen(
    candidates: List<DiscoveryCandidate> = listOf(
        DiscoveryCandidate("u1", "Rohan", "Bengaluru", "Architect", listOf("Sketching", "Trekking"), true, true, false, false, 4.2, explanation = "FRIENDS mode match · 2 shared interest(s)"),
        DiscoveryCandidate("u2", "Ananya", "Bengaluru", "Product Designer", listOf("Indie Film", "Coffee"), true, true, true, false, 3.1, explanation = "DATING/FRIENDS match · Same city"),
        DiscoveryCandidate("u3", "Kabir", "Bengaluru", "Musician", listOf("Jazz", "Cycling"), true, false, false, true, 6.0, explanation = "CASUAL mode match · 2 shared interest(s)"),
    ),
    modifier: Modifier = Modifier,
    viewModel: DiscoverViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(candidates) {
        viewModel.loadCandidates(candidates)
    }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.loadCandidates(candidates) },
        modifier = modifier,
    ) { data ->
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Discover", style = MaterialTheme.typography.headlineSmall)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ConnectionMode.entries.forEach { mode ->
                    FilterChip(
                        selected = data.activeMode == mode,
                        onClick = { viewModel.selectMode(mode, candidates) },
                        label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) },
                    )
                }
            }

            PikTextField(
                value = data.searchQuery,
                onValueChange = { viewModel.updateSearch(it, candidates) },
                label = "Search by name, city, or interest",
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("Location-based distance filter", style = MaterialTheme.typography.bodySmall)
                Switch(
                    checked = data.locationOptIn,
                    onCheckedChange = { viewModel.toggleLocationOptIn(it, candidates) },
                )
            }

            if (data.activeMode == ConnectionMode.DATING && !data.datingConsentGranted) {
                PikSurfaceCard {
                    Text("Dating Discovery Consent", style = MaterialTheme.typography.titleSmall)
                    Text("Explicit DPDP consent is required to unlock Dating recommendations.")
                    PikPrimaryButton(
                        text = "Grant Dating Consent",
                        onClick = { viewModel.setDatingConsent(true, candidates) },
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
            }

            if (!data.statusMessage.isNullOrBlank()) {
                Text(data.statusMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
            }

            if (data.candidates.isEmpty()) {
                PikSurfaceCard {
                    Text("No eligible profiles in ${data.activeMode.name} mode right now.", style = MaterialTheme.typography.titleSmall)
                    Text("Adjust your filters or check back later.", style = MaterialTheme.typography.bodySmall)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(data.candidates, key = { it.userId }) { candidate ->
                        PikSurfaceCard {
                            Text(
                                "${candidate.displayName} · ${candidate.city}",
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                "${candidate.profession ?: "Member"} · ${candidate.sharedInterests.joinToString(", ")}",
                                style = MaterialTheme.typography.bodySmall,
                            )
                            if (candidate.explanation.isNotBlank()) {
                                Text(
                                    "Why this: ${candidate.explanation}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                PikPrimaryButton(
                                    text = "Connect",
                                    onClick = { viewModel.sendConnectionRequest(candidate.userId) },
                                )
                                PikSecondaryButton(
                                    text = "Preview",
                                    onClick = { viewModel.openPreview(candidate) },
                                )
                                TextButton(onClick = { viewModel.blockCandidate(candidate.userId, candidates) }) {
                                    Text("Hide")
                                }
                            }
                        }
                    }
                }
            }
        }

        val preview = data.previewCandidate
        if (preview != null) {
            PikModalBottomSheet(onDismissRequest = { viewModel.openPreview(null) }) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(preview.displayName, style = MaterialTheme.typography.headlineSmall)
                    Text("${preview.city} · ${preview.profession ?: "Member"}")
                    Text("Interests: ${preview.sharedInterests.joinToString(", ")}")
                    if (preview.explanation.isNotBlank()) {
                        Text("Recommendation reason: ${preview.explanation}", style = MaterialTheme.typography.bodySmall)
                    }
                    PikPrimaryButton(
                        text = "Send ${data.activeMode.name} Request",
                        onClick = { viewModel.sendConnectionRequest(preview.userId) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    TextButton(onClick = { viewModel.blockCandidate(preview.userId, candidates) }) {
                        Text("Block & Hide")
                    }
                }
            }
        }
    }
}
