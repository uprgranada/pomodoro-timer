package com.certistep.core.common

import kotlin.math.max
import kotlin.math.roundToInt

/** Nombre de fase, tal como las llama la Complete APTIS Guide (regla 25). */
object StudyPhase {
    const val PREPARATIVOS = "Preparativos"
    const val GRAMMAR_VOCABULARY = "Grammar & Vocabulary"
    const val ESTRUCTURA_EXAMEN = "Estructura del examen"
    const val ETAPA_FINAL = "Etapa final"
}

data class GeneratedStudyDay(val dayOffset: Int, val phase: String, val activities: String)

/**
 * Genera el calendario del plan de estudio a partir de la metodología de 4 fases descrita en la
 * Complete APTIS Guide (regla 25): Preparativos → Grammar & Vocabulary (proporción base 10 días)
 * → Estructura del examen (7 días) → Etapa final (7 días). Las proporciones y los minutos diarios
 * de cada actividad se escalan a los días y minutos disponibles del usuario — pura y testeable.
 */
object StudyPlanGenerator {

    private const val BASE_PHASE1_DAYS = 10
    private const val BASE_PHASE2_DAYS = 7
    private const val BASE_PHASE3_DAYS = 7
    private const val BASE_TOTAL_DAYS = BASE_PHASE1_DAYS + BASE_PHASE2_DAYS + BASE_PHASE3_DAYS
    private const val BASE_DAILY_MINUTES = 90

    fun generate(totalDays: Int, dailyMinutes: Int): List<GeneratedStudyDay> {
        if (totalDays <= 0) return emptyList()

        val scale = dailyMinutes.toDouble() / BASE_DAILY_MINUTES

        if (totalDays < 3) {
            // Muy poco margen: todo el tiempo disponible va a repaso final intensivo.
            return (0 until totalDays).map { offset ->
                GeneratedStudyDay(offset, StudyPhase.ETAPA_FINAL, finalPhaseActivities(scale))
            }
        }

        val phase1Days = max(1, (totalDays * BASE_PHASE1_DAYS.toDouble() / BASE_TOTAL_DAYS).roundToInt())
        val phase2Days = max(1, (totalDays * BASE_PHASE2_DAYS.toDouble() / BASE_TOTAL_DAYS).roundToInt())
        val phase3Days = max(1, totalDays - phase1Days - phase2Days)

        val days = mutableListOf<GeneratedStudyDay>()
        var offset = 0
        repeat(phase1Days) {
            days += GeneratedStudyDay(offset++, StudyPhase.GRAMMAR_VOCABULARY, phase1Activities(scale))
        }
        repeat(phase2Days) {
            days += GeneratedStudyDay(offset++, StudyPhase.ESTRUCTURA_EXAMEN, phase2Activities(scale))
        }
        repeat(phase3Days) {
            days += GeneratedStudyDay(offset++, StudyPhase.ETAPA_FINAL, finalPhaseActivities(scale))
        }
        return days
    }

    private fun scaled(minutes: Int, scale: Double) = max(5, (minutes * scale).roundToInt() / 5 * 5)

    private fun phase1Activities(scale: Double): String {
        val grammar = scaled(45, scale)
        val vocab = scaled(30, scale)
        val exercises = scaled(15, scale)
        return "$grammar min Grammar + $vocab min Vocabulary + $exercises min ejercicios de examen"
    }

    private fun phase2Activities(scale: Double): String {
        val structure = scaled(60, scale)
        val simulations = scaled(30, scale)
        return "$structure min estructura y estrategia + $simulations min simulaciones del Workbook"
    }

    private fun finalPhaseActivities(scale: Double): String {
        val workbook = scaled(60, scale)
        val review = scaled(30, scale)
        return "$workbook min ejercicios/simulacros del Workbook + $review min repaso general de errores"
    }
}
