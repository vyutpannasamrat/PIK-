package com.pik.domain.discovery

enum class ConnectionMode {
    FRIENDS,
    DATING,
    CASUAL,
}

data class DiscoveryCandidate(
    val userId: String,
    val displayName: String,
    val city: String,
    val profession: String?,
    val sharedInterests: List<String>,
    val ageVerified18Plus: Boolean,
    val friendsEnabled: Boolean,
    val datingEnabled: Boolean,
    val casualEnabled: Boolean,
    val distanceKm: Double? = null,
    val pulseScore: Double = 0.0,
    val explanation: String = "",
)

data class DiscoveryPreferences(
    val activeMode: ConnectionMode,
    val maxDistanceKm: Double? = null,
    val sameProfessionOnly: Boolean = false,
    val viewerProfession: String? = null,
    val viewerCity: String? = null,
    val locationOptIn: Boolean = false,
    val searchQuery: String = "",
)

data class ConnectionRequest(
    val id: String,
    val senderUserId: String,
    val targetUserId: String,
    val mode: ConnectionMode,
    val note: String,
    val status: String,
    val createdAt: String,
)

data class MutualConnection(
    val id: String,
    val userA: String,
    val userB: String,
    val mode: ConnectionMode,
    val status: String,
    val createdAt: String,
)

data class ConnectionRequestsBundle(
    val incoming: List<ConnectionRequest>,
    val outgoing: List<ConnectionRequest>,
)

interface DiscoveryRepository {
    suspend fun discoverCandidates(
        preferences: DiscoveryPreferences,
        candidates: List<DiscoveryCandidate>,
        blockedUserIds: Set<String>,
        datingConsentGranted: Boolean,
    ): Result<List<DiscoveryCandidate>>
}

interface MatchingRepository {
    suspend fun sendConnectionRequest(targetUserId: String, mode: ConnectionMode, note: String = ""): Result<String>
    suspend fun respondToRequest(requestId: String, accept: Boolean): Result<String>
    suspend fun cancelRequest(requestId: String): Result<Unit>
    suspend fun listRequests(): Result<ConnectionRequestsBundle>
    suspend fun listMatches(): Result<List<MutualConnection>>
}
