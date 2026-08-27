package com.certistep.feature.speaking

import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.dao.SpeakingRecordingDao
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.database.entity.SpeakingRecordingEntity
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SpeakingRepository @Inject constructor(
    private val exerciseDao: ExerciseDao,
    private val speakingRecordingDao: SpeakingRecordingDao,
    private val studyActivityRecorder: StudyActivityRecorder
) {
    fun observeExercises(): Flow<List<ExerciseEntity>> = exerciseDao.observeExercisesBySkill(SkillType.SPEAKING)

    suspend fun getQuestions(exerciseId: Long): List<QuestionEntity> = exerciseDao.getQuestions(exerciseId)

    suspend fun getQuestion(questionId: Long): QuestionEntity? = exerciseDao.getQuestion(questionId)

    fun observeRecordings(questionId: Long): Flow<List<SpeakingRecordingEntity>> =
        speakingRecordingDao.observeForQuestion(questionId)

    suspend fun saveRecording(questionId: Long, filePath: String, durationSeconds: Int) {
        studyActivityRecorder.recordToday()
        speakingRecordingDao.upsert(
            SpeakingRecordingEntity(
                questionId = questionId,
                filePath = filePath,
                durationSeconds = durationSeconds,
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun rateRecording(recordingId: Long, rating: Int) {
        speakingRecordingDao.updateSelfRating(recordingId, rating)
    }
}
