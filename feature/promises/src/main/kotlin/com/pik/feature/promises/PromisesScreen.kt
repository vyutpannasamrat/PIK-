package com.pik.feature.promises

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
import com.pik.core.designsystem.PikStateContainer

@Composable
fun PromisesScreen(
    viewModel: PromisesViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var title by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadPromises()
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Promise Garden", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Shared commitments with Asia/Kolkata timezone preservation and flexible recurrence.",
            style = MaterialTheme.typography.bodyMedium,
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Promise title") },
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            enabled = title.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                .semantics { contentDescription = "Create promise" },
            onClick = {
                viewModel.addPromise(title)
                title = ""
            },
        ) {
            Text("Create Promise")
        }

        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.loadPromises() },
        ) { data ->
            data.statusMessage?.let { msg ->
                Text(msg, style = MaterialTheme.typography.labelMedium)
            }
            if (data.promises.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No promises yet. Plant your first commitment above.", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(data.promises, key = { it.id }) { p ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(p.title, style = MaterialTheme.typography.titleMedium)
                                    Text("Timezone: ${p.userTimezone} · Status: ${p.status}", style = MaterialTheme.typography.bodySmall)
                                }
                                if (!p.completed) {
                                    OutlinedButton(onClick = { viewModel.completePromise(p.id) }) {
                                        Text("Complete")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
