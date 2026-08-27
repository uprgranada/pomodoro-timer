package com.certistep.feature.listening

import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Fase 4: sin banco propio (ver ANALYSIS.md §14 — los 4 PDF fuente de APTIS no traen audio real).
 * Fase 5: el usuario aportó un banco de audio real (formato Cambridge FCE, no oficial de APTIS)
 * — `observeExercises()` ya devuelve contenido cuando existe, pero sin respuesta correcta (el PDF
 * de ejercicios que se aportó tampoco trae un answer key), así que es solo práctica de escucha
 * autoevaluada, igual que Speaking/Writing.
 */
class ListeningRepository @Inject constructor(
    private val exerciseDao: ExerciseDao,
    private val studyActivityRecorder: StudyActivityRecorder
) {
    fun observeExercises(): Flow<List<ExerciseEntity>> = exerciseDao.observeExercisesBySkill(SkillType.LISTENING)

    suspend fun getQuestions(exerciseId: Long): List<QuestionEntity> = exerciseDao.getQuestions(exerciseId)

    suspend fun markPracticed() {
        studyActivityRecorder.recordToday()
    }
}
