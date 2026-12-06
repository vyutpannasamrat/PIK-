package com.pik.feature.safety

import com.pik.domain.safety.ConsentPreference
import com.pik.domain.safety.ConsentScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Manages user-controlled Consent Centre preferences and active block set (PIK-SAF-001 / PIK-PRV-001).
 */
class SafetyConsentStateHolder {
    private val _blockedIds = MutableStateFlow<Set<String>>(emptySet())
    val blockedIds: StateFlow<Set<String>> = _blockedIds.asStateFlow()

    private val _consents = MutableStateFlow(
        mapOf(
            ConsentScope.LOCATION_SHARING to ConsentPreference(ConsentScope.LOCATION_SHARING, false, "v1.0"),
            ConsentScope.AI_CONVERSATION_ASSIST to ConsentPreference(ConsentScope.AI_CONVERSATION_ASSIST, false, "v1.0"),
            ConsentScope.DISCOVERY_DATING to ConsentPreference(ConsentScope.DISCOVERY_DATING, false, "v1.0"),
            ConsentScope.ANALYTICS_INSIGHTS to ConsentPreference(ConsentScope.ANALYTICS_INSIGHTS, false, "v1.0"),
        ),
    )
    val consents: StateFlow<Map<ConsentScope, ConsentPreference>> = _consents.asStateFlow()

    fun blockUser(userId: String) {
        _blockedIds.value = _blockedIds.value + userId
    }

    fun unblockUser(userId: String) {
        _blockedIds.value = _blockedIds.value - userId
    }

    fun setConsent(scope: ConsentScope, granted: Boolean) {
        val current = _consents.value.toMutableMap()
        current[scope] = ConsentPreference(scope, granted, "v1.0")
        _consents.value = current
    }
}
