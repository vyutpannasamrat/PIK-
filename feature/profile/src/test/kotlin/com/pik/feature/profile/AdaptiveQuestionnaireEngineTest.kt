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
}
