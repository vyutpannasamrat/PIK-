package com.pik.feature.support

enum class SupportCategory(val slug: String, val displayName: String, val isSafetyUrgent: Boolean = false) {
    ACCOUNT_LOGIN("account-login", "Account and Login"),
    PROFILE_VERIFICATION("profile-verification", "Profile and Verification"),
    DISCOVERY_MODES("discovery-modes", "Friends, Dating and Casual Discovery"),
    MATCHING_CONNECTIONS("matching-connections", "Matching and Connections"),
    CHAT_MESSAGING("chat-messaging", "Chat and Messaging"),
    VOICE_VIDEO_CALLS("voice-video-calls", "Voice and Video Calls"),
    POSTS_STORIES_MEDIA("posts-stories-media", "Posts, Stories and Media"),
    PAYMENTS_SUBSCRIPTIONS("payments-subscriptions", "Payments and Subscriptions"),
    DUO_WALLET_EXPENSES("duo-wallet-expenses", "DUO WALLET and Shared Expenses"),
    PRIVACY_DATA_REQUESTS("privacy-data-requests", "Privacy and Data Requests"),
    SECURITY_SUSPICIOUS_ACTIVITY("security-suspicious-activity", "Security and Suspicious Activity", isSafetyUrgent = true),
    HARASSMENT_ABUSE_REPORTS("harassment-abuse-reports", "Harassment, Abuse and User Reports", isSafetyUrgent = true),
    TECHNICAL_PROBLEMS("technical-problems", "Technical Problems"),
    BUGS_FEATURE_ISSUES("bugs-feature-issues", "Bugs and Feature Issues"),
    OTHER("other", "Other"),
}

enum class SupportTicketStatus {
    SUBMITTED,
    OPEN,
    ASSIGNED,
    IN_PROGRESS,
    WAITING_FOR_USER,
    RESOLVED,
    CLOSED,
    REOPENED,
    ESCALATED,
}

data class HelpArticleSummary(
    val slug: String,
    val title: String,
    val summary: String,
    val category: SupportCategory,
)

data class SupportTicketSummary(
    val ticketId: String,
    val ticketNumber: String,
    val category: SupportCategory,
    val subject: String,
    val status: SupportTicketStatus,
    val assignedHumanAgentName: String?,
)
