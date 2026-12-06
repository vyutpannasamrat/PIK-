package com.pik.feature.recommendations

import com.pik.domain.commitments.CelebrationExperience
import org.junit.Assert.assertEquals
import org.junit.Test

class CelebrationCulturalFilterTest {
    @Test
    fun `excludes community-restricted rituals from open public discovery by default`() {
        val items = listOf(
            CelebrationExperience("c1", "Holi Colour Festival", true, false, "2026-03-04", false),
            CelebrationExperience("c2", "Private Temple Ritual", false, true, "2026-03-10", true),
        )
        val publicOnly = CelebrationCulturalFilter.filterForPublicDiscovery(items)
        assertEquals(listOf("c1"), publicOnly.map { it.id })
    }
}
