package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.certistep.core.database.entity.MistakeEntity
import com.certistep.core.database.entity.ProgressEntity
import com.certistep.core.database.entity.ReviewItemEntity
import com.certistep.core.database.entity.UserProfileEntity
import com.certistep.core.model.ReviewContentType
import com.certistep.core.model.SkillType
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: UserProfileEntity)

    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observeProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getProfile(): UserProfileEntity?
}

@Dao
interface MistakeDao {
    @Insert
    suspend fun insert(mistake: MistakeEntity): Long

    @Update
    suspend fun update(mistake: MistakeEntity)

    @Query("SELECT * FROM mistakes WHERE userId = :userId ORDER BY date DESC")
    fun observeAll(userId: Long = 1L): Flow<List<MistakeEntity>>

    @Query("SELECT * FROM mistakes WHERE userId = :userId AND category = :category ORDER BY date DESC")
    fun observeByCategory(category: SkillType, userId: Long = 1L): Flow<List<MistakeEntity>>

    @Query("SELECT COUNT(*) FROM mistakes WHERE userId = :userId")
    fun observePendingCount(userId: Long = 1L): Flow<Int>
}

@Dao
interface ReviewItemDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: ReviewItemEntity): Long

    @Update
    suspend fun update(item: ReviewItemEntity)

    @Query("SELECT * FROM review_items WHERE userId = :userId AND nextReviewAt <= :now ORDER BY nextReviewAt")
    suspend fun getDue(now: Long, userId: Long = 1L): List<ReviewItemEntity>

    @Query("SELECT * FROM review_items WHERE userId = :userId AND contentType = :type AND contentId = :contentId LIMIT 1")
    suspend fun find(type: ReviewContentType, contentId: Long, userId: Long = 1L): ReviewItemEntity?

    @Query("SELECT COUNT(*) FROM review_items WHERE userId = :userId AND nextReviewAt <= :now")
    fun observeDueCount(now: Long, userId: Long = 1L): Flow<Int>

    @Query("SELECT COUNT(*) FROM review_items WHERE userId = :userId AND contentType = :type")
    fun observeReviewedCount(type: ReviewContentType, userId: Long = 1L): Flow<Int>
}

@Dao
interface ProgressDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: ProgressEntity)

    @Query("SELECT * FROM progress WHERE userId = :userId AND skill = :skill AND topicName IS NULL LIMIT 1")
    suspend fun getSkillProgress(skill: SkillType, userId: Long = 1L): ProgressEntity?

    @Query("SELECT * FROM progress WHERE userId = :userId ORDER BY skill")
    fun observeAll(userId: Long = 1L): Flow<List<ProgressEntity>>
}
