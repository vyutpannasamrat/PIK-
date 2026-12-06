package com.pik.feature.recommendations

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pik.domain.commitments.CelebrationExperience

@Composable
fun ExploreScreen(
    celebrations: List<CelebrationExperience> = listOf(
        CelebrationExperience("c1", "Holi Colour & Music Walk", true, false, "Spring · Public Cultural", true),
        CelebrationExperience("c2", "Bengaluru Indie Food Trail", true, false, "This Weekend · ₹450 avg", false),
    ),
    modifier: Modifier = Modifier,
) {
    val publicItems = CelebrationCulturalFilter.filterForPublicDiscovery(celebrations)

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item {
            Text("Explore & Celebrations", style = MaterialTheme.typography.headlineSmall)
            Text(
                "Discover food, films, Date Roulette & open cultural celebrations (zero belief inference).",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
        items(publicItems, key = { it.id }) { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(item.title, style = MaterialTheme.typography.titleMedium)
                    Text(
                        if (item.isPredictedDate) "${item.localDateLabel} (Predicted)" else item.localDateLabel,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }
        }
    }
}
