package com.certistep.feature.studyplan

import com.certistep.core.common.StudyPlanGenerator
import com.certistep.core.database.dao.StudyPlanDao
import com.certistep.core.database.entity.StudyDayEntity
import com.certistep.core.database.entity.StudyPlanEntity
import com.certistep.core.model.CefrLevel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class StudyPlanRepository @Inject constructor(
    private val studyPlanDao: StudyPlanDao
) {
    fun observePlan(): Flow<StudyPlanEntity?> = studyPlanDao.observeCurrentPlan()

    fun observeDays(planId: Long): Flow<List<StudyDayEntity>> = studyPlanDao.observeDays(planId)

    suspend fun createPlan(
        currentLevel: CefrLevel,
        targetLevel: CefrLevel,
        todayEpochDay: Long,
        examDateEpochDay: Long,
        dailyMinutes: Int
    ) {
        studyPlanDao.deletePlans()
        val planId = studyPlanDao.upsertPlan(
            StudyPlanEntity(
                currentLevel = currentLevel,
                targetLevel = targetLevel,
                examDateEpochDay = examDateEpochDay,
                dailyMinutes = dailyMinutes,
                createdAt = System.currentTimeMillis()
            )
        )
        val totalDays = (examDateEpochDay - todayEpochDay).toInt()
        val generated = StudyPlanGenerator.generate(totalDays, dailyMinutes)
        studyPlanDao.insertDays(
            generated.map { day ->
                StudyDayEntity(
                    studyPlanId = planId,
                    epochDay = todayEpochDay + day.dayOffset,
                    phase = day.phase,
                    plannedActivities = day.activities
                )
            }
        )
    }

    suspend fun toggleCompleted(day: StudyDayEntity) {
        studyPlanDao.updateDay(day.copy(completed = !day.completed))
    }

    suspend fun resetPlan() {
        studyPlanDao.deletePlans()
    }
}
