package com.certistep.core.database

import androidx.room.TypeConverter
import com.certistep.core.model.CefrLevel
import com.certistep.core.model.ContentLevel
import com.certistep.core.model.Difficulty
import com.certistep.core.model.ExerciseType
import com.certistep.core.model.ReviewContentType
import com.certistep.core.model.ReviewState
import com.certistep.core.model.SkillType
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/** Convierte los enums de core:model y listas simples a columnas primitivas de Room. */
class Converters {

    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun fromCefrLevel(value: CefrLevel?): String? = value?.name

    @TypeConverter
    fun toCefrLevel(value: String?): CefrLevel? = value?.let { CefrLevel.valueOf(it) }

    @TypeConverter
    fun fromContentLevel(value: ContentLevel): String = value.name

    @TypeConverter
    fun toContentLevel(value: String): ContentLevel = ContentLevel.valueOf(value)

    @TypeConverter
    fun fromSkillType(value: SkillType): String = value.name

    @TypeConverter
    fun toSkillType(value: String): SkillType = SkillType.valueOf(value)

    @TypeConverter
    fun fromExerciseType(value: ExerciseType): String = value.name

    @TypeConverter
    fun toExerciseType(value: String): ExerciseType = ExerciseType.valueOf(value)

    @TypeConverter
    fun fromDifficulty(value: Difficulty): String = value.name

    @TypeConverter
    fun toDifficulty(value: String): Difficulty = Difficulty.valueOf(value)

    @TypeConverter
    fun fromReviewState(value: ReviewState): String = value.name

    @TypeConverter
    fun toReviewState(value: String): ReviewState = ReviewState.valueOf(value)

    @TypeConverter
    fun fromReviewContentType(value: ReviewContentType): String = value.name

    @TypeConverter
    fun toReviewContentType(value: String): ReviewContentType = ReviewContentType.valueOf(value)

    private val stringListSerializer = ListSerializer(String.serializer())

    @TypeConverter
    fun fromStringList(value: List<String>?): String? = value?.let { json.encodeToString(stringListSerializer, it) }

    @TypeConverter
    fun toStringList(value: String?): List<String>? =
        value?.let { json.decodeFromString(stringListSerializer, it) }
}
