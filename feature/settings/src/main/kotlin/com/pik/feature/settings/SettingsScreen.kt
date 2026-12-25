package com.pik.feature.settings

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikPrimaryButton
import com.pik.core.designsystem.PikSecondaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.notifications.OemBatteryExemptionHelper
import com.pik.core.security.SecureScreenFlag

@Composable
fun SettingsScreen(
    onRequestAccountDeletion: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val activity = context as? Activity
    val isAggressiveOem = remember { OemBatteryExemptionHelper.isAggressiveOem() }
    var ignoringBatteryOpt by remember {
        mutableStateOf(OemBatteryExemptionHelper.isIgnoringBatteryOptimizations(context))
    }
    var secureScreenEnabled by remember {
        mutableStateOf(activity?.let { SecureScreenFlag.isEnabled(it) } ?: true)
    }

    LaunchedEffect(Unit) {
        viewModel.loadSettings()
    }

    PikStateContainer(state = uiState, onRetry = { viewModel.loadSettings() }, modifier = modifier) { data ->
        val s = data.settings
        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Settings, Privacy & Accessibility", style = MaterialTheme.typography.headlineSmall)

            PikSurfaceCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text("Screenshot Protection (FLAG_SECURE)", style = MaterialTheme.typography.titleMedium)
                    Switch(
                        checked = secureScreenEnabled,
                        onCheckedChange = { enabled ->
                            secureScreenEnabled = enabled
                            activity?.let { SecureScreenFlag.setEnabled(it, enabled) }
                        },
                    )
                }
            }

            PikSurfaceCard {
                Text("Notification Mode", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("INSTANT", "QUIET", "SCHEDULED", "OFF").forEach { mode ->
                        FilterChip(
                            selected = s.notificationMode == mode,
                            onClick = { viewModel.updateSettings(s.copy(notificationMode = mode)) },
                            label = { Text(mode) },
                        )
                    }
                }
            }

            PikSurfaceCard {
                Text("Privacy & Mode Visibility", style = MaterialTheme.typography.titleMedium)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Read receipts")
                    Switch(checked = s.readReceiptsEnabled, onCheckedChange = { viewModel.updateSettings(s.copy(readReceiptsEnabled = it)) })
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Friends discovery")
                    Switch(checked = s.discoverableInFriends, onCheckedChange = { viewModel.updateSettings(s.copy(discoverableInFriends = it)) })
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Dating discovery")
                    Switch(checked = s.discoverableInDating, onCheckedChange = { viewModel.updateSettings(s.copy(discoverableInDating = it)) })
                }
            }

            PikSurfaceCard {
                Text("Accessibility", style = MaterialTheme.typography.titleMedium)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("High contrast")
                    Switch(checked = s.accessibility.highContrast, onCheckedChange = { viewModel.updateSettings(s.copy(accessibility = s.accessibility.copy(highContrast = it))) })
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Large text")
                    Switch(checked = s.accessibility.largeText, onCheckedChange = { viewModel.updateSettings(s.copy(accessibility = s.accessibility.copy(largeText = it))) })
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Reduce motion")
                    Switch(checked = s.accessibility.reduceMotion, onCheckedChange = { viewModel.updateSettings(s.copy(accessibility = s.accessibility.copy(reduceMotion = it))) })
                }
            }

            PikSurfaceCard {
                Text("Push Delivery Reliability (India OEMs)", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (isAggressiveOem) {
                        "Your device may pause background notifications (MIUI/ColorOS/OxygenOS/FuntouchOS). Exempt Pik from battery restrictions to avoid missed messages."
                    } else if (ignoringBatteryOpt) {
                        "Battery optimization is disabled for Pik — timely notifications are enabled."
                    } else {
                        "If notifications arrive late, allow unrestricted background battery usage for Pik."
                    },
                    style = MaterialTheme.typography.bodySmall,
                )
                PikSecondaryButton(
                    text = if (ignoringBatteryOpt) "Open App Battery Settings" else "Allow Reliable Notifications",
                    onClick = {
                        runCatching {
                            context.startActivity(
                                OemBatteryExemptionHelper.buildBatteryExemptionIntent(context.packageName),
                            )
                        }.onFailure {
                            runCatching {
                                context.startActivity(
                                    OemBatteryExemptionHelper.buildAppDetailsFallbackIntent(context.packageName),
                                )
                            }
                        }
                        ignoringBatteryOpt = OemBatteryExemptionHelper.isIgnoringBatteryOptimizations(context)
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
            }

            PikPrimaryButton(
                text = "Export My Data (DSAR)",
                onClick = { viewModel.exportData() },
                modifier = Modifier.fillMaxWidth(),
            )
            if (!data.exportStatus.isNullOrBlank()) {
                Text(data.exportStatus, style = MaterialTheme.typography.bodySmall)
            }
            PikSecondaryButton(
                text = "Initiate Account Deletion",
                onClick = onRequestAccountDeletion,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
