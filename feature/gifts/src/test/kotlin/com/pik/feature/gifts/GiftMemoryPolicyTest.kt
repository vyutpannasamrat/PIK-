package com.pik.feature.gifts

import org.junit.Assert.assertFalse
import org.junit.Test

class GiftMemoryPolicyTest {
    @Test
    fun `gift memory never counts toward financial debt`() {
        val gift = GiftMemoryPolicy.createGiftMemory("g1", "u1", "u2", "Handwritten note")
        assertFalse(gift.countsTowardDebt)
    }
}
