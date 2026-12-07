package com.pik.feature.calls

/**
 * WebRTC call signalling & TURN configuration contracts (F-10).
 * Real audio/video calling is deferred during college_pilot; no hardcoded TURN secrets in Android.
 */
data class IceServerConfig(
    val urls: List<String>,
    val username: String? = null,
    val credential: String? = null,
)

enum class CallState { IDLE, RINGING, CONNECTING, CONNECTED, RECONNECTING, ENDED }

interface TurnConfigProvider {
    suspend fun getIceServers(): List<IceServerConfig>
    fun isTurnConfigured(): Boolean
}

class DefaultDeferredTurnConfigProvider : TurnConfigProvider {
    override suspend fun getIceServers(): List<IceServerConfig> = emptyList()
    override fun isTurnConfigured(): Boolean = false
}

interface CallSignallingClient {
    suspend fun initiateCall(calleeUserId: String, videoEnabled: Boolean): Result<String>
    suspend fun sendIceCandidate(callId: String, sdpMid: String, sdpMLineIndex: Int, candidate: String): Result<Unit>
    suspend fun endCall(callId: String): Result<Unit>
}
