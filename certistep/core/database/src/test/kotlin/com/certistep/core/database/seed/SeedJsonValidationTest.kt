package com.certistep.core.database.seed

import kotlinx.serialization.json.Json
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Valida que los JSON de `assets/seed/` (regla 36) son sintácticamente correctos y no están
 * vacíos, sin necesidad de un entorno Android — así un typo en un seed rompe el build ya en CI/JVM.
 */
class SeedJsonValidationTest {

    private val json = Json { ignoreUnknownKeys = true }
    private val seedDir = File("src/main/assets/seed")

    private fun readSeed(fileName: String): String = File(seedDir, fileName).readText()

    @Test
    fun grammarSeed_parsesAndIsNotEmpty() {
        val file = json.decodeFromString(GrammarSeedFile.serializer(), readSeed("grammar.json"))
        assertTrue(file.topics.isNotEmpty())
        file.topics.forEach {
            assertTrue(it.sourceDocument.isNotBlank())
            assertTrue(it.sourcePage.isNotBlank())
        }
    }

    @Test
    fun vocabularySeed_parsesAndIsNotEmpty() {
        val file = json.decodeFromString(VocabularySeedFile.serializer(), readSeed("vocabulary.json"))
        assertTrue(file.categories.isNotEmpty())
        assertTrue(file.items.isNotEmpty())
        val categoryNames = file.categories.map { it.name }.toSet()
        file.items.forEach { item ->
            item.categories.forEach {
                assertTrue("Categoría '$it' referenciada por '${item.englishTerm}' no existe en categories[]", it in categoryNames)
            }
        }
    }

    @Test
    fun lexicalResourcesSeed_parses() {
        val file = json.decodeFromString(LexicalSeedFile.serializer(), readSeed("lexical_resources.json"))
        assertTrue(file.phrasalVerbs.isNotEmpty())
        assertTrue(file.idioms.isNotEmpty())
    }

    @Test
    fun connectorsSeed_parses() {
        val file = json.decodeFromString(ConnectorSeedFile.serializer(), readSeed("connectors.json"))
        assertTrue(file.connectors.isNotEmpty())
    }

    @Test
    fun examPhrasesSeed_parses() {
        val file = json.decodeFromString(ExamPhraseSeedFile.serializer(), readSeed("exam_phrases.json"))
        assertTrue(file.phrases.isNotEmpty())
    }

    @Test
    fun externalResourcesSeed_parsesAndUrlsAreWellFormed() {
        val file = json.decodeFromString(ExternalResourceSeedFile.serializer(), readSeed("external_resources.json"))
        assertTrue(file.resources.isNotEmpty())
        file.resources.forEach { resource ->
            assertTrue("Resource '${resource.label}' has a blank URL", resource.url.isNotBlank())
            assertTrue(
                "Resource '${resource.label}' URL doesn't look like http(s): ${resource.url}",
                resource.url.startsWith("http://") || resource.url.startsWith("https://")
            )
        }
    }

    @Test
    fun readingExercisesSeed_parsesAndQuestionCountsAreConsistent() {
        val file = json.decodeFromString(ExerciseSeedFile.serializer(), readSeed("reading_exercises.json"))
        assertTrue(file.exercises.isNotEmpty())
        file.exercises.forEach { exercise ->
            assertTrue("Exercise '${exercise.title}' has no questions", exercise.questions.isNotEmpty())
        }
    }

