package com.pik.feature.recommendations

import com.pik.domain.intelligence.PulseCandidate
import com.pik.domain.intelligence.PulseSurface
import org.junit.Assert.assertEquals
import org.junit.Test

class PikPulseRankerTest {
    @Test
    fun `enforces pre-rank safety and block filters before UCB ranking`() {
        val ranker = PikPulseRanker()
        val candidates = listOf(
            PulseCandidate("i1", "u1", 0.80, 10, "Shared music interest", true),
            PulseCandidate("i2", "uBlocked", 0.99, 1, "High score but blocked", true),
            PulseCandidate("i3", "u3", 0.95, 1, "Fails intent filter", false),
            PulseCandidate("i4", "u4", 0.78, 0, "Fresh local activity", true),
        )
        val ranked = ranker.rank(
            surface = PulseSurface.EXPLORE,
            candidates = candidates,
            blockedOwnerIds = setOf("uBlocked"),
            hiddenItemIds = emptySet(),
            totalImpressions = 100,
        )
        assertEquals(setOf("i1", "i4"), ranked.map { it.id }.toSet())
    }
}
