package com.certistep.feature.reading

import com.certistep.core.common.ProgressCalculator
import com.certistep.core.common.ProgressState
import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.XpAwarder
import com.certistep.core.database.dao.ExerciseCompletionDao
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.entity.AnswerEntity
import com.certistep.core.database.entity.ExerciseCompletionEntity
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.MistakeEntity
import com.certistep.core.database.entity.ProgressEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ReadingRepository @Inject constructor(
    private val exerciseDao: ExerciseDao,
    private val mistakeDao: MistakeDao,
    private val progressDao: ProgressDao,
    private val studyActivityRecorder: StudyActivityRecorder,
    private val xpAwarder: XpAwarder,
    private val exerciseCompletionDao: ExerciseCompletionDao
) {
    fun observeExercises(): Flow<List<ExerciseEntity>> = exerciseDao.observeExercisesBySkill(SkillType.READING)

    suspend fun getExercise(exerciseId: Long): ExerciseEntity? = exerciseDao.getExercise(exerciseId)

    suspend fun getQuestions(exerciseId: Long): List<QuestionEntity> = exerciseDao.getQuestions(exerciseId)

    /** Para ejercicios de una sola pregunta a la vez (MULTIPLE_CHOICE/FILL_BLANK/MATCHING). */
    suspend fun submitAnswer(question: QuestionEntity, userAnswer: String): Boolean {
        val isCorrect = userAnswer.equals(question.correctAnswer, ignoreCase = true)
        recordOutcome(isCorrect, question.promptText, userAnswer, question.correctAnswer, question.explanation, question.id)
        return isCorrect
    }

    /** Para ORDER_WORDS: el usuario ordena todas las frases del ejercicio de una vez. */
    suspend fun submitOrderAttempt(questions: List<QuestionEntity>, userOrderedIds: List<Long>): Boolean {
        val expectedOrder = questions.sortedBy { it.globalIndex }.map { it.id }
        val isCorrect = userOrderedIds == expectedOrder
        val expectedLabels = questions.sortedBy { it.globalIndex }.joinToString(" → ") { it.correctAnswer ?: "?" }
        recordOutcome(
            isCorrect,
            promptText = "Ordenar las frases del texto",
            userAnswer = "Orden propuesto por el usuario",
            correctAnswer = expectedLabels,
            explanation = null,
            questionId = questions.firstOrNull()?.id
        )
        return isCorrect
    }

    private suspend fun recordOutcome(
        isCorrect: Boolean,
        promptText: String,
        userAnswer: String,
        correctAnswer: String?,
        explanation: String?,
        questionId: Long?
    ) {
        studyActivityRecorder.recordToday()

        questionId?.let {
            exerciseDao.insertAnswer(
                AnswerEntity(
                    questionId = it,
                    userAnswer = userAnswer,
                    isCorrect = isCorrect,
                    answeredAt = System.currentTimeMillis()
                )
            )
        }

        val current = progressDao.getSkillProgress(SkillType.READING)
        val updated = ProgressCalculator.applyAnswer(
            ProgressState(current?.questionsAnswered ?: 0, current?.correctAnswers ?: 0),
            wasCorrect = isCorrect
        )
        progressDao.upsert(
            ProgressEntity(
                id = current?.id ?: 0,
                skill = SkillType.READING,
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
                    questionId = questionId,
                    promptText = promptText,
                    userAnswer = userAnswer,
                    correctAnswer = correctAnswer,
                    explanation = explanation,
                    category = SkillType.READING,
                    date = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun recordCompletion(exerciseId: Long, correctCount: Int, totalCount: Int) {
        exerciseCompletionDao.insert(
            ExerciseCompletionEntity(
                exerciseId = exerciseId,
                skill = SkillType.READING,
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
