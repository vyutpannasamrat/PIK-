package com.pik.feature.promises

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.pik.domain.commitments.RecurrenceRule
import java.time.Instant
import java.util.UUID

private data class PromiseUiItem(
    val id: String,
    val title: String,
    val userTimezone: String,
    val nextDueFormatted: String,
    val completed: Boolean,
)

@Composable
fun PromisesScreen(modifier: Modifier = Modifier) {
    var title by remember { mutableStateOf("") }
    var everyDaysText by remember { mutableStateOf("4") }
    var promises by remember { mutableStateOf<List<PromiseUiItem>>(emptyList()) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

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
        OutlinedTextField(
            value = everyDaysText,
            onValueChange = { everyDaysText = it },
            label = { Text("Repeat every N days") },
            modifier = Modifier.fillMaxWidth(),
        )
        errorMsg?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Button(
            onClick = {
                val days = everyDaysText.toLongOrNull()
                if (title.isBlank() || days == null || days <= 0L) {
                    errorMsg = "Enter a valid promise title and positive recurrence days."
                } else {
                    errorMsg = null
                    val nextDueMs = PromiseRecurrenceCalculator.nextDueUtcMs(
                        currentDueUtcMs = System.currentTimeMillis(),
                        rule = RecurrenceRule.CUSTOM,
                        userTimezone = "Asia/Kolkata",
                        customIntervalDays = days,
                    )
                    promises = promises + PromiseUiItem(
                        id = UUID.randomUUID().toString(),
                        title = title.trim(),
                        userTimezone = "Asia/Kolkata",
                        nextDueFormatted = nextDueMs?.let { Instant.ofEpochMilli(it).toString() } ?: "Once",
                        completed = false,
                    )
                    title = ""
                }
            },
            modifier = Modifier
                .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                .semantics { contentDescription = "Create promise" },
        ) {
            Text("Plant Promise")
        }

        if (promises.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No promises planted yet.")
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(promises, key = { it.id }) { p ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(p.title, style = MaterialTheme.typography.titleMedium)
                            Text("Timezone: ${p.userTimezone} · Next due: ${p.nextDueFormatted}", style = MaterialTheme.typography.bodySmall)
                            Button(
                                onClick = {
                                    promises = promises.map { if (it.id == p.id) it.copy(completed = !it.completed) else it }
                                },
                            ) {
                                Text(if (p.completed) "Completed" else "Mark Kept")
                            }
                        }
                    }
                }
            }
        }
    }
}
