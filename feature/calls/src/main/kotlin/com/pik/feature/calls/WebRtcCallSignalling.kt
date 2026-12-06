package com.pik.feature.calls

/**
 * WebRTC call signalling contract (F-10).
 * Production STUN/TURN/SFU credentials are BLOCKED until infrastructure keys are provisioned (AGENTS.md).
 */
data class IceServerConfig(
    val urls: List<String>,
    val username: String? = null,
    val credential: String? = null,
)

enum class CallState { IDLE, RINGING, CONNECTING, CONNECTED, RECONNECTING, ENDED }

interface CallSignallingClient {
    suspend fun initiateCall(calleeUserId: String, videoEnabled: Boolean): Result<String>
    suspend fun sendIceCandidate(callId: String, sdpMid: String, sdpMLineIndex: Int, candidate: String): Result<Unit>
    suspend fun endCall(callId: String): Result<Unit>
}
