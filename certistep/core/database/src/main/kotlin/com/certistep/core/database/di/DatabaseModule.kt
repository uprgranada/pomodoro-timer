package com.certistep.core.database.di

import android.content.Context
import androidx.room.Room
import com.certistep.core.database.CertistepDatabase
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
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): CertistepDatabase =
        Room.databaseBuilder(context, CertistepDatabase::class.java, CertistepDatabase.DATABASE_NAME)
            // Sin usuarios reales todavía (Fase 2) — sustituir por migraciones reales antes de cualquier release.
            .fallbackToDestructiveMigration(dropAllTables = true)
            .build()

    @Provides
    fun provideGrammarDao(db: CertistepDatabase): GrammarDao = db.grammarDao()

    @Provides
    fun provideVocabularyDao(db: CertistepDatabase): VocabularyDao = db.vocabularyDao()

    @Provides
    fun provideLexicalResourceDao(db: CertistepDatabase): LexicalResourceDao = db.lexicalResourceDao()

    @Provides
    fun provideExerciseDao(db: CertistepDatabase): ExerciseDao = db.exerciseDao()

    @Provides
    fun provideUserProfileDao(db: CertistepDatabase): UserProfileDao = db.userProfileDao()

    @Provides
    fun provideMistakeDao(db: CertistepDatabase): MistakeDao = db.mistakeDao()

    @Provides
    fun provideReviewItemDao(db: CertistepDatabase): ReviewItemDao = db.reviewItemDao()

    @Provides
    fun provideProgressDao(db: CertistepDatabase): ProgressDao = db.progressDao()

    @Provides
    fun provideWritingAttemptDao(db: CertistepDatabase): WritingAttemptDao = db.writingAttemptDao()

    @Provides
    fun provideSpeakingRecordingDao(db: CertistepDatabase): SpeakingRecordingDao = db.speakingRecordingDao()

    @Provides
    fun provideExamSimulationDao(db: CertistepDatabase): ExamSimulationDao = db.examSimulationDao()

    @Provides
    fun provideExerciseCompletionDao(db: CertistepDatabase): ExerciseCompletionDao = db.exerciseCompletionDao()

    @Provides
    fun provideStudyPlanDao(db: CertistepDatabase): StudyPlanDao = db.studyPlanDao()
}
