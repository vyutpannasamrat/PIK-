package com.pik.feature.recommendations

import com.pik.domain.commitments.CelebrationExperience

/**
 * Cultural Respect filter for Pik Celebrations & Experiences (Module Y / AGENTS.md Section 2).
 * Separates open public cultural celebrations from community-restricted rituals;
 * never infers religion, caste, or ethnicity from festival participation.
 */
object CelebrationCulturalFilter {
    fun filterForPublicDiscovery(
        experiences: List<CelebrationExperience>,
        includeCommunityRestricted: Boolean = false,
    ): List<CelebrationExperience> {
        return experiences.filter { exp ->
            exp.isOpenPublicEvent || (includeCommunityRestricted && exp.isCommunityRestrictedRitual)
        }
    }
}
