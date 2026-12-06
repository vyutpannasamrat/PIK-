package com.pik.domain.safety

enum class ConsentScope {
    LOCATION_SHARING,
    AI_CONVERSATION_ASSIST,
    DISCOVERY_DATING,
    ANALYTICS_INSIGHTS,
}

data class ConsentPreference(
    val scope: ConsentScope,
    val granted: Boolean,
    val policyVersion: String,
)

enum class ReportCategory {
    HARASSMENT,
    SCAM_OR_IMPERSONATION,
    UNDERAGE_SUSPECTED,
    UNSOLICITED_EXPLICIT_CONTENT,
    SPAM,
    OTHER,
}

data class SafetyReportRequest(
    val targetUserId: String?,
    val targetMessageId: String?,
    val category: ReportCategory,
    val notes: String,
)
