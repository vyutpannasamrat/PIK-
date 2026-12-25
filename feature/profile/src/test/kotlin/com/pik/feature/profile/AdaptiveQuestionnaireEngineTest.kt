package com.pik.feature.profile

import com.pik.domain.questionnaire.QuestionAnswerType
import com.pik.domain.questionnaire.QuestionItem
import com.pik.domain.questionnaire.QuestionResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AdaptiveQuestionnaireEngineTest {
    private val engine = AdaptiveQuestionnaireEngine()
    private val bank = listOf(
        QuestionItem("q1", "Values", "What matters most in friendship?", QuestionAnswerType.SINGLE_CHOICE),
        QuestionItem("q2", "Lifestyle", "Morning or night person?", QuestionAnswerType.SINGLE_CHOICE),
    )

    @Test
    fun `selectNextQuestion never repeats answered or skipped questions`() {
        val history = listOf(QuestionResponse(questionId = "q1", skipped = true))
        val next = engine.selectNextQuestion(bank, history)
        assertEquals("q2", next?.id)

        val done = engine.selectNextQuestion(bank, history + QuestionResponse(questionId = "q2", selectedValues = listOf("Night")))
        assertNull(done)
    }

    @Test
    fun `MOD-0001 prefers high-information low-sensitivity questions over high-fatigue sensitive ones`() {
        val scoredBank = listOf(
            QuestionItem(
                id = "high-stress",
                category = "Values",
                promptText = "Deep sensitive question",
                answerType = QuestionAnswerType.FREE_TEXT,
                informationValue = 0.6,
                fatigueCost = 0.9,
                sensitivityCost = 0.9,
            ),
            QuestionItem(
                id = "balanced",
                category = "Values",
                promptText = "Light values question",
                answerType = QuestionAnswerType.SINGLE_CHOICE,
                informationValue = 0.9,
                relevance = 0.8,
                uncertaintyGain = 0.7,
                fatigueCost = 0.1,
                sensitivityCost = 0.1,
            ),
        )
        assertEquals("balanced", engine.selectNextQuestion(scoredBank, emptyList())?.id)
    }
}
