package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.certistep.core.database.entity.SpeakingRecordingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SpeakingRecordingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(recording: SpeakingRecordingEntity): Long

    @Query("SELECT * FROM speaking_recordings WHERE questionId = :questionId ORDER BY createdAt DESC")
    fun observeForQuestion(questionId: Long): Flow<List<SpeakingRecordingEntity>>

    @Query("UPDATE speaking_recordings SET selfRating = :rating WHERE id = :id")
    suspend fun updateSelfRating(id: Long, rating: Int)

    @Query("SELECT COUNT(*) FROM speaking_recordings WHERE userId = :userId")
    fun observeTotalCount(userId: Long = 1L): Flow<Int>
}
