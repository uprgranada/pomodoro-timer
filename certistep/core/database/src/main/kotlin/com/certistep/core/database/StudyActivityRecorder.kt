package com.certistep.core.database

import com.certistep.core.common.StreakCalculator
import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.database.entity.UserProfileEntity
import java.time.LocalDate
import javax.inject.Inject

/**
 * Registra que el usuario ha estudiado hoy y actualiza su racha (regla 5/59). Cualquier feature
 * que registre una respuesta (Grammar, Vocabulary, Games...) llama a `recordToday()`.
 */
class StudyActivityRecorder @Inject constructor(
    private val userProfileDao: UserProfileDao
) {
    suspend fun recordToday() {
        val today = LocalDate.now().toEpochDay()
        val profile = userProfileDao.getProfile() ?: UserProfileEntity(createdAt = System.currentTimeMillis())
        val streak = StreakCalculator.recordStudyDay(profile.lastStudyEpochDay, profile.streakDays, today)
        userProfileDao.upsert(profile.copy(lastStudyEpochDay = streak.lastStudyEpochDay, streakDays = streak.streakDays))
    }
}
