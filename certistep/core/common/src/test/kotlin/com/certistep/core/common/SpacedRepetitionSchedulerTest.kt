package com.certistep.core.common

import com.certistep.core.model.ReviewRating
import com.certistep.core.model.ReviewState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SpacedRepetitionSchedulerTest {

    @Test
    fun newItem_normalRating_getsOneDayInterval() {
        val result = SpacedRepetitionScheduler.next(SpacedRepetitionState(), ReviewRating.NORMAL)
        assertEquals(1, result.intervalDays)
        assertEquals(ReviewState.REVIEW, result.state)
    }

    @Test
    fun secondNormalRating_getsSixDayInterval() {
        val afterFirst = SpacedRepetitionState(easeFactor = 2.5, intervalDays = 1, state = ReviewState.REVIEW)
        val result = SpacedRepetitionScheduler.next(afterFirst, ReviewRating.NORMAL)
        assertEquals(6, result.intervalDays)
    }

    @Test
    fun hardRating_resetsToOneDayAndLowersEase() {
        val established = SpacedRepetitionState(easeFactor = 2.5, intervalDays = 20, state = ReviewState.REVIEW)
        val result = SpacedRepetitionScheduler.next(established, ReviewRating.HARD)
        assertEquals(1, result.intervalDays)
        assertEquals(ReviewState.LEARNING, result.state)
        assertTrue(result.easeFactor < established.easeFactor)
    }

    @Test
    fun hardRating_easeFactorNeverGoesBelowMinimum() {
        val lowEase = SpacedRepetitionState(easeFactor = 1.35, intervalDays = 5, state = ReviewState.REVIEW)
        val result = SpacedRepetitionScheduler.next(lowEase, ReviewRating.HARD)
        assertTrue(result.easeFactor >= 1.3)
    }

    @Test
    fun easyRating_growsIntervalFasterThanNormal() {
        val established = SpacedRepetitionState(easeFactor = 2.5, intervalDays = 6, state = ReviewState.REVIEW)
        val normalResult = SpacedRepetitionScheduler.next(established, ReviewRating.NORMAL)
        val easyResult = SpacedRepetitionScheduler.next(established, ReviewRating.EASY)
        assertTrue(easyResult.intervalDays > normalResult.intervalDays)
    }

    @Test
    fun longInterval_transitionsToMastered() {
        val established = SpacedRepetitionState(easeFactor = 2.5, intervalDays = 15, state = ReviewState.REVIEW)
        val result = SpacedRepetitionScheduler.next(established, ReviewRating.NORMAL)
        assertTrue(result.intervalDays >= 21)
        assertEquals(ReviewState.MASTERED, result.state)
    }
}
