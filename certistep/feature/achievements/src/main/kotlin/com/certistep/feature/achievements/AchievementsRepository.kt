package com.certistep.feature.achievements

import com.certistep.core.common.GamificationLevel
import com.certistep.core.common.LevelCalculator
import com.certistep.core.database.dao.ExamSimulationDao
import com.certistep.core.database.dao.ExerciseCompletionDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.dao.ReviewItemDao
import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.model.ReviewContentType
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

data class AchievementUi(
    val code: String,
    val title: String,
    val description: String,
    val unlocked: Boolean
)

data class AchievementsUiState(
    val totalXp: Int = 0,
    val level: GamificationLevel = LevelCalculator.levelFor(0),
    val achievements: List<AchievementUi> = emptyList()
)

private const val VOCAB_MASTERED_TARGET = 100
private const val CORE_MASTER_MIN_QUESTIONS = 20
private const val CORE_MASTER_MIN_PERCENT = 90
private const val FIVE_SIMULATIONS = 5

class AchievementsRepository @Inject constructor(
    private val userProfileDao: UserProfileDao,
    private val reviewItemDao: ReviewItemDao,
    private val exerciseCompletionDao: ExerciseCompletionDao,
    private val examSimulationDao: ExamSimulationDao,
    private val progressDao: ProgressDao
) {
    fun observeState(): Flow<AchievementsUiState> = combine(
        userProfileDao.observeProfile(),
        reviewItemDao.observeReviewedCount(ReviewContentType.VOCABULARY_ITEM),
        exerciseCompletionDao.observeHasPerfectCompletion(),
        examSimulationDao.observeFinishedCount(),
        progressDao.observeAll()
    ) { profile, vocabReviewed, hasPerfectQuiz, finishedSimulations, progressList ->
        val coreMastered = progressList.any {
            it.skill == SkillType.CORE && it.questionsAnswered >= CORE_MASTER_MIN_QUESTIONS && it.masteryPercent >= CORE_MASTER_MIN_PERCENT
        }
        val streakDays = profile?.streakDays ?: 0
        val totalXp = profile?.totalXp ?: 0

        AchievementsUiState(
            totalXp = totalXp,
            level = LevelCalculator.levelFor(totalXp),
            achievements = listOf(
                AchievementUi("streak_7_days", "7 días de racha", "Estudia 7 días seguidos", streakDays >= 7),
                AchievementUi("vocab_100", "100 palabras de vocabulario", "Repasa 100 palabras distintas en Flashcards", vocabReviewed >= VOCAB_MASTERED_TARGET),
                AchievementUi("perfect_quiz", "Quiz perfecto", "Termina un ejercicio con el 100% de aciertos", hasPerfectQuiz),
                AchievementUi("five_simulations", "5 simulacros", "Completa 5 Full Mock Exams", finishedSimulations >= FIVE_SIMULATIONS),
                AchievementUi("core_master", "Core Master", "Domina Grammar + Vocabulary (Core) con al menos $CORE_MASTER_MIN_PERCENT% de aciertos", coreMastered)
            )
        )
    }
}
