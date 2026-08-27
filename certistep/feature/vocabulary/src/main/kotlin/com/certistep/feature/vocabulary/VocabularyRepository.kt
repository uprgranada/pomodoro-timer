package com.certistep.feature.vocabulary

import com.certistep.core.common.SpacedRepetitionScheduler
import com.certistep.core.common.SpacedRepetitionState
import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.XpAwarder
import com.certistep.core.database.dao.ReviewItemDao
import com.certistep.core.database.dao.VocabularyDao
import com.certistep.core.database.entity.ReviewItemEntity
import com.certistep.core.database.entity.VocabularyCategoryEntity
import com.certistep.core.database.entity.VocabularyItemEntity
import com.certistep.core.model.ReviewContentType
import com.certistep.core.model.ReviewRating
import kotlinx.coroutines.flow.Flow
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class VocabularyRepository @Inject constructor(
    private val vocabularyDao: VocabularyDao,
    private val reviewItemDao: ReviewItemDao,
    private val studyActivityRecorder: StudyActivityRecorder,
    private val xpAwarder: XpAwarder
) {
    fun observeCategories(): Flow<List<VocabularyCategoryEntity>> = vocabularyDao.observeCategories()

    fun observeItemsByCategory(categoryId: Long): Flow<List<VocabularyItemEntity>> =
        vocabularyDao.observeItemsByCategory(categoryId)

    fun observeAllItems(): Flow<List<VocabularyItemEntity>> = vocabularyDao.observeAllItems()

    /** Aplica la valoración de la flashcard (❌/🤔/✅, regla 14) vía SM-2 simplificado (regla 15). */
    suspend fun rateItem(itemId: Long, rating: ReviewRating) {
        studyActivityRecorder.recordToday()
        xpAwarder.award(XP_PER_FLASHCARD_REVIEW)
        val now = System.currentTimeMillis()
        val existing = reviewItemDao.find(ReviewContentType.VOCABULARY_ITEM, itemId)
        val currentState = SpacedRepetitionState(
            easeFactor = existing?.easeFactor ?: 2.5,
            intervalDays = existing?.intervalDays ?: 0,
            state = existing?.state ?: com.certistep.core.model.ReviewState.NEW
        )
        val next = SpacedRepetitionScheduler.next(currentState, rating)
        val nextReviewAt = now + TimeUnit.DAYS.toMillis(next.intervalDays.toLong())

        reviewItemDao.upsert(
            ReviewItemEntity(
                id = existing?.id ?: 0,
                contentType = ReviewContentType.VOCABULARY_ITEM,
                contentId = itemId,
                state = next.state,
                easeFactor = next.easeFactor,
                intervalDays = next.intervalDays,
                nextReviewAt = nextReviewAt,
                lastReviewedAt = now
            )
        )
    }

    private companion object {
        const val XP_PER_FLASHCARD_REVIEW = 5
    }
}
