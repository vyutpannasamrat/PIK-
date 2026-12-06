package com.pik.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField
import com.pik.domain.discovery.ConnectionMode

@Composable
fun OnboardingScreen(
    onComplete: (Set<ConnectionMode>) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var confirmed18Plus by remember { mutableStateOf(false) }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.submitOnboarding() },
        modifier = modifier,
    ) { data ->
        if (data.completedAt != null) {
            OnboardingCompletedScreen(
                selectedModes = data.selectedModes,
                onEnterPik = { onComplete(data.selectedModes) },
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Text("Onboarding & Connection Intent", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Friends, Dating, and Casual discovery stay strictly separated. You can change this anytime.",
                    style = MaterialTheme.typography.bodyMedium,
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ConnectionMode.entries.forEach { mode ->
                        val active = mode in data.selectedModes
                        FilterChip(
                            selected = active,
                            onClick = { viewModel.toggleMode(mode) },
                            label = { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) },
                        )
                    }
                }

                PikTextField(
                    value = data.communicationStyle,
                    onValueChange = { viewModel.updateQuestionnaire(it, data.weekendVibe, data.profileBioDraft) },
                    label = "Communication style",
                )
                PikTextField(
                    value = data.weekendVibe,
                    onValueChange = { viewModel.updateQuestionnaire(data.communicationStyle, it, data.profileBioDraft) },
                    label = "Weekend vibe",
                )
                PikTextField(
                    value = data.profileBioDraft,
                    onValueChange = { viewModel.updateQuestionnaire(data.communicationStyle, data.weekendVibe, it) },
                    label = "Short intro (profile setup)",
                    singleLine = false,
                )

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = confirmed18Plus,
                        onCheckedChange = { confirmed18Plus = it },
                    )
                    Text(
                        "I confirm I am 18+ years old (server-side verification required before Dating).",
                        style = MaterialTheme.typography.bodySmall,
                    )
                }

                PikPrimaryButton(
                    text = "Complete Onboarding",
                    onClick = { viewModel.submitOnboarding() },
                    enabled = confirmed18Plus,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
fun OnboardingCompletedScreen(
    selectedModes: Set<ConnectionMode>,
    onEnterPik: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("You're Ready for Pik", style = MaterialTheme.typography.headlineMedium)
        PikSurfaceCard {
            Text("Active Modes: ${selectedModes.joinToString { it.name }}")
            Text("Your consents and onboarding preferences have been saved.")
        }
        PikPrimaryButton(
            text = "Enter Pik",
            onClick = onEnterPik,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
