package com.pik.feature.connection

import com.pik.domain.connection.ConnectionRank
import com.pik.domain.connection.ConnectionState
import com.pik.domain.connection.ConnectionStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ConnectionRankStateMachineTest {
    @Test
    fun `unilateral rank change is ignored and exclusive partner pauses discovery`() {
        val initial = ConnectionState("c1", ConnectionRank.FRIEND, ConnectionStatus.ACTIVE, false, false)

        val unilateral = ConnectionRankStateMachine.applyMutualRankChange(initial, ConnectionRank.PARTNER, bothConfirmed = false)
        assertEquals(ConnectionRank.FRIEND, unilateral.currentRank)

        val mutual = ConnectionRankStateMachine.applyMutualRankChange(
            initial,
            ConnectionRank.PARTNER,
            bothConfirmed = true,
            confirmExclusive = true,
        )
        assertEquals(ConnectionRank.PARTNER, mutual.currentRank)
        assertTrue(mutual.externalDiscoveryPaused)

        val archived = ConnectionRankStateMachine.endConnectionToBreakupArchive(mutual)
        assertEquals(ConnectionStatus.ARCHIVED_BREAKUP, archived.status)
        assertFalse(archived.externalDiscoveryPaused)
    }
}
