package com.pik.feature.verification

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikStateContainer

@Composable
fun VerificationScreen(
    viewModel: VerificationViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.refreshStatus()
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Verification & 18+ Safety", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Age (18+), Identity, and Photo verification are strictly separated. Identity or photo checks never substitute for 18+ verification.",
            style = MaterialTheme.typography.bodyMedium,
        )

        PikStateContainer(
            state = uiState,
            onRetry = { viewModel.refreshStatus() },
        ) { data ->
            val state = data.state
            val platformAllowed = AgeGateEvaluator.canEnterPlatform(state)
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("18+ Age Verification (Mandatory)", style = MaterialTheme.typography.titleMedium)
                        Text("Status: ${state.age18PlusStatus.name} · Platform Access: $platformAllowed", style = MaterialTheme.typography.bodySmall)
                        Button(
                            onClick = { viewModel.startAgeVerification() },
                            modifier = Modifier.padding(top = 6.dp),
                        ) {
                            Text("Check / Start 18+ Verification")
                        }
                    }
                }
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Identity Verification (Optional)", style = MaterialTheme.typography.titleMedium)
                        Text("Status: ${state.identityStatus.name}", style = MaterialTheme.typography.bodySmall)
                    }
                }
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Photo Selfie Verification (Optional)", style = MaterialTheme.typography.titleMedium)
                        Text("Status: ${state.photoStatus.name}", style = MaterialTheme.typography.bodySmall)
                    }
                }
                Text(
                    data.notice ?: "Note: Live third-party KYC vendor integration (DigiLocker / Yoti / Veriff) requires production credentials.",
                    style = MaterialTheme.typography.labelMedium,
                )
                data.datingEligibilityLabel?.let { status ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("Server Feature Eligibility (F-29)", style = MaterialTheme.typography.titleMedium)
                            Text("Dating Discovery: $status", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
