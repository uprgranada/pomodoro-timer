package com.certistep.core.common

/** Estado agregado de progreso para una skill/tema (espejo ligero de `ProgressEntity`, sin Room). */
data class ProgressState(
    val questionsAnswered: Int = 0,
    val correctAnswers: Int = 0,
    val masteryPercent: Int = 0
)

/** Calcula el nuevo estado de dominio tras responder una pregunta (regla 19/59). Pura y testeable. */
object ProgressCalculator {

    fun applyAnswer(current: ProgressState, wasCorrect: Boolean): ProgressState {
        val questionsAnswered = current.questionsAnswered + 1
        val correctAnswers = current.correctAnswers + if (wasCorrect) 1 else 0
        val masteryPercent = (correctAnswers * 100) / questionsAnswered
        return ProgressState(questionsAnswered, correctAnswers, masteryPercent)
    }
}
