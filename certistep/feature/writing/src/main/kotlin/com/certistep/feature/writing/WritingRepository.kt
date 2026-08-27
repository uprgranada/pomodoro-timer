package com.certistep.feature.writing

import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.dao.WritingAttemptDao
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.database.entity.WritingAttemptEntity
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class WritingRepository @Inject constructor(
    private val exerciseDao: ExerciseDao,
    private val writingAttemptDao: WritingAttemptDao,
    private val studyActivityRecorder: StudyActivityRecorder
) {
    fun observeExercises(): Flow<List<ExerciseEntity>> = exerciseDao.observeExercisesBySkill(SkillType.WRITING)

    suspend fun getExercise(exerciseId: Long): ExerciseEntity? = exerciseDao.getExercise(exerciseId)

    suspend fun getQuestions(exerciseId: Long): List<QuestionEntity> = exerciseDao.getQuestions(exerciseId)

    suspend fun getQuestion(questionId: Long): QuestionEntity? = exerciseDao.getQuestion(questionId)

    suspend fun getLatestDraft(questionId: Long): WritingAttemptEntity? = writingAttemptDao.getLatestForQuestion(questionId)

    fun observeHistory(): Flow<List<WritingAttemptEntity>> = writingAttemptDao.observeHistory()

    /** Autoguardado: reutiliza `existingId` dentro de la misma sesión de edición para no crear
     * una fila nueva en cada pulsación; una fila nueva = una entrada de historial (regla 11). */
    suspend fun saveAttempt(existingId: Long?, questionId: Long, text: String, startedAt: Long): Long {
        studyActivityRecorder.recordToday()
        val wordCount = text.trim().split(Regex("\\s+")).count { it.isNotBlank() }
        return writingAttemptDao.upsert(
            WritingAttemptEntity(
                id = existingId ?: 0,
                questionId = questionId,
                text = text,
                wordCount = wordCount,
                startedAt = startedAt,
                savedAt = System.currentTimeMillis()
            )
        )
    }
}
