package com.certistep.core.database.seed

import kotlinx.serialization.Serializable

/** DTOs que reflejan 1:1 la forma de los JSON en assets/seed/ (regla 36). */

@Serializable
data class GrammarTopicDto(
    val name: String,
    val level: String,
    val usage: String,
    val structureAffirmative: String? = null,
    val structureNegative: String? = null,
    val structureInterrogative: String? = null,
    val examples: List<String> = emptyList(),
    val keywords: List<String> = emptyList(),
    val commonErrors: String? = null,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String,
    val reviewRequired: Boolean = false,
    val reviewNote: String? = null
)

@Serializable
data class GrammarSeedFile(val topics: List<GrammarTopicDto>)

@Serializable
data class VocabularyItemDto(
    val englishTerm: String,
    val spanishTranslation: String,
    val level: String = "UNSPECIFIED",
    val example: String? = null,
    val partOfSpeech: String? = null,
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList(),
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String,
    val categories: List<String> = emptyList()
)

@Serializable
data class VocabularyCategoryDto(val name: String, val part: String = "General")

@Serializable
data class VocabularySeedFile(
    val categories: List<VocabularyCategoryDto>,
    val items: List<VocabularyItemDto>
)

@Serializable
data class QuestionDto(
    val localNumber: Int? = null,
    val globalIndex: Int = 0,
    val promptText: String,
    val options: List<String> = emptyList(),
    val imageRef: String? = null,
    val audioRef: String? = null,
    val correctAnswer: String? = null,
    val explanation: String? = null,
    val minWords: Int? = null,
    val maxWords: Int? = null,
    val prepSeconds: Int? = null,
    val recordSeconds: Int? = null
)

@Serializable
data class ExerciseDto(
    val title: String,
    val skill: String,
    val topicName: String? = null,
    val exerciseType: String,
    val level: String? = null,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePageStart: Int? = null,
    val sourcePageEnd: Int? = null,
    val hasAnswerKey: Boolean = true,
    val questions: List<QuestionDto> = emptyList()
)

@Serializable
data class ExerciseSeedFile(val exercises: List<ExerciseDto>)

@Serializable
data class LexicalItemDto(
    val text: String,
    val meaning: String,
    val formalEquivalent: String? = null,
    val example: String? = null,
    val level: String = "EXTRA",
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

@Serializable
data class LexicalSeedFile(
    val phrasalVerbs: List<LexicalItemDto> = emptyList(),
    val idioms: List<LexicalItemDto> = emptyList()
)

@Serializable
data class ConnectorDto(
    val phrase: String,
    val spanish: String? = null,
    val function: String,
    val register: String? = null,
    val formalEquivalent: String? = null,
    val example: String? = null,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

@Serializable
data class ConnectorSeedFile(val connectors: List<ConnectorDto>)

@Serializable
data class ExamPhraseDto(
    val englishPhrase: String,
    val spanishTranslation: String,
    val examTaskType: String,
    val category: String? = null,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

@Serializable
data class ExamPhraseSeedFile(val phrases: List<ExamPhraseDto>)

@Serializable
data class ExternalResourceDto(
    val label: String,
    val url: String,
    val category: String,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String? = null
)

@Serializable
data class ExternalResourceSeedFile(val resources: List<ExternalResourceDto>)
