package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.certistep.core.database.entity.ExamSimulationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExamSimulationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(simulation: ExamSimulationEntity): Long

    @Query("SELECT * FROM exam_simulations WHERE id = :id")
    suspend fun get(id: Long): ExamSimulationEntity?

    @Query("SELECT * FROM exam_simulations WHERE userId = :userId ORDER BY startedAt DESC")
    fun observeAll(userId: Long = 1L): Flow<List<ExamSimulationEntity>>

    @Query("SELECT COUNT(*) FROM exam_simulations WHERE userId = :userId AND finishedAt IS NOT NULL")
    fun observeFinishedCount(userId: Long = 1L): Flow<Int>
}
