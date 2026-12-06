package com.pik.feature.connection

import com.pik.domain.connection.ConnectionRank
import com.pik.domain.connection.ConnectionState
import com.pik.domain.connection.ConnectionStatus

/**
 * Non-linear Connection Portal state machine (F-11 / PIK-CON-001 / AGENTS.md Section 6).
 * Enforces mutual consent, pauses external discovery when exclusive partner is confirmed,
 * and archives (never silently deletes) ended connections.
 */
object ConnectionRankStateMachine {

    fun applyMutualRankChange(
        current: ConnectionState,
        targetRank: ConnectionRank,
        bothConfirmed: Boolean,
        confirmExclusive: Boolean = false,
    ): ConnectionState {
        if (!bothConfirmed || current.status == ConnectionStatus.ARCHIVED_BREAKUP) return current
        val exclusive = confirmExclusive && targetRank.isExclusiveCandidate
        return current.copy(
            currentRank = targetRank,
            exclusiveConfirmed = exclusive,
            externalDiscoveryPaused = exclusive,
        )
    }

    fun endConnectionToBreakupArchive(current: ConnectionState): ConnectionState {
        return current.copy(
            status = ConnectionStatus.ARCHIVED_BREAKUP,
            exclusiveConfirmed = false,
            externalDiscoveryPaused = false,
        )
    }
}
