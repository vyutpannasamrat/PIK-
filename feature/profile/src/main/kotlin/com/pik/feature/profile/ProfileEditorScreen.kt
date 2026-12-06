package com.pik.feature.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.pik.core.designsystem.PikSecondaryButton
import com.pik.core.designsystem.PikStateContainer
import com.pik.core.designsystem.PikSurfaceCard
import com.pik.core.designsystem.PikTextField
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.profile.ProfileVisibility

@Composable
fun ProfileEditorScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadProfileAndQuestion()
    }

    PikStateContainer(
        state = uiState,
        onRetry = { viewModel.loadProfileAndQuestion() },
        modifier = modifier,
    ) { data ->
        val profile = data.profile
        var displayName by remember(profile?.userId) { mutableStateOf(profile?.displayName.orEmpty()) }
        var bio by remember(profile?.userId) { mutableStateOf(profile?.bio.orEmpty()) }
        var city by remember(profile?.userId) { mutableStateOf(profile?.city.orEmpty()) }
        var profession by remember(profile?.userId) { mutableStateOf(profile?.profession.orEmpty()) }
        var interests by remember(profile?.userId) { mutableStateOf(profile?.interests?.joinToString(", ").orEmpty()) }
        var visibility by remember(profile?.userId) { mutableStateOf(profile?.visibility ?: ProfileVisibility.PUBLIC) }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Profile, 3 Modes & Questionnaire", style = MaterialTheme.typography.headlineSmall)
                if (!data.statusMessage.isNullOrBlank()) {
                    Text(data.statusMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                }
            }

            if (profile != null) {
                item {
                    PikSurfaceCard {
                        Text("Completion: ${profile.completionPercent}%", style = MaterialTheme.typography.titleMedium)
                        Text(
                            "Verification — Age 18+: ${profile.verification.age18PlusStatus} · " +
                                "Identity: ${profile.verification.identityStatus} · Photo: ${profile.verification.photoStatus}",
                            style = MaterialTheme.typography.bodySmall,
                        )
                    }
                }

                item {
                    PikSurfaceCard {
                        Text("Identity & Visibility", style = MaterialTheme.typography.titleMedium)
                        PikTextField(value = displayName, onValueChange = { displayName = it }, label = "Display name")
                        PikTextField(value = bio, onValueChange = { bio = it }, label = "Bio", singleLine = false)
                        PikTextField(value = city, onValueChange = { city = it }, label = "City")
                        PikTextField(value = profession, onValueChange = { profession = it }, label = "Profession (optional)")
                        PikTextField(value = interests, onValueChange = { interests = it }, label = "Interests (comma-separated)")

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ProfileVisibility.entries.forEach { vis ->
                                FilterChip(
                                    selected = visibility == vis,
                                    onClick = { visibility = vis },
                                    label = { Text(vis.name) },
                                )
                            }
                        }

                        PikPrimaryButton(
                            text = "Save Profile",
                            onClick = {
                                viewModel.saveProfile(
                                    displayName = displayName,
                                    bio = bio,
                                    city = city,
                                    profession = profession.ifBlank { null },
                                    interestsCsv = interests,
                                    visibility = visibility,
                                )
                            },
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }

                if (profile.photos.isNotEmpty()) {
                    items(profile.photos, key = { it.id }) { photo ->
                        PikSurfaceCard {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text("#${photo.position + 1} · ${photo.objectKey} (${photo.mimeType})")
                                Row {
                                    TextButton(onClick = { viewModel.movePhotoUp(photo.id) }) { Text("Up") }
                                    TextButton(onClick = { viewModel.deletePhoto(photo.id) }) { Text("Remove") }
                                }
                            }
                        }
                    }
                }

                item {
                    Text("Three Independent Connection Modes", style = MaterialTheme.typography.titleMedium)
                }

                items(ConnectionMode.entries) { mode ->
                    val cfg = profile.modeConfigs[mode]
                    val enabled = cfg?.enabled ?: false
                    PikSurfaceCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text(mode.name, style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "Visibility: ${cfg?.visibility ?: ProfileVisibility.HIDDEN} · Consent: ${cfg?.consentGranted ?: false}",
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                            Switch(
                                checked = enabled,
                                onCheckedChange = { nextEnabled ->
                                    viewModel.configureMode(
                                        mode = mode,
                                        enabled = nextEnabled,
                                        consentGranted = nextEnabled,
                                        visibility = if (nextEnabled) ProfileVisibility.PUBLIC else ProfileVisibility.HIDDEN,
                                        distanceKm = cfg?.distanceKm ?: 25,
                                        sameProfessionOnly = cfg?.sameProfessionOnly ?: false,
                                    )
                                },
                            )
                        }
                    }
                }
            }

            item {
                val question = data.nextQuestion
                PikSurfaceCard {
                    Text("Adaptive Questionnaire (Non-AI)", style = MaterialTheme.typography.titleMedium)
                    Text(
                        "Completeness: ${(data.metrics.profileCompleteness * 100).toInt()}% · " +
                            "Confidence: ${(data.metrics.evidenceConfidence * 100).toInt()}% · " +
                            "Stability: ${(data.metrics.preferenceStability * 100).toInt()}%",
                        style = MaterialTheme.typography.bodySmall,
                    )
                    if (question != null) {
                        Text(question.promptText, style = MaterialTheme.typography.bodyMedium)
                        question.options.forEach { option ->
                            PikSecondaryButton(
                                text = option,
                                onClick = { viewModel.answerQuestion(question.id, option) },
                                modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                            )
                        }
                        TextButton(onClick = { viewModel.skipQuestion(question.id) }) {
                            Text("Skip Question")
                        }
                    } else {
                        Text("All current questions answered or skipped.", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
