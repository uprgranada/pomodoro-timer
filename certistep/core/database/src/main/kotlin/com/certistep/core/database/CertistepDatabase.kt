package com.certistep.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.certistep.core.database.dao.ExamSimulationDao
import com.certistep.core.database.dao.ExerciseCompletionDao
import com.certistep.core.database.dao.ExerciseDao
import com.certistep.core.database.dao.GrammarDao
import com.certistep.core.database.dao.LexicalResourceDao
import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.dao.ProgressDao
import com.certistep.core.database.dao.ReviewItemDao
import com.certistep.core.database.dao.SpeakingRecordingDao
import com.certistep.core.database.dao.StudyPlanDao
import com.certistep.core.database.dao.UserProfileDao
import com.certistep.core.database.dao.VocabularyDao
import com.certistep.core.database.dao.WritingAttemptDao
import com.certistep.core.database.entity.AnswerEntity
import com.certistep.core.database.entity.ConnectorEntity
import com.certistep.core.database.entity.ExamPhraseEntity
import com.certistep.core.database.entity.ExamSimulationEntity
import com.certistep.core.database.entity.ExerciseCompletionEntity
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.ExternalResourceEntity
import com.certistep.core.database.entity.GrammarTopicEntity
import com.certistep.core.database.entity.IdiomEntity
import com.certistep.core.database.entity.MistakeEntity
import com.certistep.core.database.entity.PhrasalVerbEntity
import com.certistep.core.database.entity.ProgressEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.database.entity.ReviewItemEntity
import com.certistep.core.database.entity.SpeakingRecordingEntity
import com.certistep.core.database.entity.StudyDayEntity
import com.certistep.core.database.entity.StudyPlanEntity
import com.certistep.core.database.entity.UserProfileEntity
import com.certistep.core.database.entity.VocabularyCategoryEntity
import com.certistep.core.database.entity.VocabularyItemCategoryCrossRef
import com.certistep.core.database.entity.VocabularyItemEntity
import com.certistep.core.database.entity.WritingAttemptEntity

/**
 * Fase 1-5: Core (Grammar+Vocabulary), Error Notebook, repetición espaciada, progreso, Reading,
 * Writing, Speaking, Full Mock Exam, Study Plan y gamificación (XP + logros). Listening todavía
 * no tiene banco de preguntas propio (ver docs/content-analysis/ANALYSIS.md §14).
 */
@Database(
    entities = [
        GrammarTopicEntity::class,
        VocabularyCategoryEntity::class,
        VocabularyItemEntity::class,
        VocabularyItemCategoryCrossRef::class,
        PhrasalVerbEntity::class,
        IdiomEntity::class,
        ConnectorEntity::class,
        ExamPhraseEntity::class,
        ExerciseEntity::class,
        QuestionEntity::class,
        AnswerEntity::class,
        UserProfileEntity::class,
        MistakeEntity::class,
        ReviewItemEntity::class,
        ProgressEntity::class,
        WritingAttemptEntity::class,
        SpeakingRecordingEntity::class,
        ExamSimulationEntity::class,
        ExerciseCompletionEntity::class,
        StudyPlanEntity::class,
        StudyDayEntity::class,
        ExternalResourceEntity::class
    ],
    version = 7,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class CertistepDatabase : RoomDatabase() {
    abstract fun grammarDao(): GrammarDao
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun lexicalResourceDao(): LexicalResourceDao
    abstract fun exerciseDao(): ExerciseDao
    abstract fun userProfileDao(): UserProfileDao
    abstract fun mistakeDao(): MistakeDao
    abstract fun reviewItemDao(): ReviewItemDao
    abstract fun progressDao(): ProgressDao
    abstract fun writingAttemptDao(): WritingAttemptDao
    abstract fun speakingRecordingDao(): SpeakingRecordingDao
    abstract fun examSimulationDao(): ExamSimulationDao
    abstract fun exerciseCompletionDao(): ExerciseCompletionDao
    abstract fun studyPlanDao(): StudyPlanDao

    companion object {
        const val DATABASE_NAME = "certistep.db"
    }
}
