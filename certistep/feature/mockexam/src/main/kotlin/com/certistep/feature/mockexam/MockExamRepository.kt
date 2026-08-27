package com.certistep.feature.mockexam

import com.certistep.core.common.ProgressCalculator
import com.certistep.core.common.ProgressState
import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.XpAwarder
import com.certistep.core.database.dao.ExamSimulationDao
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.dao.SpeakingRecordingDao
import com.certistep.core.database.dao.WritingAttemptDao
import com.certistep.core.database.entity.AnswerEntity
import com.certistep.core.database.entity.ExamSimulationEntity
import com.certistep.core.database.entity.MistakeEntity
import com.certistep.core.database.entity.ProgressEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.database.entity.SpeakingRecordingEntity
import com.certistep.core.database.entity.WritingAttemptEntity
import com.certistep.core.model.ExerciseType
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.first
import javax.inject.Inject

private const val XP_PER_CORRECT_ANSWER = 10
private const val XP_ON_EXAM_FINISH = 100

class MockExamRepository @Inject constructor(
    private val exerciseDao: ExerciseDao,
    private val mistakeDao: MistakeDao,
    private val progressDao: ProgressDao,
    private val writingAttemptDao: WritingAttemptDao,
    private val speakingRecordingDao: SpeakingRecordingDao,
    private val examSimulationDao: ExamSimulationDao,
    private val studyActivityRecorder: StudyActivityRecorder,
    private val xpAwarder: XpAwarder
) {
    /** Construye la secuencia real del simulacro a partir de todo el contenido practicable
     * disponible por skill (regla 24). Listening se omite: no tiene banco de preguntas propio. */
    suspend fun buildSteps(): List<MockExamStep> {
        val steps = mutableListOf<MockExamStep>()

        val coreExercises = exerciseDao.observeExercisesBySkill(SkillType.CORE).first().filter { it.hasAnswerKey }
        coreExercises.forEach { exercise ->
            exerciseDao.getQuestions(exercise.id).forEach { question ->
                steps += MockExamStep.Closed(SkillType.CORE, exercise.id, question)
            }
        }

        val readingExercises = exerciseDao.observeExercisesBySkill(SkillType.READING).first()
        readingExercises.forEach { exercise ->
            val questions = exerciseDao.getQuestions(exercise.id)
            if (exercise.exerciseType == ExerciseType.ORDER_WORDS) {
                steps += MockExamStep.Order(SkillType.READING, exercise.id, questions)
            } else {
                questions.forEach { question -> steps += MockExamStep.Closed(SkillType.READING, exercise.id, question) }
            }
        }

        val writingExercises = exerciseDao.observeExercisesBySkill(SkillType.WRITING).first()
        writingExercises.forEach { exercise ->
            exerciseDao.getQuestions(exercise.id).forEach { question ->
                steps += MockExamStep.Writing(SkillType.WRITING, question)
            }
        }

        val speakingExercises = exerciseDao.observeExercisesBySkill(SkillType.SPEAKING).first()
        speakingExercises.forEach { exercise ->
            exerciseDao.getQuestions(exercise.id).forEach { question ->
                steps += MockExamStep.Speaking(SkillType.SPEAKING, question)
            }
        }

        return steps
    }

    suspend fun startSimulation(): Long =
        examSimulationDao.upsert(ExamSimulationEntity(startedAt = System.currentTimeMillis()))

    suspend fun submitClosedAnswer(simulationId: Long, skill: SkillType, question: QuestionEntity, userAnswer: String): Boolean {
        val isCorrect = userAnswer.equals(question.correctAnswer, ignoreCase = true)
        recordClosedOutcome(simulationId, skill, question.id, question.promptText, userAnswer, question.correctAnswer, question.explanation, isCorrect)
        return isCorrect
    }

    suspend fun submitOrderAnswer(simulationId: Long, skill: SkillType, questions: List<QuestionEntity>, userOrderedIds: List<Long>): Boolean {
        val expectedOrder = questions.sortedBy { it.globalIndex }.map { it.id }
        val isCorrect = userOrderedIds == expectedOrder
        recordClosedOutcome(
            simulationId, skill, questions.firstOrNull()?.id, "Ordenar las frases del texto",
            "Orden propuesto por el usuario",
            questions.sortedBy { it.globalIndex }.joinToString(" → ") { it.correctAnswer ?: "?" },
            null, isCorrect
        )
        return isCorrect
    }

    private suspend fun recordClosedOutcome(
        simulationId: Long,
        skill: SkillType,
        questionId: Long?,
        promptText: String,
        userAnswer: String,
        correctAnswer: String?,
        explanation: String?,
        isCorrect: Boolean
    ) {
        studyActivityRecorder.recordToday()
        questionId?.let {
            exerciseDao.insertAnswer(AnswerEntity(questionId = it, userAnswer = userAnswer, isCorrect = isCorrect, answeredAt = System.currentTimeMillis()))
        }

        val current = progressDao.getSkillProgress(skill)
        val updated = ProgressCalculator.applyAnswer(ProgressState(current?.questionsAnswered ?: 0, current?.correctAnswers ?: 0), isCorrect)
        progressDao.upsert(
            ProgressEntity(
                id = current?.id ?: 0, skill = skill, questionsAnswered = updated.questionsAnswered,
                correctAnswers = updated.correctAnswers, masteryPercent = updated.masteryPercent, lastUpdated = System.currentTimeMillis()
            )
        )

        if (isCorrect) {
            xpAwarder.award(XP_PER_CORRECT_ANSWER)
        } else {
            mistakeDao.insert(
                MistakeEntity(
                    questionId = questionId, promptText = promptText, userAnswer = userAnswer, correctAnswer = correctAnswer,
                    explanation = explanation, category = skill, date = System.currentTimeMillis()
                )
            )
        }

        val simulation = examSimulationDao.get(simulationId) ?: return
        examSimulationDao.upsert(
            when (skill) {
                SkillType.CORE -> simulation.copy(coreTotal = simulation.coreTotal + 1, coreCorrect = simulation.coreCorrect + if (isCorrect) 1 else 0)
                SkillType.READING -> simulation.copy(readingTotal = simulation.readingTotal + 1, readingCorrect = simulation.readingCorrect + if (isCorrect) 1 else 0)
                else -> simulation
            }
        )
    }

    suspend fun saveWritingAttempt(simulationId: Long, questionId: Long, text: String) {
        studyActivityRecorder.recordToday()
        val wordCount = text.trim().split(Regex("\\s+")).count { it.isNotBlank() }
        writingAttemptDao.upsert(
            WritingAttemptEntity(questionId = questionId, text = text, wordCount = wordCount, startedAt = System.currentTimeMillis(), savedAt = System.currentTimeMillis())
        )
        val simulation = examSimulationDao.get(simulationId) ?: return
        examSimulationDao.upsert(simulation.copy(writingCompleted = simulation.writingCompleted + 1))
    }

    suspend fun saveSpeakingRecording(simulationId: Long, questionId: Long, filePath: String, durationSeconds: Int) {
        studyActivityRecorder.recordToday()
        speakingRecordingDao.upsert(
            SpeakingRecordingEntity(questionId = questionId, filePath = filePath, durationSeconds = durationSeconds, createdAt = System.currentTimeMillis())
        )
        val simulation = examSimulationDao.get(simulationId) ?: return
        examSimulationDao.upsert(simulation.copy(speakingCompleted = simulation.speakingCompleted + 1))
    }

    suspend fun finishSimulation(simulationId: Long): ExamSimulationEntity? {
        val simulation = examSimulationDao.get(simulationId) ?: return null
        val finished = simulation.copy(finishedAt = System.currentTimeMillis())
        examSimulationDao.upsert(finished)
        xpAwarder.award(XP_ON_EXAM_FINISH)
        return finished
    }
}
