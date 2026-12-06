package com.pik.feature.matching

import com.pik.domain.discovery.ConnectionMode
import org.junit.Assert.assertEquals
import org.junit.Test

class MutualMatchEvaluatorTest {
    @Test
    fun `one-sided like never produces a mutual match`() {
        val outcome = MutualMatchEvaluator.evaluate(
            actorLikedTarget = true,
            targetLikedActor = false,
            mode = ConnectionMode.DATING,
            actor18Plus = true,
            target18Plus = true,
        )
        assertEquals(MatchOutcome.PENDING_ONE_SIDED, outcome)
    }

    @Test
    fun `mutual like between 18+ adults creates match`() {
        val outcome = MutualMatchEvaluator.evaluate(
            actorLikedTarget = true,
            targetLikedActor = true,
            mode = ConnectionMode.FRIENDS,
            actor18Plus = true,
            target18Plus = true,
        )
        assertEquals(MatchOutcome.MUTUAL_MATCH_CREATED, outcome)
    }
}
