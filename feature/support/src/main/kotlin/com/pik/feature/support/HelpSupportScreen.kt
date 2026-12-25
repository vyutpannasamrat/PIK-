package com.pik.feature.support

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.pik.core.designsystem.PikUiState

/**
 * Customer-facing Help & Support screen (`You → Settings → Help & Support`, F-28 / ADR-039).
 * Provides Help Centre FAQ search, Contact Support, My Support Tickets, Safety Support, and Privacy/DSAR pathways.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpSupportScreen(
    onOpenConsentCentre: () -> Unit = {},
    viewModel: SupportViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val supportData = (uiState as? PikUiState.Success)?.data ?: SupportUiData()
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(SupportCategory.ACCOUNT_LOGIN) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var subject by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadTickets()
    }

    val faqs = remember {
        listOf(
            HelpArticleSummary(
                "how-e2ee-works",
                "How End-to-End Encryption Works",
                "Private chats are encrypted on your device. Human support staff cannot read encrypted messages.",
                SupportCategory.CHAT_MESSAGING,
            ),
            HelpArticleSummary(
                "report-safety",
                "Safety Support & Reporting Harassment",
                "Submit voluntary screenshots for human Safety Specialist review.",
                SupportCategory.HARASSMENT_ABUSE_REPORTS,
            ),
            HelpArticleSummary(
                "privacy-dsar",
                "Privacy, Consent & DSAR Export/Deletion",
                "Manage consents or request data export/account deletion.",
                SupportCategory.PRIVACY_DATA_REQUESTS,
            ),
        )
    }

    val filteredFaqs = faqs.filter {
        searchQuery.isBlank() ||
            it.title.contains(searchQuery, ignoreCase = true) ||
            it.summary.contains(searchQuery, ignoreCase = true)
    }

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text("Help & Support", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Human-operated support. Staff never see your E2EE messages, passwords, OTPs, or PINs.",
                style = MaterialTheme.typography.bodySmall,
            )
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search FAQs & Help Articles") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = "Search Help Articles" },
            )
        }

        items(filteredFaqs, key = { it.slug }) { article ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(article.title, style = MaterialTheme.typography.titleSmall)
                    Text(article.summary, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Contact Human Support", style = MaterialTheme.typography.titleMedium)

                    ExposedDropdownMenuBox(
                        expanded = categoryExpanded,
                        onExpandedChange = { categoryExpanded = !categoryExpanded },
                    ) {
                        OutlinedTextField(
                            value = selectedCategory.displayName,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Support Category") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                            modifier = Modifier.menuAnchor().fillMaxWidth(),
                        )
                        ExposedDropdownMenu(
                            expanded = categoryExpanded,
                            onDismissRequest = { categoryExpanded = false },
                        ) {
                            SupportCategory.entries.forEach { cat ->
                                DropdownMenuItem(
                                    text = { Text(cat.displayName) },
                                    onClick = {
                                        selectedCategory = cat
                                        categoryExpanded = false
                                    },
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = subject,
                        onValueChange = { subject = it },
                        label = { Text("Subject") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        label = { Text("Describe your issue") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3,
                    )

                    Button(
                        enabled = subject.isNotBlank() && description.isNotBlank(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                            .semantics { contentDescription = "Submit support ticket" },
                        onClick = {
                            viewModel.submitTicket(selectedCategory, subject, description)
                            subject = ""
                            description = ""
                        },
                    ) {
                        Text("Submit Support Ticket")
                    }
                    supportData.statusMessage?.let { msg ->
                        Text(msg, style = MaterialTheme.typography.labelMedium)
                    }
                    if (uiState is PikUiState.Error) {
                        Text((uiState as PikUiState.Error).message, style = MaterialTheme.typography.labelMedium)
                        OutlinedButton(onClick = { viewModel.loadTickets() }) {
                            Text("Retry")
                        }
                    }
                }
            }
        }

        item {
            OutlinedButton(
                onClick = onOpenConsentCentre,
                modifier = Modifier
                    .fillMaxWidth()
                    .sizeIn(minWidth = 48.dp, minHeight = 48.dp)
                    .semantics { contentDescription = "Open Privacy and Data Requests" },
            ) {
                Text("Privacy and Data Requests (Consent & DSAR)")
            }
        }

        if (supportData.tickets.isNotEmpty()) {
            item {
                Text("My Support Tickets", style = MaterialTheme.typography.titleMedium)
            }
            items(supportData.tickets, key = { it.id }) { ticket ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("${ticket.ticketNumber} · ${ticket.subject}", style = MaterialTheme.typography.titleSmall)
                        Text("Category: ${ticket.categoryName} · Status: ${ticket.status}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
