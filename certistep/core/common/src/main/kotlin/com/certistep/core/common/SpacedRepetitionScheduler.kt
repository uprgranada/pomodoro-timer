package com.certistep.core.common

import com.certistep.core.model.ReviewRating
import com.certistep.core.model.ReviewState
import kotlin.math.roundToInt

/** Estado de repetición espaciada de un elemento, independiente de cómo se persista (regla 15). */
data class SpacedRepetitionState(
    val easeFactor: Double = 2.5,
    val intervalDays: Int = 0,
    val state: ReviewState = ReviewState.NEW
)

/**
 * Algoritmo tipo SM-2 simplificado (regla 15): prioriza errores recientes y conceptos con bajo
 * porcentaje de acierto sobre contenido nuevo, vía el intervalo más corto tras un fallo.
 */
object SpacedRepetitionScheduler {

    private const val MIN_EASE_FACTOR = 1.3
    private const val MASTERED_THRESHOLD_DAYS = 21

    fun next(current: SpacedRepetitionState, rating: ReviewRating): SpacedRepetitionState {
        val newInterval: Int
        val newEase: Double

        when (rating) {
            ReviewRating.HARD -> {
                newEase = (current.easeFactor - 0.2).coerceAtLeast(MIN_EASE_FACTOR)
                newInterval = 1
            }
            ReviewRating.NORMAL -> {
                newEase = current.easeFactor
                newInterval = when {
                    current.intervalDays <= 0 -> 1
                    current.intervalDays == 1 -> 6
                    else -> (current.intervalDays * current.easeFactor).roundToInt()
                }
            }
            ReviewRating.EASY -> {
                newEase = current.easeFactor + 0.15
                newInterval = when {
                    current.intervalDays <= 0 -> 4
                    else -> (current.intervalDays * newEase * 1.3).roundToInt()
                }
            }
        }

        val newState = when {
            rating == ReviewRating.HARD -> ReviewState.LEARNING
            newInterval >= MASTERED_THRESHOLD_DAYS -> ReviewState.MASTERED
            else -> ReviewState.REVIEW
        }

        return SpacedRepetitionState(easeFactor = newEase, intervalDays = newInterval, state = newState)
    }
}
