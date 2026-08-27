package com.certistep.core.common

/** Nivel de gamificación derivado de la XP acumulada (regla 27) — nombres fijos del brief. */
data class GamificationLevel(
    val number: Int,
    val name: String,
    val currentThreshold: Int,
    val nextThreshold: Int?
) {
    /** Progreso 0-100 hacia el siguiente nivel; 100 si es el nivel máximo. */
    fun progressPercent(xp: Int): Int {
        val next = nextThreshold ?: return 100
        val span = next - currentThreshold
        if (span <= 0) return 100
        return (((xp - currentThreshold) * 100) / span).coerceIn(0, 100)
    }
}

object LevelCalculator {
    private val levels = listOf(
        GamificationLevel(1, "Beginner", 0, 100),
        GamificationLevel(2, "Learner", 100, 300),
        GamificationLevel(3, "Challenger", 300, 700),
        GamificationLevel(4, "B1 Hunter", 700, 1500),
        GamificationLevel(5, "B2 Hunter", 1500, 3000),
        GamificationLevel(6, "C Hunter", 3000, null)
    )

    fun levelFor(xp: Int): GamificationLevel =
        levels.lastOrNull { xp >= it.currentThreshold } ?: levels.first()
}
