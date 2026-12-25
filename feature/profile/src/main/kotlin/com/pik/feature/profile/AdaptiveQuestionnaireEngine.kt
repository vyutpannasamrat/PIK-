package com.pik.feature.profile

import com.pik.domain.questionnaire.ProfileMetrics
import com.pik.domain.questionnaire.QuestionItem
import com.pik.domain.questionnaire.QuestionResponse

/**
 * Non-repeating adaptive questionnaire selector implementing MOD-0001:
 *   Q_i = alpha * I_i + beta * R_i + gamma * U_i - delta * F_i - lambda * S_i
 * Never repeats already-answered or skipped questions in the active session
 * and keeps the 4 profile metrics strictly separate.
 */
class AdaptiveQuestionnaireEngine(
    private val alpha: Double = 1.0,
    private val beta: Double = 0.8,
    private val gamma: Double = 0.6,
    private val delta: Double = 0.7,
    private val lambda: Double = 0.9,
) {

    fun scoreQuestion(item: QuestionItem): Double =
        (alpha * item.informationValue) +
            (beta * item.relevance) +
            (gamma * item.uncertaintyGain) -
            (delta * item.fatigueCost) -
            (lambda * item.sensitivityCost)

    fun selectNextQuestion(
        questionBank: List<QuestionItem>,
        history: List<QuestionResponse>,
        preferredCategory: String? = null,
    ): QuestionItem? {
        val seenIds = history.mapTo(HashSet()) { it.questionId }
        val unseen = questionBank.filterNot { it.id in seenIds }
        if (unseen.isEmpty()) return null

        val pool = if (preferredCategory != null) {
            unseen.filter { it.category == preferredCategory }.ifEmpty { unseen }
        } else {
            unseen
        }
        return pool.maxByOrNull { scoreQuestion(it) }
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
