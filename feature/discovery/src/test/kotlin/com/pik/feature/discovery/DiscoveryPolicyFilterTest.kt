package com.pik.feature.discovery

import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.DiscoveryCandidate
import com.pik.domain.discovery.DiscoveryPreferences
import org.junit.Assert.assertEquals
import org.junit.Test

class DiscoveryPolicyFilterTest {
    private val filter = DiscoveryPolicyFilter()

    @Test
    fun `enforces 18+, blocks, mode isolation, and treats missing distance as compatible`() {
        val candidates = listOf(
            DiscoveryCandidate("u1", "Asha", "Bengaluru", "Designer", listOf("Music"), true, true, false, false, null),
            DiscoveryCandidate("u2", "Blocked", "Bengaluru", "Engineer", listOf("Music"), true, true, true, true, 2.0),
            DiscoveryCandidate("u3", "Underage", "Bengaluru", null, emptyList(), false, true, true, false, 1.0),
            DiscoveryCandidate("u4", "DatingOnly", "Bengaluru", "Doctor", listOf("Film"), true, false, true, false, 5.0),
        )
        val result = filter.filterEligibleCandidates(
            candidates = candidates,
            blockedUserIds = setOf("u2"),
            preferences = DiscoveryPreferences(activeMode = ConnectionMode.FRIENDS, maxDistanceKm = 10.0),
        )
        assertEquals(listOf("u1"), result.map { it.userId })
    }
}
