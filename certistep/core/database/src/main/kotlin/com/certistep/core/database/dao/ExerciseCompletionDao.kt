package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.certistep.core.database.entity.ExerciseCompletionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseCompletionDao {
    @Insert
    suspend fun insert(completion: ExerciseCompletionEntity): Long

    @Query("SELECT EXISTS(SELECT 1 FROM exercise_completions WHERE userId = :userId AND totalCount > 0 AND correctCount = totalCount)")
    fun observeHasPerfectCompletion(userId: Long = 1L): Flow<Boolean>
}
