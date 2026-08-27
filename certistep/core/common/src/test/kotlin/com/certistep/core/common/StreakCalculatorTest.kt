package com.certistep.core.common

import org.junit.Assert.assertEquals
import org.junit.Test

class StreakCalculatorTest {

    @Test
    fun firstEverStudyDay_startsStreakAtOne() {
        val result = StreakCalculator.recordStudyDay(lastStudyEpochDay = null, currentStreak = 0, todayEpochDay = 100L)
        assertEquals(100L, result.lastStudyEpochDay)
        assertEquals(1, result.streakDays)
    }

    @Test
    fun consecutiveDay_incrementsStreak() {
        val result = StreakCalculator.recordStudyDay(lastStudyEpochDay = 99L, currentStreak = 5, todayEpochDay = 100L)
        assertEquals(6, result.streakDays)
    }

    @Test
    fun sameDayTwice_doesNotDoubleCount() {
        val result = StreakCalculator.recordStudyDay(lastStudyEpochDay = 100L, currentStreak = 5, todayEpochDay = 100L)
        assertEquals(5, result.streakDays)
    }

    @Test
    fun gapOfMoreThanOneDay_resetsStreakToOne() {
        val result = StreakCalculator.recordStudyDay(lastStudyEpochDay = 90L, currentStreak = 12, todayEpochDay = 100L)
        assertEquals(1, result.streakDays)
    }
}
