package com.pik.feature.selfcare

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikStateContainer

@Composable
fun SelfCareScreen(
    viewModel: SelfCareViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var habitName by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadHabits()
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Solo Mode · Self-Care", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Zero streak shaming or punitive resets. Track calm check-ins at your own pace.",
            style = MaterialTheme.typography.bodyMedium,
        )

        OutlinedTextField(
            value = habitName,
            onValueChange = { habitName = it },
            label = { Text("New self-care habit") },
            modifier = Modifier.fillMaxWidth(),
        )
        Button(
            enabled = habitName.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                .semantics { contentDescription = "Log self-care habit" },
            onClick = {
                viewModel.logHabit(habitName)
                habitName = ""
            },
        ) {
            Text("Log Calm Check-In")
        }

        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.loadHabits() },
        ) { data ->
            data.statusMessage?.let { msg ->
                Text(msg, style = MaterialTheme.typography.labelMedium)
            }
            if (data.habits.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No habits logged yet. Start gently.", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(data.habits, key = { it.id }) { h ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(h.title, style = MaterialTheme.typography.titleMedium)
                                Text(
                                    "Completed: ${h.completedCount} · ${h.nonPunitiveNotice}",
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
