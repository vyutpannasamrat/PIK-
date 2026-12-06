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
)

data class DiscoveryPreferences(
    val activeMode: ConnectionMode,
    val maxDistanceKm: Double? = null,
    val sameProfessionOnly: Boolean = false,
    val viewerProfession: String? = null,
)
