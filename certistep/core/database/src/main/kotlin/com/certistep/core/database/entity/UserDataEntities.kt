package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.certistep.core.model.CefrLevel
import com.certistep.core.model.ContentLevel
import com.certistep.core.model.ReviewContentType
import com.certistep.core.model.ReviewState
import com.certistep.core.model.SkillType

/** Una sola fila por dispositivo en esta primera fase (single-user local, regla 45). */
@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Long = 1L,
    val name: String? = null,
    val currentLevel: CefrLevel? = null,
    val targetLevel: CefrLevel = CefrLevel.B1,
    val examDateEpochDay: Long? = null,
    val dailyMinutesAvailable: Int = 15,
    val createdAt: Long,
    val lastStudyEpochDay: Long? = null,
    val streakDays: Int = 0,
    /** XP acumulada (regla 27) — el nivel de gamificación se deriva de este valor, no se persiste aparte. */
    val totalXp: Int = 0
)

/** Error Notebook (regla 18). */
@Entity(tableName = "mistakes")
data class MistakeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val questionId: Long? = null,
    val promptText: String,
    val userAnswer: String,
    val correctAnswer: String? = null,
    val explanation: String? = null,
    val category: SkillType,
    val level: ContentLevel? = null,
    val date: Long,
    val errorCount: Int = 1
)

/** Motor de repetición espaciada (regla 15) — un elemento por concepto (tema de gramática,
 * ítem de vocabulario o pregunta fallada), con parámetros al estilo SM-2 simplificado. */
@Entity(tableName = "review_items")
data class ReviewItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val contentType: ReviewContentType,
    val contentId: Long,
    val state: ReviewState = ReviewState.NEW,
    val easeFactor: Double = 2.5,
    val intervalDays: Int = 0,
    val nextReviewAt: Long,
    val lastReviewedAt: Long? = null
)

/** Dominio agregado por skill/tema (regla 19), usado por el Dashboard y el sistema de recomendaciones. */
@Entity(tableName = "progress")
data class ProgressEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val skill: SkillType,
    val topicName: String? = null,
    val questionsAnswered: Int = 0,
    val correctAnswers: Int = 0,
    val masteryPercent: Int = 0,
    val lastUpdated: Long
)
