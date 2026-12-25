package com.pik.feature.recommendations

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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikUiState

@Composable
fun ExploreScreen(
    modifier: Modifier = Modifier,
    viewModel: ExploreViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("DATE_ROULETTE") }
    var partnerUserId by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadProposals()
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Explore & Celebrations", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Propose food trails, films, Date Roulette & open cultural celebrations (zero belief inference).",
            style = MaterialTheme.typography.bodyMedium,
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Experience idea") },
            modifier = Modifier.fillMaxWidth(),
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Category") },
                modifier = Modifier.weight(1f),
            )
            OutlinedTextField(
                value = partnerUserId,
                onValueChange = { partnerUserId = it },
                label = { Text("Partner ID") },
                modifier = Modifier.weight(1f),
            )
        }
        Button(
            onClick = {
                viewModel.proposeExperience(title, category, partnerUserId)
                title = ""
            },
            enabled = title.isNotBlank() && partnerUserId.isNotBlank(),
            modifier = Modifier
                .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                .semantics { contentDescription = "Send experience proposal" },
        ) {
            Text("Propose Experience")
        }

        when (val state = uiState) {
            is PikUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is PikUiState.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(state.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = { viewModel.loadProposals() }) {
                        Text("Retry")
                    }
                }
            }
            is PikUiState.Empty, is PikUiState.Offline, is PikUiState.Disabled -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No active proposals or celebrations.")
                }
            }
            is PikUiState.Success -> {
                val data = state.data
                data.statusMessage?.let {
                    Text(it, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
                if (data.proposals.isEmpty() && data.celebrations.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            "No proposals yet. Create an experience proposal above to plan a date, meal, or activity.",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        items(data.proposals, key = { it.id }) { p ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text(p.title, style = MaterialTheme.typography.titleMedium)
                                    Text("${p.category} · Status: ${p.status}", style = MaterialTheme.typography.bodySmall)
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(onClick = { viewModel.respondToProposal(p.id, true) }) {
                                            Text("Confirm")
                                        }
                                        OutlinedButton(onClick = { viewModel.respondToProposal(p.id, false) }) {
                                            Text("Decline")
                                        }
                                    }
                                }
                            }
                        }
                        items(data.celebrations, key = { it.id }) { item ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(item.title, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        if (item.isPredictedDate) "${item.localDateLabel} (Predicted)" else item.localDateLabel,
                                        style = MaterialTheme.typography.bodySmall,
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
