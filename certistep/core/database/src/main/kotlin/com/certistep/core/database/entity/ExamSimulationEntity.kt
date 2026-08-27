package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Una sesión de Full Mock Exam (regla 24). `finishedAt` null mientras está en curso. */
@Entity(tableName = "exam_simulations")
data class ExamSimulationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long = 1L,
    val startedAt: Long,
    val finishedAt: Long? = null,
    val coreCorrect: Int = 0,
    val coreTotal: Int = 0,
    val readingCorrect: Int = 0,
    val readingTotal: Int = 0,
    val writingCompleted: Int = 0,
    val speakingCompleted: Int = 0
)
