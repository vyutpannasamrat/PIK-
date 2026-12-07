package com.pik.core.designsystem

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class PikMotionTest {

    @Test
    fun `PikMotion uses zero transitions when reduceMotion is enabled`() {
        assertEquals(EnterTransition.None, PikMotion.forwardEnter(reduceMotion = true))
        assertEquals(ExitTransition.None, PikMotion.forwardExit(reduceMotion = true))
        assertEquals(EnterTransition.None, PikMotion.popEnter(reduceMotion = true))
        assertEquals(ExitTransition.None, PikMotion.popExit(reduceMotion = true))
    }

    @Test
    fun `PikMotion uses animated transitions when reduceMotion is disabled`() {
        assertNotEquals(EnterTransition.None, PikMotion.forwardEnter(reduceMotion = false))
        assertNotEquals(ExitTransition.None, PikMotion.forwardExit(reduceMotion = false))
        assertNotEquals(EnterTransition.None, PikMotion.popEnter(reduceMotion = false))
        assertNotEquals(ExitTransition.None, PikMotion.popExit(reduceMotion = false))
    }
}
