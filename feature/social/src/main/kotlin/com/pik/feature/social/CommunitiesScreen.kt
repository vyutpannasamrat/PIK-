package com.pik.feature.social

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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.pik.domain.social.GroupPrivacy

@Composable
fun CommunitiesScreen(
    modifier: Modifier = Modifier,
    viewModel: CommunitiesViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var groupName by remember { mutableStateOf("") }
    var privacy by remember { mutableStateOf(GroupPrivacy.PUBLIC) }
    var postBody by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadGroups()
    }

    PikStateContainer(state = uiState, onRetry = { viewModel.loadGroups() }, modifier = modifier) { data ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text("Communities & Groups", style = MaterialTheme.typography.headlineSmall)
                data.statusMessage?.let { msg ->
                    Text(msg, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }

            item {
                PikSurfaceCard {
                    Text("Create a Community", style = MaterialTheme.typography.titleMedium)
                    PikTextField(value = groupName, onValueChange = { groupName = it }, label = "Community name")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        GroupPrivacy.entries.forEach { p ->
                            FilterChip(selected = privacy == p, onClick = { privacy = p }, label = { Text(p.name) })
                        }
                    }
                    PikPrimaryButton(
                        text = "Create Group",
                        onClick = {
                            viewModel.createGroup(groupName, "", privacy, ConnectionMode.FRIENDS)
                            groupName = ""
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }

            items(data.groups, key = { it.id }) { group ->
                PikSurfaceCard {
                    Text("${group.name} (${group.privacy.name})", style = MaterialTheme.typography.titleSmall)
                    Text("${group.membersCount} member(s) · ${group.mode.name}", style = MaterialTheme.typography.bodySmall)
                    PikSecondaryButton(
                        text = "Join / Open",
                        onClick = { viewModel.joinAndOpenGroup(group.id) },
                        modifier = Modifier.padding(top = 6.dp),
                    )
                }
            }

            val selectedId = data.selectedGroupId
            if (selectedId != null) {
                item {
                    PikSurfaceCard {
                        Text("Group Discussion", style = MaterialTheme.typography.titleMedium)
                        PikTextField(value = postBody, onValueChange = { postBody = it }, label = "Write a group post")
                        PikPrimaryButton(
                            text = "Publish",
                            onClick = {
                                viewModel.postInGroup(selectedId, postBody)
                                postBody = ""
                            },
                            modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                        )
                    }
                }
                items(data.selectedGroupPosts, key = { it.id }) { gp ->
                    PikSurfaceCard {
                        Text(gp.authorId, style = MaterialTheme.typography.labelLarge)
                        Text(gp.body, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