    @Test
    fun speakingExercisesSeed_parsesAndHasNoAnswerKey() {
        val file = json.decodeFromString(ExerciseSeedFile.serializer(), readSeed("speaking_exercises.json"))
        assertTrue(file.exercises.isNotEmpty())
        val assetsRoot = File("src/main/assets")
        file.exercises.forEach { exercise ->
            assertTrue("Exercise '${exercise.title}' has no questions", exercise.questions.isNotEmpty())
            assertTrue("Speaking exercise '${exercise.title}' should not claim an answer key", !exercise.hasAnswerKey)
            exercise.questions.forEach {
                assertTrue("Question in '${exercise.title}' is missing a record duration", it.recordSeconds != null)
                it.imageRef?.let { ref ->
                    assertTrue("Image referenced by '${exercise.title}' does not exist: $ref", File(assetsRoot, ref).exists())
                }
            }
        }
        val imageExercises = file.exercises.filter { it.exerciseType == "IMAGE_DESCRIPTION" }
        assertTrue("Expected IMAGE_DESCRIPTION exercises to exist", imageExercises.isNotEmpty())
        imageExercises.forEach { exercise ->
            assertTrue(
                "IMAGE_DESCRIPTION exercise '${exercise.title}' should have an imageRef on every question",
                exercise.questions.all { !it.imageRef.isNullOrBlank() }
            )
        }
    }

    @Test
    fun listeningExercisesSeed_parsesAndAudioFilesExist() {
        val file = json.decodeFromString(ExerciseSeedFile.serializer(), readSeed("listening_exercises.json"))
        assertTrue(file.exercises.isNotEmpty())
        val assetsRoot = File("src/main/assets")
        file.exercises.forEach { exercise ->
            assertTrue("Exercise '${exercise.title}' has no questions", exercise.questions.isNotEmpty())
            assertTrue("Listening exercise '${exercise.title}' should not claim an answer key", !exercise.hasAnswerKey)
            exercise.questions.forEach { q ->
                val audioRef = q.audioRef
                if (audioRef.isNullOrBlank()) {
                    // Only acceptable when the gap is a documented, honest source defect (e.g. a
                    // missing audio track in the material the user supplied) — never a silent omission.
                    assertTrue(
                        "Question '${q.promptText}' in '${exercise.title}' has no audioRef and no explanation documenting why",
                        !q.explanation.isNullOrBlank()
                    )
                } else {
                    val audioFile = File(assetsRoot, audioRef)
                    assertTrue("Audio file referenced by '${exercise.title}' does not exist: $audioRef", audioFile.exists())
                }
            }
        }
    }

    @Test
    fun grammarExercisesSeed_parsesAndHasAnswerKey() {
        val file = json.decodeFromString(ExerciseSeedFile.serializer(), readSeed("grammar_exercises.json"))
        assertTrue(file.exercises.isNotEmpty())
        var totalQuestions = 0
        file.exercises.forEach { exercise ->
            assertTrue("Exercise '${exercise.title}' has no questions", exercise.questions.isNotEmpty())
            assertTrue("Grammar exercise '${exercise.title}' should be CORE skill", exercise.skill == "CORE")
            assertTrue("Grammar exercise '${exercise.title}' should claim an answer key", exercise.hasAnswerKey)
            exercise.questions.forEach { q ->
                assertTrue("Question '${q.promptText}' in '${exercise.title}' has fewer than 2 options", q.options.size >= 2)
                assertTrue(
                    "Question '${q.promptText}' in '${exercise.title}' is missing a correctAnswer",
                    !q.correctAnswer.isNullOrBlank()
                )
                assertTrue(
                    "correctAnswer '${q.correctAnswer}' for '${q.promptText}' in '${exercise.title}' is not among its own options",
                    q.correctAnswer in q.options
                )
            }
            totalQuestions += exercise.questions.size
        }
        assertTrue("Expected all 184 Master Aptis Grammar questions, found $totalQuestions", totalQuestions == 184)
    }

    @Test
    fun writingExercisesSeed_parsesAndHasNoAnswerKey() {
        val file = json.decodeFromString(ExerciseSeedFile.serializer(), readSeed("writing_exercises.json"))
        assertTrue(file.exercises.isNotEmpty())
        file.exercises.forEach { exercise ->
            assertTrue("Exercise '${exercise.title}' has no questions", exercise.questions.isNotEmpty())
            assertTrue("Writing exercise '${exercise.title}' should not claim an answer key", !exercise.hasAnswerKey)
            exercise.questions.forEach {
                assertTrue("Question in '${exercise.title}' is missing a max word target", it.maxWords != null)
            }
        }
    }
}
