package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.certistep.core.model.CefrLevel

/** Plan de estudio del usuario (regla 25) — una sola fila activa por usuario en esta fase. */
@Entity(tableName = "study_plans")
data class StudyPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val currentLevel: CefrLevel,
    val targetLevel: CefrLevel,
    val examDateEpochDay: Long,
    val dailyMinutes: Int,
    val createdAt: Long
)

/** Un día del calendario del plan (regla 26). `completed` se marca manualmente por el usuario;
 * el resto de estados (Pendiente/En progreso/Retrasado) se derivan de la fecha en tiempo de lectura. */
@Entity(
    tableName = "study_days",
    foreignKeys = [
        ForeignKey(
            entity = StudyPlanEntity::class,
            parentColumns = ["id"],
            childColumns = ["studyPlanId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("studyPlanId")]
)
data class StudyDayEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val studyPlanId: Long,
    val epochDay: Long,
    val phase: String,
    val plannedActivities: String,
    val completed: Boolean = false
)
