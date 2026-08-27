package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Borrador/versión final de la respuesta del usuario a un prompt de Writing (regla 11).
 * Una fila por autoguardado explícito — la más reciente por `questionId` es el "borrador actual";
 * el conjunto completo por usuario alimenta la pantalla de historial.
 */
@Entity(
    tableName = "writing_attempts",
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
data class WritingAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: Long,
    val userId: Long = 1L,
    val text: String,
    val wordCount: Int,
    val startedAt: Long,
    val savedAt: Long,
    /** Reservado para retroalimentación de IA futura (regla 11/46) — siempre null en esta fase,
     * y si se rellena algún día debe mostrarse como "AI TRAINING FEEDBACK", nunca como corrección oficial. */
    val aiTrainingFeedback: String? = null
)
