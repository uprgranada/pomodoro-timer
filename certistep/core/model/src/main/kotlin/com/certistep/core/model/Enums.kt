package com.certistep.core.model

/** Nivel CEFR/MCER que el usuario declara como actual u objetivo (regla 6 del proyecto). */
enum class CefrLevel {
    A1, A2, B1, B2, C
}

/**
 * Nivel tal como lo etiqueta realmente el material fuente. Essential Grammar agrupa B2 y C
 * bajo un único bloque "B2/C", y añade un bloque "Extras" (phrasal verbs, idioms, connectors,
 * resumen de tiempos) que no pertenece a ningún nivel CEFR concreto — ver docs/content-analysis.
 */
enum class ContentLevel {
    A1, A2, B1, B2C, EXTRA, UNSPECIFIED
}

/** Las 5 áreas del examen APTIS (regla 4). */
enum class SkillType {
    SPEAKING, LISTENING, READING, WRITING, CORE
}

/** Tipos de pregunta soportados por el Question Engine (regla 57). */
enum class ExerciseType {
    MULTIPLE_CHOICE,
    TRUE_FALSE,
    FILL_BLANK,
    MATCHING,
    ORDER_WORDS,
    FLASHCARD,
    AUDIO_CHOICE,
    SPEAKING,
    WRITING,
    IMAGE_DESCRIPTION
}

/** Estado de un elemento dentro del sistema de repetición espaciada (regla 15). */
enum class ReviewState {
    NEW, LEARNING, REVIEW, MASTERED
}

/** Los 3 botones de autoevaluación de las flashcards (regla 14): ❌ Difícil, 🤔 Normal, ✅ Fácil. */
enum class ReviewRating {
    HARD, NORMAL, EASY
}

/** Dificultad de un ejercicio (regla 52), ajustable según rendimiento. */
enum class Difficulty {
    EASY, MEDIUM, HARD, ADVANCED
}

/** A qué tipo de contenido apunta un ReviewItem del motor de repetición espaciada. */
enum class ReviewContentType {
    GRAMMAR_TOPIC, VOCABULARY_ITEM, QUESTION
}

/** Estado de un día dentro del calendario del Study Plan (regla 26). */
enum class StudyDayStatus {
    PENDING, IN_PROGRESS, COMPLETED, DELAYED
}

/** Modo de entrenamiento: entrenamiento libre (permite repetir audio, sin presión de tiempo) vs examen simulado. */
enum class TrainingMode {
    TRAINING, EXAM
}

/** Modos de Reading (y reutilizable por otras skills, regla 10): sin presión de tiempo,
 * con tiempo visible mostrado a título informativo, o examen simulado que corta al agotarse. */
enum class PracticeMode {
    PRACTICE, TIMED, EXAM
}
