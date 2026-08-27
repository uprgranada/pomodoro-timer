package com.certistep.core.common

import org.junit.Assert.assertEquals
import org.junit.Test

class LevelCalculatorTest {

    @Test
    fun zeroXp_isLevelOneBeginner() {
        val level = LevelCalculator.levelFor(0)
        assertEquals(1, level.number)
        assertEquals("Beginner", level.name)
    }

    @Test
    fun exactThreshold_movesToNextLevel() {
        assertEquals(2, LevelCalculator.levelFor(100).number)
        assertEquals(1, LevelCalculator.levelFor(99).number)
    }

    @Test
    fun veryHighXp_capsAtMaxLevel() {
        val level = LevelCalculator.levelFor(1_000_000)
        assertEquals(6, level.number)
        assertEquals("C Hunter", level.name)
        assertEquals(null, level.nextThreshold)
    }

    @Test
    fun progressPercent_computesFractionTowardNextLevel() {
        val level = LevelCalculator.levelFor(200) // Learner: 100-300
        assertEquals(50, level.progressPercent(200))
    }

    @Test
    fun progressPercent_isFullAtMaxLevel() {
        val level = LevelCalculator.levelFor(5000)
        assertEquals(100, level.progressPercent(5000))
    }
}
