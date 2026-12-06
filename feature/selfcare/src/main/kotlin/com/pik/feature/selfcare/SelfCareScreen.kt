package com.pik.feature.selfcare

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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

private data class SelfCareHabitUi(
    val title: String,
    val progress: HabitProgress,
)

@Composable
fun SelfCareScreen(modifier: Modifier = Modifier) {
    var habitName by remember { mutableStateOf("") }
    var habits by remember { mutableStateOf<List<SelfCareHabitUi>>(emptyList()) }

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
            onClick = {
                if (habitName.isNotBlank()) {
                    val trimmed = habitName.trim()
                    habits = habits + SelfCareHabitUi(
                        title = trimmed,
                        progress = HabitProgress(habitId = "habit-${habits.size + 1}", completedDays = 0, isPaused = false),
                    )
                    habitName = ""
                }
            },
            enabled = habitName.isNotBlank(),
            modifier = Modifier
                .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                .semantics { contentDescription = "Add self-care habit" },
        ) {
            Text("Add Habit")
        }

        if (habits.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No self-care habits added yet.")
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(habits, key = { it.progress.habitId }) { habit ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(habit.title, style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Check-ins: ${habit.progress.completedDays} · ${if (habit.progress.isPaused) "Paused" else "Active"}",
                                style = MaterialTheme.typography.bodySmall,
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    enabled = !habit.progress.isPaused,
                                    onClick = {
                                        habits = habits.map {
                                            if (it.progress.habitId == habit.progress.habitId) {
                                                it.copy(progress = SoloModeHabitTracker.recordCompletion(it.progress))
                                            } else {
                                                it
                                            }
                                        }
                                    },
                                ) {
                                    Text("Log Check-In")
                                }
                                OutlinedButton(
                                    onClick = {
                                        habits = habits.map {
                                            if (it.progress.habitId == habit.progress.habitId) {
                                                val next = if (it.progress.isPaused) {
                                                    SoloModeHabitTracker.resumeHabit(it.progress)
                                                } else {
                                                    SoloModeHabitTracker.pauseHabit(it.progress)
                                                }
                                                it.copy(progress = next)
                                            } else {
                                                it
                                            }
                                        }
                                    },
                                ) {
                                    Text(if (habit.progress.isPaused) "Resume" else "Pause")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
