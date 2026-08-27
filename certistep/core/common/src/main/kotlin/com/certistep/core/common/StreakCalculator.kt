package com.certistep.core.common

/** Resultado de registrar actividad de estudio en un día concreto (regla 5: racha de estudio). */
data class StreakState(val lastStudyEpochDay: Long, val streakDays: Int)

/** Calcula la racha de días consecutivos de estudio (regla 59). Pura y testeable — recibe/devuelve
 * "epoch day" (días desde 1970-01-01, p.ej. `LocalDate.now().toEpochDay()`) en vez de fechas Android. */
object StreakCalculator {

    fun recordStudyDay(lastStudyEpochDay: Long?, currentStreak: Int, todayEpochDay: Long): StreakState =
        when (lastStudyEpochDay) {
            todayEpochDay -> StreakState(todayEpochDay, currentStreak) // ya contabilizado hoy
            todayEpochDay - 1 -> StreakState(todayEpochDay, currentStreak + 1) // día consecutivo
            else -> StreakState(todayEpochDay, 1) // racha rota (o primer día) -> reinicia a 1
        }
}
