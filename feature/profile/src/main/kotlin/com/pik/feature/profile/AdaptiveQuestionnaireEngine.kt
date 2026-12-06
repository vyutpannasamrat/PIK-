package com.pik.feature.profile

import com.pik.domain.questionnaire.ProfileMetrics
import com.pik.domain.questionnaire.QuestionItem
import com.pik.domain.questionnaire.QuestionResponse

/**
 * Non-repeating adaptive questionnaire selector (F-06 / PIK-QST-001).
 * Never repeats already-answered or skipped questions in the active session
 * and keeps the 4 profile metrics strictly separate.
 */
class AdaptiveQuestionnaireEngine {

    fun selectNextQuestion(
        questionBank: List<QuestionItem>,
        history: List<QuestionResponse>,
        preferredCategory: String? = null,
    ): QuestionItem? {
        val seenIds = history.mapTo(HashSet()) { it.questionId }
        val unseen = questionBank.filterNot { it.id in seenIds }
        if (unseen.isEmpty()) return null

        return if (preferredCategory != null) {
            unseen.firstOrNull { it.category == preferredCategory } ?: unseen.first()
        } else {
            unseen.first()
        }
    }

    fun computeMetrics(
        totalQuestions: Int,
        history: List<QuestionResponse>,
        preferenceChangesCount: Int,
        daysSinceLastUpdate: Int,
    ): ProfileMetrics {
        if (totalQuestions <= 0) return ProfileMetrics(0.0, 0.0, 0.0, 0.0)
        val answeredCount = history.count { !it.skipped }
        val completeness = (answeredCount.toDouble() / totalQuestions).coerceIn(0.0, 1.0)
        val confidence = (answeredCount.toDouble() / (totalQuestions * 0.6).coerceAtLeast(1.0)).coerceIn(0.0, 1.0)
        val stability = if (answeredCount == 0) 0.0 else (1.0 - (preferenceChangesCount.toDouble() / answeredCount)).coerceIn(0.0, 1.0)
        val freshness = (1.0 - (daysSinceLastUpdate / 90.0)).coerceIn(0.0, 1.0)
        return ProfileMetrics(completeness, confidence, stability, freshness)
    }
}
