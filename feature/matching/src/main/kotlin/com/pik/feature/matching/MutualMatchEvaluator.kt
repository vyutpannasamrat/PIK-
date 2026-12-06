package com.pik.feature.matching

import com.pik.domain.discovery.ConnectionMode

enum class MatchOutcome {
    PENDING_ONE_SIDED,
    MUTUAL_MATCH_CREATED,
}

/**
 * Enforces PIK-MAT-001: One-sided interest is never surfaced as a mutual connection.
 */
object MutualMatchEvaluator {
    fun evaluate(
        actorLikedTarget: Boolean,
        targetLikedActor: Boolean,
        mode: ConnectionMode,
        actor18Plus: Boolean,
        target18Plus: Boolean,
    ): MatchOutcome {
        if (!actor18Plus || !target18Plus) return MatchOutcome.PENDING_ONE_SIDED
        return if (actorLikedTarget && targetLikedActor) {
            MatchOutcome.MUTUAL_MATCH_CREATED
        } else {
            MatchOutcome.PENDING_ONE_SIDED
        }
    }
}
