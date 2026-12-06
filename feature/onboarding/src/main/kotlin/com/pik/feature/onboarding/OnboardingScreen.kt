package com.pik.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.domain.discovery.ConnectionMode

@Composable
fun OnboardingScreen(
    onComplete: (Set<ConnectionMode>) -> Unit,
    modifier: Modifier = Modifier,
) {
    var confirmed18Plus by remember { mutableStateOf(false) }
    var selectedModes by remember { mutableStateOf(setOf(ConnectionMode.FRIENDS)) }

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Set Your Connection Intent", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Friends, Dating, and Casual discovery stay strictly separated. You can change this anytime.",
            style = MaterialTheme.typography.bodyMedium,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ConnectionMode.entries.forEach { mode ->
                val active = mode in selectedModes
                FilterChip(
                    selected = active,
                    onClick = {
                        selectedModes = if (active && selectedModes.size > 1) {
                            selectedModes - mode
                        } else {
                            selectedModes + mode
                        }
                    },
                    label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) },
                )
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = confirmed18Plus,
                onCheckedChange = { confirmed18Plus = it },
            )
            Text(
                "I confirm I am 18+ years old (full age verification required before Dating).",
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Button(
            onClick = { onComplete(selectedModes) },
            enabled = confirmed18Plus,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Enter Pik")
        }
    }
}
