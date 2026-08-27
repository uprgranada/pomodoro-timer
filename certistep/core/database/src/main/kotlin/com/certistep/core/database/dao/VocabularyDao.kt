package com.certistep.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.certistep.core.database.entity.ConnectorEntity
import com.certistep.core.database.entity.ExamPhraseEntity
import com.certistep.core.database.entity.ExternalResourceEntity
import com.certistep.core.database.entity.IdiomEntity
import com.certistep.core.database.entity.PhrasalVerbEntity
import com.certistep.core.database.entity.VocabularyCategoryEntity
import com.certistep.core.database.entity.VocabularyItemCategoryCrossRef
import com.certistep.core.database.entity.VocabularyItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VocabularyDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCategories(categories: List<VocabularyCategoryEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItems(items: List<VocabularyItemEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrossRefs(crossRefs: List<VocabularyItemCategoryCrossRef>)

    @Query("SELECT * FROM vocabulary_categories ORDER BY name")
    fun observeCategories(): Flow<List<VocabularyCategoryEntity>>

    @Query("SELECT * FROM vocabulary_items ORDER BY englishTerm")
    fun observeAllItems(): Flow<List<VocabularyItemEntity>>

    @Query(
        """
        SELECT vi.* FROM vocabulary_items vi
        INNER JOIN vocabulary_item_category_cross_ref x ON x.itemId = vi.id
        WHERE x.categoryId = :categoryId
        ORDER BY vi.englishTerm
        """
    )
    fun observeItemsByCategory(categoryId: Long): Flow<List<VocabularyItemEntity>>

    @Query("SELECT COUNT(*) FROM vocabulary_items")
    suspend fun countItems(): Int

    @Query("SELECT * FROM vocabulary_items WHERE englishTerm LIKE '%' || :query || '%' OR spanishTranslation LIKE '%' || :query || '%'")
    suspend fun search(query: String): List<VocabularyItemEntity>
}

@Dao
interface LexicalResourceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhrasalVerbs(items: List<PhrasalVerbEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIdioms(items: List<IdiomEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertConnectors(items: List<ConnectorEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExamPhrases(items: List<ExamPhraseEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExternalResources(items: List<ExternalResourceEntity>)

    @Query("SELECT * FROM phrasal_verbs ORDER BY verb")
    fun observePhrasalVerbs(): Flow<List<PhrasalVerbEntity>>

    @Query("SELECT * FROM idioms ORDER BY phrase")
    fun observeIdioms(): Flow<List<IdiomEntity>>

    @Query("SELECT * FROM connectors ORDER BY function, phrase")
    fun observeConnectors(): Flow<List<ConnectorEntity>>

    @Query("SELECT * FROM exam_phrases WHERE examTaskType = :taskType ORDER BY category")
    fun observeExamPhrasesByTask(taskType: String): Flow<List<ExamPhraseEntity>>

    @Query("SELECT * FROM external_resources ORDER BY category, label")
    fun observeExternalResources(): Flow<List<ExternalResourceEntity>>

    @Query("SELECT COUNT(*) FROM phrasal_verbs")
    suspend fun countPhrasalVerbs(): Int
}
