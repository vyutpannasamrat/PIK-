package com.pik.domain.safety

enum class ConsentScope {
    LOCATION_SHARING,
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

data class ModerationCase(
    val id: String,
    val targetUserId: String,
    val category: String,
    val status: String,
    val decision: String? = null,
    val createdAt: String,
)

interface SafetyRepository {
    suspend fun blockUser(targetUserId: String): Result<List<String>>
    suspend fun unblockUser(targetUserId: String): Result<List<String>>
    suspend fun listBlockedUsers(): Result<List<String>>
    suspend fun submitReport(request: SafetyReportRequest): Result<ModerationCase>
    suspend fun submitAppeal(caseId: String, reason: String): Result<Unit>
}
