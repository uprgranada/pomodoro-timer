package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.certistep.core.database.entity.GrammarTopicEntity
import com.certistep.core.model.ContentLevel
import kotlinx.coroutines.flow.Flow

@Dao
interface GrammarDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(topics: List<GrammarTopicEntity>)

    @Query("SELECT * FROM grammar_topics ORDER BY level, name")
    fun observeAll(): Flow<List<GrammarTopicEntity>>

    @Query("SELECT * FROM grammar_topics WHERE level = :level ORDER BY name")
    fun observeByLevel(level: ContentLevel): Flow<List<GrammarTopicEntity>>

    @Query("SELECT * FROM grammar_topics WHERE id = :id")
    suspend fun getById(id: Long): GrammarTopicEntity?

    @Query("SELECT * FROM grammar_topics WHERE name LIKE '%' || :query || '%' OR usage LIKE '%' || :query || '%'")
    suspend fun search(query: String): List<GrammarTopicEntity>

    @Query("SELECT COUNT(*) FROM grammar_topics")
    suspend fun count(): Int
}
