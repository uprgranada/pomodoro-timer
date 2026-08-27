package com.certistep.core.common

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StudyPlanGeneratorTest {

    @Test
    fun zeroOrNegativeDays_returnsEmptyPlan() {
        assertTrue(StudyPlanGenerator.generate(0, 60).isEmpty())
        assertTrue(StudyPlanGenerator.generate(-5, 60).isEmpty())
    }

    @Test
    fun veryFewDays_allGoToFinalPhase() {
        val plan = StudyPlanGenerator.generate(2, 60)
        assertEquals(2, plan.size)
        assertTrue(plan.all { it.phase == StudyPhase.ETAPA_FINAL })
    }

    @Test
    fun fullTwentyFourDayPlan_matchesGuideProportions() {
        val plan = StudyPlanGenerator.generate(24, 90)
        assertEquals(24, plan.size)
        assertEquals(10, plan.count { it.phase == StudyPhase.GRAMMAR_VOCABULARY })
        assertEquals(7, plan.count { it.phase == StudyPhase.ESTRUCTURA_EXAMEN })
        assertEquals(7, plan.count { it.phase == StudyPhase.ETAPA_FINAL })
    }

    @Test
    fun dayOffsetsAreSequentialFromZero() {
        val plan = StudyPlanGenerator.generate(24, 90)
        assertEquals((0 until 24).toList(), plan.map { it.dayOffset })
    }

    @Test
    fun everyPhaseGetsAtLeastOneDay_evenForShortPlans() {
        val plan = StudyPlanGenerator.generate(3, 60)
        assertEquals(3, plan.size)
        assertTrue(plan.any { it.phase == StudyPhase.GRAMMAR_VOCABULARY })
        assertTrue(plan.any { it.phase == StudyPhase.ESTRUCTURA_EXAMEN })
        assertTrue(plan.any { it.phase == StudyPhase.ETAPA_FINAL })
    }

    @Test
    fun dailyMinutesScaleTheActivityMinutes() {
        val fullDay = StudyPlanGenerator.generate(24, 90).first { it.phase == StudyPhase.GRAMMAR_VOCABULARY }
        val halfDay = StudyPlanGenerator.generate(24, 45).first { it.phase == StudyPhase.GRAMMAR_VOCABULARY }
        assertTrue(fullDay.activities.contains("45 min Grammar"))
        assertTrue(halfDay.activities.contains("20 min Grammar") || halfDay.activities.contains("25 min Grammar"))
    }
}
