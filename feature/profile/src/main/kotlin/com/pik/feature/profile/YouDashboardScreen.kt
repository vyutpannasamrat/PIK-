package com.pik.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun YouDashboardScreen(
    onOpenConnectionPortal: () -> Unit = {},
    onOpenDuoWallet: () -> Unit = {},
    onOpenConsentCentre: () -> Unit = {},
    onOpenHelpSupport: () -> Unit = {},
    onOpenProfileEditor: () -> Unit = {},
    onOpenMatchingRequests: () -> Unit = {},
    onOpenCommunities: () -> Unit = {},
    onOpenGifts: () -> Unit = {},
    onOpenPromises: () -> Unit = {},
    onOpenSelfCare: () -> Unit = {},
    onOpenAchievements: () -> Unit = {},
    onOpenVerification: () -> Unit = {},
    onOpenStories: () -> Unit = {},
    onOpenCalls: () -> Unit = {},
    onOpenSettings: () -> Unit = {},
    onOpenRelationshipInsights: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text("You · Identity & Control", style = MaterialTheme.typography.headlineSmall)
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Profile & 3 Connection Modes", style = MaterialTheme.typography.titleMedium)
                    Text("Edit profile, photos, Friends/Dating/Casual modes, and adaptive questionnaire", style = MaterialTheme.typography.bodySmall)
                    Button(onClick = onOpenProfileEditor) { Text("Edit Profile & Modes") }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Connections, Communities & Gifts", style = MaterialTheme.typography.titleMedium)
                    Button(onClick = onOpenMatchingRequests) { Text("Connection Requests & Matches") }
                    Button(onClick = onOpenCommunities) { Text("Communities & Groups") }
                    Button(onClick = onOpenGifts) { Text("Gifts & Celebrations") }
                    Button(onClick = onOpenPromises) { Text("Promise Garden") }
                    Button(onClick = onOpenSelfCare) { Text("Solo Mode · Self-Care") }
                    Button(onClick = onOpenAchievements) { Text("Milestones & Achievements") }
                    Button(onClick = onOpenStories) { Text("24-Hour Stories") }
                    Button(onClick = onOpenCalls) { Text("Audio & Video Calls") }
                    Button(onClick = onOpenRelationshipInsights) { Text("Relationship Analytics (Non-AI)") }
                    Button(onClick = onOpenSettings) { Text("Settings, Accessibility & Export") }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Verification Status (Strictly Separate)", style = MaterialTheme.typography.titleMedium)
                    Text("Age 18+: Pending · Identity: Optional · Photo: Optional", style = MaterialTheme.typography.bodySmall)
                    Button(onClick = onOpenVerification) { Text("Manage Verification") }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Connection Portal", style = MaterialTheme.typography.titleMedium)
                    Text("Mutual-consent ranks · Material progression · Breakup archive", style = MaterialTheme.typography.bodySmall)
                    Button(onClick = onOpenConnectionPortal) { Text("Open Connection Portal") }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("DUO WALLET", style = MaterialTheme.typography.titleMedium)
                    Text("Exact-decimal splits · Gifts strictly separate from debt", style = MaterialTheme.typography.bodySmall)
                    Button(onClick = onOpenDuoWallet) { Text("Open DUO WALLET") }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Consent Centre & DSAR Vault", style = MaterialTheme.typography.titleMedium)
                    Text("All Location/Analytics opt-ins default OFF · Export ZIP & Tombstone deletion ready", style = MaterialTheme.typography.bodySmall)
                    Button(onClick = onOpenConsentCentre) { Text("Open Consent Centre") }
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Settings · Help & Support", style = MaterialTheme.typography.titleMedium)
                    Text("Browse FAQs, contact human support, or track your support tickets", style = MaterialTheme.typography.bodySmall)
                    Button(onClick = onOpenHelpSupport) { Text("Open Help & Support") }
                }
            }
        }
    }
}
