package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.certistep.core.model.ContentLevel
import com.certistep.core.model.Difficulty
import com.certistep.core.model.ExerciseType
import com.certistep.core.model.SkillType

@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val skill: SkillType,
    val topicName: String? = null,
    val exerciseType: ExerciseType,
    val level: ContentLevel? = null,
    val difficulty: Difficulty = Difficulty.MEDIUM,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePageStart: Int? = null,
    val sourcePageEnd: Int? = null,
    /** Falso cuando la fuente no trae respuesta correcta (p.ej. Speaking/Writing abiertos, o el
     * bloque de Grammar del Workbook cuya answer key está vacía — ver docs/content-analysis). */
    val hasAnswerKey: Boolean = true,
    val questionCount: Int = 0
)

@Entity(
    tableName = "questions",
    foreignKeys = [
        ForeignKey(
            entity = ExerciseEntity::class,
            parentColumns = ["id"],
            childColumns = ["exerciseId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("exerciseId")]
)
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseId: Long,
    val localNumber: Int? = null,
    val globalIndex: Int = 0,
    val promptText: String,
    val options: List<String> = emptyList(),
    val imageRef: String? = null,
    val audioRef: String? = null,
    val correctAnswer: String? = null,
    val explanation: String? = null,
    val difficulty: Difficulty = Difficulty.MEDIUM,
    /** Objetivo de palabras para preguntas tipo WRITING (regla 11); null para el resto de tipos. */
    val minWords: Int? = null,
    val maxWords: Int? = null,
    /** Tiempos reales de preparación/grabación para preguntas tipo SPEAKING (regla 7), en segundos. */
    val prepSeconds: Int? = null,
    val recordSeconds: Int? = null
)

@Entity(
    tableName = "answers",
    foreignKeys = [
        ForeignKey(
            entity = QuestionEntity::class,
            parentColumns = ["id"],
            childColumns = ["questionId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("questionId")]
)
data class AnswerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: Long,
    val userId: Long = 1L,
    val userAnswer: String,
    val isCorrect: Boolean,
    val answeredAt: Long,
    val timeSpentSeconds: Int = 0
)
