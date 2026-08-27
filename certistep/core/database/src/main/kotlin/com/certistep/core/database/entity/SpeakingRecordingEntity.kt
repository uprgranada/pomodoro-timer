package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Grabación local de una respuesta de Speaking (regla 7/45). El audio se guarda únicamente en
 * almacenamiento interno de la app — nunca se sube a ningún servidor.
 */
@Entity(
    tableName = "speaking_recordings",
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
data class SpeakingRecordingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val questionId: Long,
    val filePath: String,
    val durationSeconds: Int,
    val createdAt: Long,
    /** Autoevaluación 1-5 del propio usuario (regla 8) — nunca una puntuación oficial APTIS. */
    val selfRating: Int? = null
)
