package com.pik.data.discovery

import com.pik.core.network.CancelMatchRequestDto
import com.pik.core.network.ConnectionRequestDto
import com.pik.core.network.DiscoveryCandidateDto
import com.pik.core.network.DiscoveryRequestDto
import com.pik.core.network.PikApiService
import com.pik.core.network.RespondMatchRequestDto
import com.pik.core.network.SendMatchRequestDto
import com.pik.domain.discovery.ConnectionMode
import com.pik.domain.discovery.ConnectionRequest
import com.pik.domain.discovery.ConnectionRequestsBundle
import com.pik.domain.discovery.DiscoveryCandidate
import com.pik.domain.discovery.DiscoveryPreferences
import com.pik.domain.discovery.DiscoveryRepository
import com.pik.domain.discovery.MatchingRepository
import com.pik.domain.discovery.MutualConnection
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultDiscoveryRepository @Inject constructor(
    private val apiService: PikApiService,
) : DiscoveryRepository {

    override suspend fun discoverCandidates(
        preferences: DiscoveryPreferences,
        candidates: List<DiscoveryCandidate>,
        blockedUserIds: Set<String>,
        datingConsentGranted: Boolean,
    ): Result<List<DiscoveryCandidate>> = runCatching {
        val dto = apiService.queryDiscovery(
            mode = preferences.activeMode.name,
            request = DiscoveryRequestDto(
                candidates = candidates.map { c ->
                    DiscoveryCandidateDto(
                        userId = c.userId,
                        displayName = c.displayName,
                        city = c.city,
                        profession = c.profession,
                        sharedInterests = c.sharedInterests,
                        ageEligible18Plus = c.ageVerified18Plus,
                        friendsEnabled = c.friendsEnabled,
                        datingEnabled = c.datingEnabled,
                        casualEnabled = c.casualEnabled,
                        distanceKm = c.distanceKm,
                    )
                },
                blockedUserIds = blockedUserIds.toList(),
                consents = mapOf("DISCOVERY_DATING" to datingConsentGranted),
                locationOptIn = preferences.locationOptIn,
                maxDistanceKm = preferences.maxDistanceKm,
                sameProfessionOnly = preferences.sameProfessionOnly,
                viewerProfession = preferences.viewerProfession,
                viewerCity = preferences.viewerCity,
                searchQuery = preferences.searchQuery,
            ),
        ).data

        dto.candidates.map { c ->
            DiscoveryCandidate(
                userId = c.userId,
                displayName = c.displayName,
                city = c.city,
                profession = c.profession,
                sharedInterests = c.sharedInterests,
                ageVerified18Plus = c.ageEligible18Plus,
                friendsEnabled = c.friendsEnabled,
                datingEnabled = c.datingEnabled,
                casualEnabled = c.casualEnabled,
                distanceKm = c.distanceKm,
                pulseScore = c.pulseScore,
                explanation = c.explanation,
            )
        }
    }
}

@Singleton
class DefaultMatchingRepository @Inject constructor(
    private val apiService: PikApiService,
) : MatchingRepository {

    override suspend fun sendConnectionRequest(
        targetUserId: String,
        mode: ConnectionMode,
        note: String,
    ): Result<String> = runCatching {
        apiService.sendConnectionRequest(SendMatchRequestDto(targetUserId, mode.name, note)).data.outcome
    }

    override suspend fun respondToRequest(requestId: String, accept: Boolean): Result<String> = runCatching {
        apiService.respondConnectionRequest(
            RespondMatchRequestDto(requestId, if (accept) "ACCEPT" else "REJECT"),
        ).data.outcome
    }

    override suspend fun cancelRequest(requestId: String): Result<Unit> = runCatching {
        apiService.cancelConnectionRequest(CancelMatchRequestDto(requestId))
    }

    override suspend fun listRequests(): Result<ConnectionRequestsBundle> = runCatching {
        val dto = apiService.listConnectionRequests().data
        ConnectionRequestsBundle(
            incoming = dto.incoming.map { it.toDomain() },
            outgoing = dto.outgoing.map { it.toDomain() },
        )
    }

    override suspend fun listMatches(): Result<List<MutualConnection>> = runCatching {
        apiService.listMatches().data.matches.map { m ->
            MutualConnection(
                id = m.id,
                userA = m.userA,
                userB = m.userB,
                mode = ConnectionMode.entries.firstOrNull { it.name == m.mode } ?: ConnectionMode.FRIENDS,
                status = m.status,
                createdAt = m.createdAt,
            )
        }
    }

    private fun ConnectionRequestDto.toDomain(): ConnectionRequest = ConnectionRequest(
        id = id,
        senderUserId = senderUserId,
        targetUserId = targetUserId,
        mode = ConnectionMode.entries.firstOrNull { it.name == mode } ?: ConnectionMode.FRIENDS,
        note = note,
        status = status,
        createdAt = createdAt,
    )
}
