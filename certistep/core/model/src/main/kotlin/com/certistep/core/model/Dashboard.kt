package com.certistep.core.model

/**
 * Resumen de progreso de una skill para la tarjeta correspondiente en el Home (regla 5).
 * `estimatedLevel` se expone siempre como "nivel estimado de entrenamiento" en la UI,
 * nunca como una puntuación oficial APTIS (regla 24/50).
 */
data class SkillProgressSummary(
    val skill: SkillType,
    val preparationPercent: Int,
    val estimatedLevel: CefrLevel?,
    val questionsAnswered: Int,
    val accuracyPercent: Int
)

/** Datos agregados que alimentan el Dashboard principal (regla 5). */
data class DashboardSummary(
    val targetLevel: CefrLevel,
    val preparationPercent: Int,
    val streakDays: Int,
    val minutesStudied: Int,
    val questionsAnswered: Int,
    val correctAnswers: Int,
    val pendingReviewCount: Int,
    val skillProgress: List<SkillProgressSummary>
)

/** Una actividad concreta dentro de una sesión de entrenamiento generada automáticamente. */
data class TrainingActivity(
    val skill: SkillType,
    val description: String,
    val targetCount: Int
)

/** El "Entrenamiento del día" / sesión rápida (5/10/15/30/60 min, regla 5 y 20-23). */
data class TrainingSessionPlan(
    val durationMinutes: Int,
    val activities: List<TrainingActivity>
)
