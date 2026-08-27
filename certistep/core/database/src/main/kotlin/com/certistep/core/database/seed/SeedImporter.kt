package com.certistep.core.database.seed

import android.content.Context
import com.certistep.core.database.CertistepDatabase
import dagger.hilt.android.qualifiers.ApplicationContext
import com.certistep.core.database.entity.ConnectorEntity
import com.certistep.core.database.entity.ExamPhraseEntity
import com.certistep.core.database.entity.ExerciseEntity
import com.certistep.core.database.entity.ExternalResourceEntity
import com.certistep.core.database.entity.GrammarTopicEntity
import com.certistep.core.database.entity.IdiomEntity
import com.certistep.core.database.entity.PhrasalVerbEntity
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.database.entity.VocabularyCategoryEntity
import com.certistep.core.database.entity.VocabularyItemCategoryCrossRef
import com.certistep.core.database.entity.VocabularyItemEntity
import com.certistep.core.model.ContentLevel
import com.certistep.core.model.Difficulty
import com.certistep.core.model.ExerciseType
import com.certistep.core.model.SkillType
import kotlinx.serialization.json.Json
import javax.inject.Inject

/**
 * Puebla Room a partir de los JSON de `assets/seed/` en el primer arranque (regla 36).
 * Nunca reprocesa el PDF en el dispositivo — los JSON se generan a partir de las extracciones
 * en docs/content-analysis/ (regla 38: evita cualquier redistribución del PDF original).
 */
