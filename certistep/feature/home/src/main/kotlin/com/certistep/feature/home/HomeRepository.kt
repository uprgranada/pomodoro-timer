package com.certistep.feature.home

import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.model.CefrLevel
import com.certistep.core.model.DashboardSummary
import com.certistep.core.model.SkillProgressSummary
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Compone el `DashboardSummary` del Home (regla 5) a partir del progreso guardado en Room.
 * Fase 1: cubre Core/Grammar/Vocabulary — las demás skills muestran progreso en cero hasta
 * que sus módulos (Fase 3-4) empiecen a escribir en `ProgressEntity`.
 */
class HomeRepository @Inject constructor(
    private val progressDao: ProgressDao,
    private val mistakeDao: MistakeDao,
    private val userProfileDao: UserProfileDao
) {
    fun observeDashboard(): Flow<DashboardSummary> =
        combine(
            userProfileDao.observeProfile(),
            progressDao.observeAll(),
            mistakeDao.observePendingCount()
        ) { profile, progressList, pendingMistakes ->
            val bySkill = progressList.associateBy { it.skill }
            val skillProgress = SkillType.entries.map { skill ->
                val entry = bySkill[skill]
                val accuracy = entry?.let {
                    if (it.questionsAnswered == 0) 0 else (it.correctAnswers * 100) / it.questionsAnswered
                } ?: 0
                SkillProgressSummary(
                    skill = skill,
                    preparationPercent = entry?.masteryPercent ?: 0,
                    estimatedLevel = null,
                    questionsAnswered = entry?.questionsAnswered ?: 0,
                    accuracyPercent = accuracy
                )
            }
            val totalQuestions = skillProgress.sumOf { it.questionsAnswered }
            val totalCorrect = progressList.sumOf { it.correctAnswers }
            DashboardSummary(
                targetLevel = profile?.targetLevel ?: CefrLevel.B1,
                preparationPercent = if (skillProgress.isEmpty()) 0 else skillProgress.sumOf { it.preparationPercent } / skillProgress.size,
                streakDays = profile?.streakDays ?: 0,
                minutesStudied = 0,
                questionsAnswered = totalQuestions,
                correctAnswers = totalCorrect,
                pendingReviewCount = pendingMistakes,
                skillProgress = skillProgress
            )
        }
}
