package com.certistep.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.certistep.core.model.ContentLevel

/**
 * Contenido documental sembrado desde JSON (regla 36). Todos llevan trazabilidad de fuente
 * (regla 37) y un flag opcional `reviewRequired` para el contenido marcado como incompleto,
 * contradictorio o ambiguo en el PDF original (regla 66) — nunca se corrige en silencio.
 */
@Entity(tableName = "grammar_topics")
data class GrammarTopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val level: ContentLevel,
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

@Entity(tableName = "vocabulary_categories")
data class VocabularyCategoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val part: String
)

@Entity(tableName = "vocabulary_items")
data class VocabularyItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val englishTerm: String,
    val spanishTranslation: String,
    val level: ContentLevel = ContentLevel.UNSPECIFIED,
    val example: String? = null,
    val partOfSpeech: String? = null,
    val synonyms: List<String> = emptyList(),
    val antonyms: List<String> = emptyList(),
    val audioRef: String? = null,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

@Entity(
    tableName = "vocabulary_item_category_cross_ref",
    primaryKeys = ["itemId", "categoryId"],
    foreignKeys = [
        ForeignKey(entity = VocabularyItemEntity::class, parentColumns = ["id"], childColumns = ["itemId"]),
        ForeignKey(entity = VocabularyCategoryEntity::class, parentColumns = ["id"], childColumns = ["categoryId"])
    ],
    indices = [Index("categoryId")]
)
data class VocabularyItemCategoryCrossRef(
    val itemId: Long,
    val categoryId: Long
)

@Entity(tableName = "phrasal_verbs")
data class PhrasalVerbEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val verb: String,
    val meaning: String,
    val formalEquivalent: String? = null,
    val example: String? = null,
    val level: ContentLevel = ContentLevel.EXTRA,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

@Entity(tableName = "idioms")
data class IdiomEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val phrase: String,
    val meaning: String,
    val example: String? = null,
    val level: ContentLevel = ContentLevel.EXTRA,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

@Entity(tableName = "connectors")
data class ConnectorEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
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

/** Frases funcionales de examen (p.ej. "comparar imágenes" en Speaking Part 2/3) — no son vocabulario léxico 1:1. */
@Entity(tableName = "exam_phrases")
data class ExamPhraseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val englishPhrase: String,
    val spanishTranslation: String,
    val examTaskType: String,
    val category: String? = null,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String
)

/** Enlaces externos citados en los documentos fuente (p.ej. p.84-87 del Workbook) que no traen
 * contenido descargable/reproducible propio — se guarda la URL real para que el usuario pueda
 * abrirlos, no se intenta reproducir su contenido dentro de la app. */
@Entity(tableName = "external_resources")
data class ExternalResourceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val label: String,
    val url: String,
    val category: String,
    val sourceDocument: String,
    val sourceSection: String,
    val sourcePage: String? = null
)
