package com.pik.feature.verification

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.domain.profile.VerificationState
import com.pik.domain.profile.VerificationStatus

@Composable
fun VerificationScreen(
    state: VerificationState = VerificationState(
        age18PlusStatus = VerificationStatus.UNVERIFIED,
        identityStatus = VerificationStatus.UNVERIFIED,
        photoStatus = VerificationStatus.UNVERIFIED,
    ),
    modifier: Modifier = Modifier,
) {
    val platformAllowed = AgeGateEvaluator.canEnterPlatform(state)

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Verification & 18+ Safety", style = MaterialTheme.typography.headlineSmall)
        Text(
            "Age (18+), Identity, and Photo verification are strictly separated. Identity or photo checks never substitute for 18+ verification.",
            style = MaterialTheme.typography.bodyMedium,
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("18+ Age Verification (Mandatory)", style = MaterialTheme.typography.titleMedium)
                Text("Status: ${state.age18PlusStatus.name} · Platform Access: $platformAllowed", style = MaterialTheme.typography.bodySmall)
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
            "Note: Live third-party KYC vendor integration (DigiLocker / Yoti / Veriff) requires production credentials.",
            style = MaterialTheme.typography.labelMedium,
        )
    }
}
