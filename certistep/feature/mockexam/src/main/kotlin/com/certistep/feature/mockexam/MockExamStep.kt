package com.certistep.feature.mockexam

import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.SkillType

sealed interface MockExamStep {
    val skill: SkillType

    data class Closed(
        override val skill: SkillType,
        val exerciseId: Long,
        val question: QuestionEntity
    ) : MockExamStep

    data class Order(
        override val skill: SkillType,
        val exerciseId: Long,
        val questions: List<QuestionEntity>
    ) : MockExamStep

    data class Writing(
        override val skill: SkillType,
        val question: QuestionEntity
    ) : MockExamStep

    data class Speaking(
        override val skill: SkillType,
        val question: QuestionEntity
    ) : MockExamStep
}
