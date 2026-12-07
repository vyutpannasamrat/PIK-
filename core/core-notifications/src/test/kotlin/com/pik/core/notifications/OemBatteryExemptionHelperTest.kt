package com.pik.core.notifications

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OemBatteryExemptionHelperTest {

    @Test
    fun `detects aggressive Indian-market OEM manufacturers`() {
        assertTrue(OemBatteryExemptionHelper.isAggressiveOem("Xiaomi"))
        assertTrue(OemBatteryExemptionHelper.isAggressiveOem("realme"))
        assertTrue(OemBatteryExemptionHelper.isAggressiveOem("OnePlus"))
        assertTrue(OemBatteryExemptionHelper.isAggressiveOem("vivo"))
        assertFalse(OemBatteryExemptionHelper.isAggressiveOem("Google"))
    }
}
