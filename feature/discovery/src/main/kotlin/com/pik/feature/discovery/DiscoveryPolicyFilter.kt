package com.pik.feature.discovery

import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.DiscoveryCandidate
import com.pik.domain.discovery.DiscoveryPreferences

/**
 * Hard safety and intent-isolation filter (F-07 / PIK-DIS-001 / AGENTS.md Section 6).
 * Missing data (e.g., null distance) is NOT treated as incompatibility.
 */
class DiscoveryPolicyFilter {

    fun filterEligibleCandidates(
        candidates: List<DiscoveryCandidate>,
        blockedUserIds: Set<String>,
        preferences: DiscoveryPreferences,
    ): List<DiscoveryCandidate> {
        return candidates.filter { candidate ->
            if (candidate.userId in blockedUserIds) return@filter false
            if (!candidate.ageVerified18Plus) return@filter false

            val modeMatches = when (preferences.activeMode) {
                ConnectionMode.FRIENDS -> candidate.friendsEnabled
                ConnectionMode.DATING -> candidate.datingEnabled
                ConnectionMode.CASUAL -> candidate.casualEnabled
            }
            if (!modeMatches) return@filter false

            val maxKm = preferences.maxDistanceKm
            val distKm = candidate.distanceKm
            if (maxKm != null && distKm != null && distKm > maxKm) {
                return@filter false
            }

            if (preferences.sameProfessionOnly && preferences.viewerProfession != null) {
                if (!candidate.profession.equals(preferences.viewerProfession, ignoreCase = true)) {
                    return@filter false
                }
            }

            true
        }
    }
}