class SeedImporter @Inject constructor(
    @ApplicationContext private val context: Context,
    private val database: CertistepDatabase
) {
    private val json = Json { ignoreUnknownKeys = true }

    suspend fun importIfNeeded() {
        if (database.grammarDao().count() > 0) return
        importGrammar()
        importVocabulary()
        importLexicalResources()
        importConnectors()
        importExamPhrases()
        importExternalResources()
        importExercises("seed/reading_exercises.json")
        importExercises("seed/writing_exercises.json")
        importExercises("seed/speaking_exercises.json")
        importExercises("seed/listening_exercises.json")
        importExercises("seed/grammar_exercises.json")
    }

    private fun readAsset(path: String): String =
        context.assets.open(path).bufferedReader().use { it.readText() }

    private suspend fun importGrammar() {
        val file = json.decodeFromString(GrammarSeedFile.serializer(), readAsset("seed/grammar.json"))
        val entities = file.topics.map {
            GrammarTopicEntity(
                name = it.name,
                level = ContentLevel.valueOf(it.level),
                usage = it.usage,
                structureAffirmative = it.structureAffirmative,
                structureNegative = it.structureNegative,
                structureInterrogative = it.structureInterrogative,
                examples = it.examples,
                keywords = it.keywords,
                commonErrors = it.commonErrors,
                sourceDocument = it.sourceDocument,
                sourceSection = it.sourceSection,
                sourcePage = it.sourcePage,
                reviewRequired = it.reviewRequired,
                reviewNote = it.reviewNote
            )
        }
        database.grammarDao().insertAll(entities)
    }

    private suspend fun importVocabulary() {
        val file = json.decodeFromString(VocabularySeedFile.serializer(), readAsset("seed/vocabulary.json"))
        val dao = database.vocabularyDao()

        val categoryIds = mutableMapOf<String, Long>()
        file.categories.forEachIndexed { index, dto ->
            val ids = dao.insertCategories(listOf(VocabularyCategoryEntity(name = dto.name, part = dto.part)))
            categoryIds[dto.name] = ids.first()
        }

        val itemIds = dao.insertItems(
            file.items.map {
                VocabularyItemEntity(
                    englishTerm = it.englishTerm,
                    spanishTranslation = it.spanishTranslation,
                    level = runCatching { ContentLevel.valueOf(it.level) }.getOrDefault(ContentLevel.UNSPECIFIED),
                    example = it.example,
                    partOfSpeech = it.partOfSpeech,
                    synonyms = it.synonyms,
                    antonyms = it.antonyms,
                    sourceDocument = it.sourceDocument,
                    sourceSection = it.sourceSection,
                    sourcePage = it.sourcePage
                )
            }
        )

        val crossRefs = file.items.zip(itemIds).flatMap { (dto, itemId) ->
            dto.categories.mapNotNull { categoryName ->
                categoryIds[categoryName]?.let { categoryId -> VocabularyItemCategoryCrossRef(itemId, categoryId) }
            }
        }
        dao.insertCrossRefs(crossRefs)
    }

    private suspend fun importLexicalResources() {
        val file = json.decodeFromString(LexicalSeedFile.serializer(), readAsset("seed/lexical_resources.json"))
        val dao = database.lexicalResourceDao()
        dao.insertPhrasalVerbs(
            file.phrasalVerbs.map {
                PhrasalVerbEntity(
                    verb = it.text,
                    meaning = it.meaning,
                    formalEquivalent = it.formalEquivalent,
                    example = it.example,
                    level = runCatching { ContentLevel.valueOf(it.level) }.getOrDefault(ContentLevel.EXTRA),
                    sourceDocument = it.sourceDocument,
                    sourceSection = it.sourceSection,
                    sourcePage = it.sourcePage
                )
            }
        )
        dao.insertIdioms(
            file.idioms.map {
                IdiomEntity(
                    phrase = it.text,
                    meaning = it.meaning,
                    example = it.example,
                    level = runCatching { ContentLevel.valueOf(it.level) }.getOrDefault(ContentLevel.EXTRA),
                    sourceDocument = it.sourceDocument,
                    sourceSection = it.sourceSection,
                    sourcePage = it.sourcePage
                )
            }
        )
    }

    private suspend fun importConnectors() {
        val file = json.decodeFromString(ConnectorSeedFile.serializer(), readAsset("seed/connectors.json"))
        database.lexicalResourceDao().insertConnectors(
            file.connectors.map {
                ConnectorEntity(
                    phrase = it.phrase,
                    spanish = it.spanish,
                    function = it.function,
                    register = it.register,
                    formalEquivalent = it.formalEquivalent,
                    example = it.example,
                    sourceDocument = it.sourceDocument,
                    sourceSection = it.sourceSection,
                    sourcePage = it.sourcePage
                )
            }
        )
    }

    private suspend fun importExamPhrases() {
        val file = json.decodeFromString(ExamPhraseSeedFile.serializer(), readAsset("seed/exam_phrases.json"))
        database.lexicalResourceDao().insertExamPhrases(
            file.phrases.map {
                ExamPhraseEntity(
                    englishPhrase = it.englishPhrase,
                    spanishTranslation = it.spanishTranslation,
                    examTaskType = it.examTaskType,
                    category = it.category,
                    sourceDocument = it.sourceDocument,
                    sourceSection = it.sourceSection,
                    sourcePage = it.sourcePage
                )
            }
        )
    }

    private suspend fun importExternalResources() {
        val file = json.decodeFromString(ExternalResourceSeedFile.serializer(), readAsset("seed/external_resources.json"))
        database.lexicalResourceDao().insertExternalResources(
            file.resources.map {
                ExternalResourceEntity(
                    label = it.label,
                    url = it.url,
                    category = it.category,
                    sourceDocument = it.sourceDocument,
                    sourceSection = it.sourceSection,
                    sourcePage = it.sourcePage
                )
            }
        )
    }

    private suspend fun importExercises(assetPath: String) {
        val file = json.decodeFromString(ExerciseSeedFile.serializer(), readAsset(assetPath))
        val dao = database.exerciseDao()
        file.exercises.forEach { exerciseDto ->
            val exerciseId = dao.insertExercises(
                listOf(
                    ExerciseEntity(
                        title = exerciseDto.title,
                        skill = SkillType.valueOf(exerciseDto.skill),
                        topicName = exerciseDto.topicName,
                        exerciseType = ExerciseType.valueOf(exerciseDto.exerciseType),
                        level = exerciseDto.level?.let { ContentLevel.valueOf(it) },
                        difficulty = Difficulty.MEDIUM,
                        sourceDocument = exerciseDto.sourceDocument,
                        sourceSection = exerciseDto.sourceSection,
                        sourcePageStart = exerciseDto.sourcePageStart,
                        sourcePageEnd = exerciseDto.sourcePageEnd,
                        hasAnswerKey = exerciseDto.hasAnswerKey,
                        questionCount = exerciseDto.questions.size
                    )
                )
            ).first()

            dao.insertQuestions(
                exerciseDto.questions.map { q ->
                    QuestionEntity(
                        exerciseId = exerciseId,
                        localNumber = q.localNumber,
                        globalIndex = q.globalIndex,
                        promptText = q.promptText,
                        options = q.options,
                        imageRef = q.imageRef,
                        audioRef = q.audioRef,
                        correctAnswer = q.correctAnswer,
                        explanation = q.explanation,
                        minWords = q.minWords,
                        maxWords = q.maxWords,
                        prepSeconds = q.prepSeconds,
                        recordSeconds = q.recordSeconds
                    )
                }
            )
        }
    }
}
