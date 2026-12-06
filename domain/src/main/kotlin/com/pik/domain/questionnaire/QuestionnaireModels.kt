package com.pik.domain.questionnaire

enum class QuestionAnswerType { SINGLE_CHOICE, MULTI_CHOICE, SCALE, FREE_TEXT }

data class QuestionItem(
    val id: String,
    val category: String,
    val promptText: String,
    val answerType: QuestionAnswerType,
    val options: List<String> = emptyList(),
    val isPrivateOnly: Boolean = true,
)

data class QuestionResponse(
    val questionId: String,
    val selectedValues: List<String> = emptyList(),
    val freeText: String? = null,
    val skipped: Boolean = false,
    val isPrivate: Boolean = true,
)

/**
 * Four strictly separate profile metrics (AGENTS.md Section 6).
 */
data class ProfileMetrics(
    val profileCompleteness: Double,
    val evidenceConfidence: Double,
    val preferenceStability: Double,
    val profileFreshness: Double,
)
