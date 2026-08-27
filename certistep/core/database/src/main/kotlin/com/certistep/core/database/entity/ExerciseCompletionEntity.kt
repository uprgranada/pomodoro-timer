package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.certistep.core.model.SkillType

/** Registro de que se ha terminado un ejercicio de preguntas cerradas, con su resultado agregado.
 * Alimenta logros como "Quiz perfecto" (regla 28) sin tener que recalcular sobre `answers` cada vez. */
@Entity(
    tableName = "exercise_completions",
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
data class ExerciseCompletionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val exerciseId: Long,
    val skill: SkillType,
    val correctCount: Int,
    val totalCount: Int,
    val completedAt: Long
)
