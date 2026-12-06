package com.pik.feature.safety

enum class ModerationStatus { OPEN, IN_REVIEW, DECIDED, APPEALED, APPEAL_RESOLVED }
enum class ModerationDecision { NO_ACTION, WARNING, TEMPORARY_RESTRICTION, SUSPENDED }

data class ModerationCase(
    val caseId: String,
    val status: ModerationStatus,
    val decision: ModerationDecision? = null,
    val humanReviewed: Boolean = false,
    val appealReason: String? = null,
)

/**
 * Enforces mandatory human review for consequential moderation decisions and formal appeals (AGENTS.md Section 7).
 */
object ModerationAppealStateMachine {

    fun applyDecision(
        case: ModerationCase,
        decision: ModerationDecision,
        isHumanReviewer: Boolean,
    ): ModerationCase {
        val isConsequential = decision == ModerationDecision.TEMPORARY_RESTRICTION || decision == ModerationDecision.SUSPENDED
        if (isConsequential && !isHumanReviewer) {
            return case.copy(status = ModerationStatus.IN_REVIEW, humanReviewed = false)
        }
        return case.copy(
            status = ModerationStatus.DECIDED,
            decision = decision,
            humanReviewed = isHumanReviewer,
        )
    }

    fun submitAppeal(case: ModerationCase, reason: String): ModerationCase {
        if (case.status != ModerationStatus.DECIDED || reason.isBlank()) return case
        return case.copy(status = ModerationStatus.APPEALED, appealReason = reason.trim())
    }
}
