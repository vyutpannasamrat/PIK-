package com.pik.feature.safety

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun ConsentCentreScreen(modifier: Modifier = Modifier) {
    val stateHolder = remember { SafetyConsentStateHolder() }
    val consents by stateHolder.consents.collectAsStateWithLifecycle()

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Consent Centre", style = MaterialTheme.typography.headlineSmall)
        Text("All sensitive permissions default OFF. Withdraw consent anytime.", style = MaterialTheme.typography.bodySmall)
        consents.values.forEach { pref ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(pref.scope.name.replace('_', ' '), style = MaterialTheme.typography.bodyMedium)
                Switch(
                    checked = pref.granted,
                    onCheckedChange = { stateHolder.setConsent(pref.scope, it) },
                )
            }
        }
    }
}
