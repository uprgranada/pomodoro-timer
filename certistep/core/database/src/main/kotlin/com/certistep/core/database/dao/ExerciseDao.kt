package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.certistep.core.database.entity.AnswerEntity
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExercises(exercises: List<ExerciseEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuestionEntity>)

    @Insert
    suspend fun insertAnswer(answer: AnswerEntity): Long

    @Query("SELECT * FROM exercises WHERE skill = :skill ORDER BY title")
    fun observeExercisesBySkill(skill: SkillType): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE id = :id")
    suspend fun getExercise(id: Long): ExerciseEntity?

    @Query("SELECT * FROM questions WHERE exerciseId = :exerciseId ORDER BY globalIndex")
    fun observeQuestions(exerciseId: Long): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE exerciseId = :exerciseId ORDER BY globalIndex")
    suspend fun getQuestions(exerciseId: Long): List<QuestionEntity>

    @Query("SELECT * FROM questions WHERE id = :id")
    suspend fun getQuestion(id: Long): QuestionEntity?

    @Query("SELECT * FROM answers WHERE questionId = :questionId ORDER BY answeredAt DESC")
    fun observeAnswersForQuestion(questionId: Long): Flow<List<AnswerEntity>>

    @Query("SELECT COUNT(*) FROM exercises")
    suspend fun countExercises(): Int

    @Query("SELECT COUNT(*) FROM questions")
    suspend fun countQuestions(): Int
}
