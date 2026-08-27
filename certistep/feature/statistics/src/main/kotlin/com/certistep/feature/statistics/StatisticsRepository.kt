package com.certistep.feature.statistics

import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.dao.SpeakingRecordingDao
import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.database.dao.WritingAttemptDao
import com.certistep.core.database.entity.ProgressEntity
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

data class StatisticsUiState(
    val streakDays: Int = 0,
    val totalXp: Int = 0,
    val totalQuestionsAnswered: Int = 0,
    val totalCorrectAnswers: Int = 0,
    val skillProgress: List<ProgressEntity> = emptyList(),
    val mistakesByCategory: Map<SkillType, Int> = emptyMap(),
    val writingSessions: Int = 0,
    val writingWordsTotal: Int = 0,
    val speakingRecordings: Int = 0
) {
    val globalAccuracyPercent: Int
        get() = if (totalQuestionsAnswered == 0) 0 else (totalCorrectAnswers * 100) / totalQuestionsAnswered
}

class StatisticsRepository @Inject constructor(
    private val userProfileDao: UserProfileDao,
    private val progressDao: ProgressDao,
    private val mistakeDao: MistakeDao,
    private val writingAttemptDao: WritingAttemptDao,
    private val speakingRecordingDao: SpeakingRecordingDao
) {
    fun observeState(): Flow<StatisticsUiState> = combine(
        userProfileDao.observeProfile(),
        progressDao.observeAll(),
        mistakeDao.observeAll(),
        writingAttemptDao.observeHistory(),
        speakingRecordingDao.observeTotalCount()
    ) { profile, progressList, mistakes, writingAttempts, speakingCount ->
        StatisticsUiState(
            streakDays = profile?.streakDays ?: 0,
            totalXp = profile?.totalXp ?: 0,
            totalQuestionsAnswered = progressList.sumOf { it.questionsAnswered },
            totalCorrectAnswers = progressList.sumOf { it.correctAnswers },
            skillProgress = progressList,
            mistakesByCategory = mistakes.groupingBy { it.category }.eachCount(),
            writingSessions = writingAttempts.size,
            writingWordsTotal = writingAttempts.sumOf { it.wordCount },
            speakingRecordings = speakingCount
        )
    }
}
