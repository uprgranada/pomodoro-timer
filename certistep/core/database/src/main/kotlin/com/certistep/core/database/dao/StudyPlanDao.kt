package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.certistep.core.database.entity.StudyDayEntity
import com.certistep.core.database.entity.StudyPlanEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyPlanDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPlan(plan: StudyPlanEntity): Long

    @Query("SELECT * FROM study_plans WHERE userId = :userId ORDER BY id DESC LIMIT 1")
    fun observeCurrentPlan(userId: Long = 1L): Flow<StudyPlanEntity?>

    @Query("DELETE FROM study_plans WHERE userId = :userId")
    suspend fun deletePlans(userId: Long = 1L)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDays(days: List<StudyDayEntity>)

    @Query("SELECT * FROM study_days WHERE studyPlanId = :planId ORDER BY epochDay")
    fun observeDays(planId: Long): Flow<List<StudyDayEntity>>

    @Update
    suspend fun updateDay(day: StudyDayEntity)
}
