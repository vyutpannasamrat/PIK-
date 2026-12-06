package com.pik.feature.recommendations

import com.pik.domain.intelligence.PulseCandidate
import com.pik.domain.intelligence.PulseSurface
import com.pik.domain.intelligence.RankedPulseItem
import kotlin.math.ln
import kotlin.math.sqrt

/**
 * Pik Pulse unified ranker (F-21 / PIK-REC-001 / ADR-013).
 * Hard safety, block, and intent filters ALWAYS execute before ranking & UCB exploration.
 */
class PikPulseRanker {

    fun rank(
        @Suppress("UNUSED_PARAMETER") surface: PulseSurface,
        candidates: List<PulseCandidate>,
        blockedOwnerIds: Set<String>,
        hiddenItemIds: Set<String>,
        totalImpressions: Int,
        explorationWeight: Double = 0.25,
    ): List<RankedPulseItem> {
        val safeTotal = totalImpressions.coerceAtLeast(1).toDouble()
        return candidates
            .asSequence()
            .filter { it.passesSafetyAndIntentFilter }
            .filterNot { it.authorOrOwnerId in blockedOwnerIds }
            .filterNot { it.id in hiddenItemIds }
            .map { item ->
                val ucbBonus = explorationWeight * sqrt(ln(safeTotal + 1.0) / (item.impressionCount + 1.0))
                RankedPulseItem(
                    id = item.id,
                    finalScore = item.baseRelevance + ucbBonus,
                    whyThis = item.reasonLabel,
                )
            }
            .sortedByDescending { it.finalScore }
            .toList()
    }
}
