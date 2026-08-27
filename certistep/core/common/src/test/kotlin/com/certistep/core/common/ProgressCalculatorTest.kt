package com.certistep.core.common

import org.junit.Assert.assertEquals
import org.junit.Test

class ProgressCalculatorTest {

    @Test
    fun firstCorrectAnswer_yields100PercentMastery() {
        val result = ProgressCalculator.applyAnswer(ProgressState(), wasCorrect = true)
        assertEquals(1, result.questionsAnswered)
        assertEquals(1, result.correctAnswers)
        assertEquals(100, result.masteryPercent)
    }

    @Test
    fun firstWrongAnswer_yields0PercentMastery() {
        val result = ProgressCalculator.applyAnswer(ProgressState(), wasCorrect = false)
        assertEquals(1, result.questionsAnswered)
        assertEquals(0, result.correctAnswers)
        assertEquals(0, result.masteryPercent)
    }

    @Test
    fun mixedAnswers_computeCorrectPercentage() {
        var state = ProgressState()
        state = ProgressCalculator.applyAnswer(state, wasCorrect = true)
        state = ProgressCalculator.applyAnswer(state, wasCorrect = true)
        state = ProgressCalculator.applyAnswer(state, wasCorrect = false)
        state = ProgressCalculator.applyAnswer(state, wasCorrect = true)

        assertEquals(4, state.questionsAnswered)
        assertEquals(3, state.correctAnswers)
        assertEquals(75, state.masteryPercent)
    }
}
