package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.certistep.core.database.entity.WritingAttemptEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WritingAttemptDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(attempt: WritingAttemptEntity): Long

    @Query("SELECT * FROM writing_attempts WHERE questionId = :questionId ORDER BY savedAt DESC LIMIT 1")
    suspend fun getLatestForQuestion(questionId: Long): WritingAttemptEntity?

    @Query("SELECT * FROM writing_attempts WHERE userId = :userId ORDER BY savedAt DESC")
    fun observeHistory(userId: Long = 1L): Flow<List<WritingAttemptEntity>>
}
