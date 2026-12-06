package com.pik.domain.connection

/**
 * 18 non-linear Connection Portal ranks (AGENTS.md Section 6).
 */
enum class ConnectionRank(val materialTier: MaterialMetaphor, val isExclusiveCandidate: Boolean = false) {
    RANDOMS(MaterialMetaphor.LOOSE_BRICKS),
    STRANGER(MaterialMetaphor.LOOSE_BRICKS),
    PIK(MaterialMetaphor.LOOSE_BRICKS),
    HI(MaterialMetaphor.LOOSE_BRICKS),
    HELLO(MaterialMetaphor.LOOSE_BRICKS),
    FRIEND(MaterialMetaphor.CEMENT),
    CLOSE_FRIEND(MaterialMetaphor.CEMENT),
    BEST_FRIEND(MaterialMetaphor.IRON),
    CRUSH(MaterialMetaphor.THREADS),
    DATE(MaterialMetaphor.THREADS),
    PARTNER(MaterialMetaphor.BRIDGE, isExclusiveCandidate = true),
    LOVE(MaterialMetaphor.BRIDGE, isExclusiveCandidate = true),
    TRUE_LOVE(MaterialMetaphor.BRIDGE, isExclusiveCandidate = true),
    PREMA(MaterialMetaphor.LIVING_MONUMENT, isExclusiveCandidate = true),
    ISHQ(MaterialMetaphor.LIVING_MONUMENT, isExclusiveCandidate = true),
    KADAL(MaterialMetaphor.LIVING_MONUMENT, isExclusiveCandidate = true),
    PARTNER_FOR_LIFE(MaterialMetaphor.LIVING_MONUMENT, isExclusiveCandidate = true),
    READY_TO_SETTLE(MaterialMetaphor.LIVING_MONUMENT, isExclusiveCandidate = true),
}

enum class MaterialMetaphor {
    LOOSE_BRICKS,
    CEMENT,
    IRON,
    THREADS,
    BRIDGE,
    LIVING_MONUMENT,
}

enum class ConnectionStatus {
    ACTIVE,
    PAUSED,
    ARCHIVED_BREAKUP,
}

data class ConnectionState(
    val connectionId: String,
    val currentRank: ConnectionRank,
    val status: ConnectionStatus,
    val exclusiveConfirmed: Boolean,
    val externalDiscoveryPaused: Boolean,
)
