package com.certistep.feature.grammar

import com.certistep.core.common.ProgressCalculator
import com.certistep.core.common.ProgressState
import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.XpAwarder
import com.certistep.core.database.dao.ExerciseCompletionDao
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.dao.GrammarDao
import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.entity.AnswerEntity
import com.certistep.core.database.entity.ExerciseCompletionEntity
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.GrammarTopicEntity
import com.certistep.core.database.entity.MistakeEntity
import com.certistep.core.database.entity.ProgressEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.ContentLevel
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GrammarRepository @Inject constructor(
    private val grammarDao: GrammarDao,
    private val exerciseDao: ExerciseDao,
    private val mistakeDao: MistakeDao,
    private val progressDao: ProgressDao,
    private val studyActivityRecorder: StudyActivityRecorder,
    private val xpAwarder: XpAwarder,
    private val exerciseCompletionDao: ExerciseCompletionDao
) {
    fun observeTopicsByLevel(): Flow<Map<ContentLevel, List<GrammarTopicEntity>>> =
        grammarDao.observeAll().map { topics -> topics.groupBy { it.level } }

    suspend fun getTopic(id: Long): GrammarTopicEntity? = grammarDao.getById(id)

    /** Solo se muestran como practicables los ejercicios con respuesta verificable — el hallazgo
     * del análisis de contenido es que la mayoría del Grammar del Workbook no trae answer key. */
    fun observePracticableExercises(): Flow<List<ExerciseEntity>> =
        exerciseDao.observeExercisesBySkill(SkillType.CORE).map { list -> list.filter { it.hasAnswerKey } }

    suspend fun getQuestions(exerciseId: Long): List<QuestionEntity> = exerciseDao.getQuestions(exerciseId)

    suspend fun submitAnswer(
        question: QuestionEntity,
        userAnswer: String,
        level: ContentLevel?
    ): Boolean {
        val isCorrect = userAnswer.equals(question.correctAnswer, ignoreCase = true)
        studyActivityRecorder.recordToday()

        exerciseDao.insertAnswer(
            AnswerEntity(
                questionId = question.id,
                userAnswer = userAnswer,
                isCorrect = isCorrect,
                answeredAt = System.currentTimeMillis()
            )
        )

        val current = progressDao.getSkillProgress(SkillType.CORE)
        val updated = ProgressCalculator.applyAnswer(
            ProgressState(
                questionsAnswered = current?.questionsAnswered ?: 0,
                correctAnswers = current?.correctAnswers ?: 0
            ),
            wasCorrect = isCorrect
        )
        progressDao.upsert(
            ProgressEntity(
                id = current?.id ?: 0,
                skill = SkillType.CORE,
                questionsAnswered = updated.questionsAnswered,
                correctAnswers = updated.correctAnswers,
                masteryPercent = updated.masteryPercent,
                lastUpdated = System.currentTimeMillis()
            )
        )

        if (isCorrect) {
            xpAwarder.award(XP_PER_CORRECT_ANSWER)
        } else {
            mistakeDao.insert(
                MistakeEntity(
                    questionId = question.id,
                    promptText = question.promptText,
                    userAnswer = userAnswer,
                    correctAnswer = question.correctAnswer,
                    explanation = question.explanation,
                    category = SkillType.CORE,
                    level = level,
                    date = System.currentTimeMillis()
                )
            )
        }

        return isCorrect
    }

    suspend fun recordCompletion(exerciseId: Long, correctCount: Int, totalCount: Int) {
        exerciseCompletionDao.insert(
            ExerciseCompletionEntity(
                exerciseId = exerciseId,
                skill = SkillType.CORE,
                correctCount = correctCount,
                totalCount = totalCount,
                completedAt = System.currentTimeMillis()
            )
        )
    }

    private companion object {
        const val XP_PER_CORRECT_ANSWER = 10
    }
}
