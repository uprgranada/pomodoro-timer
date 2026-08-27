# CERTISTEP — Análisis y Arquitectura (Fase 0)

**Estado:** Solo análisis y diseño. No se ha escrito código de la app todavía, según lo solicitado.
**Fuentes analizadas:** los 4 PDF de `C:\Users\uprgr\Documents\APTIS\`. Extracciones completas y literales por documento en esta misma carpeta:
- [00-complete-guide-extract.md](00-complete-guide-extract.md)
- [01-essential-grammar-extract.md](01-essential-grammar-extract.md)
- [02-essential-vocabulary-extract.md](02-essential-vocabulary-extract.md)
- [03-workbook-answerbook-extract.md](03-workbook-answerbook-extract.md)

---

## 0. Resumen ejecutivo y hallazgos críticos

**0.1 Los 4 PDF son mucho más cortos de lo estimado inicialmente.** Verificado de forma independiente (pdftotext + recuento de saltos de página) en cada documento:

| Documento | Páginas estimadas | Páginas reales |
|---|---|---|
| Complete Guide | 150 | **53** |
| Essential Grammar | 182 | **142** |
| Essential Vocabulary | 97 | **59** |
| Workbook + Answerbook | 76 | **88** |
| **Total** | 505 | **342** |

**0.2 Existen huecos de contenido reales en el material fuente** (no son errores de extracción, son huecos del PDF original o del método de extracción disponible en este entorno). Esto **afecta directamente qué se puede sembrar en la base de datos en la Fase 1** sin trabajo adicional:

1. **Essential Grammar — ~22 páginas son imágenes, no texto seleccionable.** Todas las tablas de conjugación (Present/Past/Future Simple y Continuous, las 4 formas de Perfect, Will/Shall, May/Might) y **toda la sección EXTRAS** (Phrasal Verbs, Connectors en formato tabla, Idioms, Advanced Phrasal Verbs, y el resumen final de tiempos verbales) están embebidas como gráficos. Solo se pudo extraer el texto de cabeceras. Detalle completo en el extracto §"Summary of Extraction Gaps".
2. **Essential Vocabulary — la sección "B2-C LEVEL" (10 páginas, pág. 41–50) está completamente en blanco** en el PDF original — no es un fallo de extracción, son páginas vacías salvo el pie de página. La portada promete "+2000 palabras" pero el recuento real es ~1.116 entradas. Tampoco existen phrasal verbs, idioms ni connectors en este documento — deben salir del documento de Grammar (que a su vez los tiene como imagen, ver punto 1).
3. **Workbook — el answer key de Grammar (174 preguntas / 16 temas) está prácticamente vacío** (solo un encabezado, sin respuestas). Tampoco hay una pregunta de "Spelling" que sí aparece en el índice. Listening **no existe en absoluto** en este libro impreso — solo hay enlaces externos a masteraptis.com/YouTube (no descargables ni con contenido reproducible aquí).
4. **Complete Guide tiene contradicciones internas** en tiempos/número de partes (Listening 40min vs 25min; Reading "4 partes" pero 5 partes numeradas; Writing 50min totales vs 60min sumando las partes). Estas se documentan tal cual en la sección 2, marcadas `REVIEW REQUIRED`, sin corregirlas silenciosamente (regla 66 del proyecto).

**0.3 Ninguna fuente etiqueta el vocabulario por nivel CEFR.** El Essential Vocabulary organiza por categoría temática, no por A1/A2/B1/B2/C. La app tendrá que asignar nivel manualmente o mediante heurística (frecuencia de palabra, complejidad), o dejarlo sin nivel específico.

**0.4 Recomendación antes de la Fase 1:** antes de generar los JSON semilla (`grammar.json`, `vocabulary.json`, etc.), conviene decidir cómo rellenar los huecos del punto 0.2 (ver sección 14). No es bloqueante para empezar la arquitectura del proyecto (módulos, Room schema, navegación), pero sí lo es para tener contenido real de Grammar Extras y las tablas de conjugación completas.

---

## 1. Mapa completo del contenido — vista por documento

| Documento | Aporta principalmente |
|---|---|
| **Complete Guide** | Estructura oficial del examen (partes, tiempos, tipos de pregunta), estrategias por parte, vocabulario de descripción de imágenes (Speaking Part 2/3), plan de estudio de 4 fases, ejemplos de preguntas reales de cada skill |
| **Essential Grammar** | Los ~63 temas de gramática organizados por A1/A2/B1/B2-C/Extras, con uso, estructura afirmativa/negativa/interrogativa, ejemplos y errores comunes (donde el texto es extraíble) |
| **Essential Vocabulary** | ~1.116 ítems de vocabulario en 37 categorías temáticas (29 generales + 8 "para profesores"), más una lista de frases funcionales para la tarea de comparar imágenes |
| **Workbook + Answerbook** | 69 ejercicios reales (398 ítems) con sus respuestas donde existen: Reading (48 preguntas, key completa), Vocabulary (75, casi completa), Grammar (174, sin key), Writing/Speaking (51 prompts abiertos, sin key por diseño) |

Este cruce de fuentes es la base del modelo de datos de la sección 10: cada `GrammarTopic`, `VocabularyItem`, `Question` y `Exercise` llevará `sourceDocument`, `sourceSection`, `sourcePage` tal como pide la regla 37 del proyecto.

---

## 2. Estructura del examen APTIS (fuente: Complete Guide)

| Skill | Tiempo oficial | Partes | Nota |
|---|---|---|---|
| **Speaking** | 12 min | 4 | Grabado, corregido por sistema automático que solo cuenta palabras bien pronunciadas |
| **Listening** | 40 min (tabla) **/ 25 min** (texto de la sección) | 4 (tabla) **/ 5 tipos de tarea** (texto) | `REVIEW REQUIRED` — contradicción en la fuente, ver 00-extract §1 |
| **Reading** | 35 min | 4 (tabla) **/ 5 partes numeradas** (texto) | `REVIEW REQUIRED` — misma naturaleza de contradicción |
| **Writing** | 50 min (tabla) **/ 60 min** (suma de partes) | 5 | `REVIEW REQUIRED` |
| **Core** (Grammar+Vocab) | 25 min | 1 | Su puntuación **suma** a las otras 4 skills, nunca resta |

Puntuación oficial: cada skill 0–50 → nivel CEFR (A1–C); Core resuelve empates entre niveles. **Estos son descriptores oficiales del examen real — la app nunca debe presentarlos como si fueran la puntuación que ella misma calcula** (regla 24/50 del proyecto: usar siempre "Training score" / "Nivel estimado de entrenamiento").

**Decisión de diseño recomendada para la app:** modelar Reading y Listening con **5 partes** cada uno (siguiendo el desglose real, más granular, del texto) en vez de las "4 partes" del resumen contradictorio, ya que son las que después se implementan una a una. Writing usa las duraciones por parte (3+7+10+20+20=60) como min. recomendados de entrenamiento, no como límite estricto de examen real.

### 2.1 Speaking — 4 partes (págs. 24–36 del Guide)
| Parte | Formato | Preguntas | Tiempo |
|---|---|---|---|
| 1 | Preguntas personales | 3 | 30s c/u |
| 2 | 1 imagen (describir + 2 opinión) | 3 | 45s c/u |
| 3 | 2 imágenes (comparar + 2 opinión) | 3 | 45s c/u |
| 4 | Monólogo largo, 3 preguntas encadenadas | 3 | 1min prep + 2min hablando |

### 2.2 Listening — 5 tipos de tarea, 25 preguntas (pág. 38)
Reconocer palabra/número (audio, 3 opciones) → conversación corta (1 pregunta) → conversación larga (4 preguntas, quién dice qué) → 4 opiniones distintas (4 preguntas) → monólogo largo (2 preguntas). 2 escuchas por audio.

### 2.3 Reading — 5 partes (págs. 48–52)
1) Email/carta con huecos (A1-A2) · 2) Ordenar frases (simple) · 3) Ordenar frases (complejo) · 4) 4 personas opinan, emparejar con 7 preguntas · 5) Emparejar títulos con párrafos (1 distractor).

### 2.4 Writing — 5 partes (págs. 41–46)
1) 3 preguntas cortas (1-5 palabras, 3min) · 2) 1 pregunta sobre un club (20-30 palabras, 7min) · 3) 3 respuestas a miembros del club (30-40 palabras, 10min) · 4) email informal (≤50 palabras, 20min) · 5) email formal (120-150 palabras, 20min).

### 2.5 Core = Grammar + Vocabulary
Sin desglose propio en el Guide — se nutre íntegramente de Essential Grammar + Essential Vocabulary + los tests "Aptis Vocabulary I/II/III" y "Master Aptis Grammar" del Workbook.

---

## 3. Mapa de Grammar (fuente: Essential Grammar, ver extracto 01 para el detalle completo)

Organización por nivel, tal como exige la regla 6 del proyecto:

- **A1 (pág. 6-49, ~18 temas):** categorías gramaticales (nouns, articles, adjectives, adverbs, pronouns, prepositions), números/fechas/saludos/hora, Wh-questions, genitivo sajón, to be / to have / to do, there is/are, Present Simple, Present Continuous, Past Simple, verbos irregulares, Past Continuous, 100 verbos más usados.
- **A2 (pág. 51-71, ~12 temas):** 8 verbos modales (can, could, should, must, ought to, will/shall, may/might, would), expresiones de gusto, connectors, going to, Future Simple, Future Continuous.
- **B1 (pág. 73-94, ~18 temas):** 5 condicionales (0,1,2,3, if/unless), comparativos (simples, avanzados, like vs as, as if/as though), expresiones de preferencia intermedias (would rather, would prefer, prefer, estructuras impersonales), Present Perfect (simple/continuous), Past Perfect (simple/continuous).
- **B2/C (pág. 96-127, ~19 temas):** Future Perfect (simple/continuous), cleft sentences (it-cleft, it is/was-cleft, what-cleft), inversiones (5 categorías), causativas (have/get + V3, let/make/help/allow/force/persuade), condicionales mixtos (2 tipos), expresiones de gusto avanzadas (wishes, it's time, otras), modales perfectos (must/should/could/might/would + have), voz pasiva, reported speech.
- **Extras (pág. 129-142, 6 bloques):** Phrasal Verbs, Connectors (tabla ampliada), Idioms, Advanced Phrasal Verbs, resumen de estructuras y ejemplos de todos los tiempos verbales. **Todo este bloque está en formato imagen** — ver hallazgo 0.2.1.

**Huecos "image-based" pendientes de OCR/transcripción manual** (22 páginas, listado exacto en 01-extract): las tablas de conjugación de 12 tiempos verbales + toda la sección Extras.

---

## 4. Mapa de Vocabulary (fuente: Essential Vocabulary, ver extracto 02)

No organizado por nivel CEFR — organizado por **37 categorías temáticas** en 3 bloques:

- **Bloque 1 — General (29 categorías, ~987 ítems):** Salud (3 listas), Viajes y Vacaciones, Comidas (2), Cocina, Material Escolar, Trabajo (2), Tecnología, Casa y Hogar (2), Tiempo, Clima, Sentimientos, Deportes, Ocio, Cuerpo, Rutina, Compras, Transporte, Salud Emocional, Cultura, Medio Ambiente, Ciencia, Política, Economía, Relaciones Humanas, Arte, Internet, Emergencias, Naturaleza, Servicios Públicos, y **Comparar Imágenes** (39 frases funcionales para Speaking Part 2/3 — recomendado modelarlas como entidad `ExamPhrase`, no `VocabularyItem`).
- **Bloque 2 — "B2-C Level":** **vacío** (0 ítems, 10 páginas en blanco en el PDF fuente).
- **Bloque 3 — Para profesores (8 categorías, ~129 ítems):** Classroom, Actividades, Evaluación, Gestión del Aula, Tecnología educativa, Comunicación, Niveles Escolares, Desarrollo Profesional. Relevancia dudosa para un estudiante preparando el examen — evaluar si se incluye o se omite en el MVP.

Cada ítem trae, cuando el documento lo da: palabra en inglés, traducción al español, y en algunos casos ejemplo. No incluye pronunciación/audio, sinónimos ni antónimos de forma sistemática (regla 14 del proyecto pedía estos campos "siempre que estén disponibles" — aquí, mayormente no lo están, salvo lo que aporte Essential Grammar para phrasal verbs/idioms).

---

## 5. Mapa de Speaking

- **Teoría y plantillas:** Complete Guide págs. 24-36 — plantilla de 6 pasos para Part 2 (persona → fondo → acción → ropa → ambiente → cierre), vocabulario de posición (16 términos) y de comparación (23 pares) — ver extracto 00 §3.
- **Práctica real:** Workbook, Mock Speaking Test I y II (8 ejercicios, 24 prompts abiertos, sin respuesta correcta — se autoevalúan). Requieren un **asset de imagen** para Parts 2-4 que no viene embebido de forma extraíble; hay que asociar imágenes propias o extraídas visualmente del PDF más adelante.
- Sin respuestas modelo transcritas más allá de los ejemplos de plantilla del Guide.

## 6. Mapa de Listening

- **Teoría:** Complete Guide pág. 38 (5 tipos de tarea, sin ejemplos textuales/de audio).
- **Práctica:** **no existe contenido real de Listening en ninguno de los 4 PDF.** El Workbook solo enlaza a masteraptis.com/YouTube (pág. 86), sin audio ni transcripciones incluidas. Esto es el hueco más grande del proyecto — Listening no tiene banco de preguntas propio que se pueda sembrar sin una fuente adicional (grabar/generar audios propios, o negociar acceso a los recursos interactivos si el usuario tiene cuenta).

## 7. Mapa de Reading

- **Teoría + ejemplos:** Complete Guide págs. 48-52 (con capturas de pantalla de ejemplos reales de cada una de las 5 partes) + estrategias específicas por parte (conectores para ordenar frases, orden recomendado de lectura en Part 4, etc.).
- **Práctica real con respuestas:** Workbook, Mock Reading Test I y II — 8 ejercicios, 48 preguntas, **key completa al 100%**. Cuatro tipos de ejercicio cubiertos: cloze en email (MC-3), ordenar frases, cloze con banco de palabras, emparejar título-párrafo. Este es el módulo con mejor cobertura de datos reales de los 5 skills.

## 8. Mapa de Writing

- **Teoría + plantillas:** Complete Guide págs. 41-46 — plantillas semi-fijas para Parts 4 y 5 (36 y 68 palabras ya "regaladas" del mínimo requerido).
- **Práctica real:** Workbook, 3 tests completos (I, II y "Practice Test 3") — 15 ejercicios, 27 ítems abiertos, sin respuesta correcta (correcto, ya que Writing se evalúa por calidad, no por acierto). La app debe guardar estos como prompts + editor de texto, nunca como pregunta con respuesta cerrada.

## 9. Mapa de ejercicios — inventario y Question Engine

Del Workbook (fuente principal de ejercicios reales con datos concretos), tipos de ejercicio detectados y su mapeo al `Question Engine` (regla 57):

| Tipo detectado en el Workbook | Tipo en Question Engine | Ejemplo de skill |
|---|---|---|
| Multiple choice 3 opciones (cloze) | `MULTIPLE_CHOICE` | Grammar, Reading Part 1 |
| Multiple choice 2 opciones | `MULTIPLE_CHOICE` (variant) | Grammar (-ing/-ed adjectives) |
| Ordenar frases | `ORDER_WORDS` (a nivel de frase, no de palabra suelta) | Reading Part 2/3 |
| Rellenar hueco con banco de palabras | `FILL_BLANK` con banco | Reading Part 3, Vocabulary |
| Emparejar sinónimo | `MATCHING` | Vocabulary |
| Emparejar colocación | `MATCHING` | Vocabulary |
| Emparejar título-párrafo | `MATCHING` | Reading Part 5 |
| Respuesta abierta hablada | `SPEAKING` | Speaking (todas las partes) |
| Respuesta abierta escrita | `WRITING` | Writing (todas las partes) |

Totales reales disponibles para sembrar la BD desde el Workbook: **Reading 48 preguntas (100% con respuesta)**, **Vocabulary 75 preguntas (99% con respuesta)**, **Grammar 174 preguntas (0% con respuesta — hueco crítico)**, **Speaking 24 prompts abiertos**, **Writing 27 ítems abiertos**, más el bloque bonus "Extra Grammar & Vocabulary" (50 preguntas, 100% con respuesta). Ninguna pregunta trae explicación de por qué la respuesta es correcta — ese campo deberá completarse cruzando con Essential Grammar o redactándose aparte, dejando claro en el dato que la explicación es contenido añadido y no del Workbook (regla 38/46: separar contenido documental de contenido añadido).

---

## 10. Modelo de base de datos (Room)

Entidades base (regla 35) ampliadas con lo aprendido del análisis real de contenido:

```
UserProfile(id, name, currentLevel, targetLevel, examDate, dailyMinutesAvailable, createdAt)
ExamGoal(id, userId, targetLevel, examDate)

Skill(id, name)                         // SPEAKING, LISTENING, READING, WRITING, CORE
Topic(id, skillId, name, level)         // p.ej. "Reading Part 3"
GrammarTopic(id, name, level[A1|A2|B1|B2C|EXTRA], usage, structureAffirmative,
             structureNegative, structureInterrogative, keywords, commonErrors,
             sourceDocument, sourceSection, sourcePage, reviewRequired: Boolean, reviewNote)
VocabularyItem(id, englishTerm, spanishTranslation, category, level?, example?,
               partOfSpeech?, synonyms?, antonyms?, relatedPhrasalVerbId?, relatedIdiomId?,
               audioRef?, sourceDocument, sourceSection, sourcePage)
VocabularyCategory(id, name, part)      // resuelve el many-to-many (p.ej. "stress" en Salud y en Salud Emocional)
VocabularyItemCategoryCrossRef(itemId, categoryId)
PhrasalVerb(id, verb, meaning, formalEquivalent?, example, level)
Idiom(id, phrase, meaning, example, level)
Connector(id, phrase, spanish, function[addition|contrast|cause|...], register[formal|informal])
ExamPhrase(id, englishPhrase, spanishTranslation, examTaskType, category)  // p.ej. Speaking Part 2/3 "comparar imágenes"

Exercise(id, title, skillId, topicId?, exerciseType, level?, difficulty,
         sourceDocument, sourceSection, sourcePage, hasAnswerKey: Boolean)
Question(id, exerciseId, localNumber, globalIndex, promptText, options?, imageRef?, audioRef?,
         correctAnswer?, explanation?, difficulty)
Answer(id, questionId, userAnswer, isCorrect, answeredAt, timeSpentSeconds)

Mistake(id, userId, questionId, userAnswer, correctAnswer, explanation, category, level, date, errorCount)
ReviewItem(id, userId, contentType[GRAMMAR|VOCAB|QUESTION], contentId, state[NEW|LEARNING|REVIEW|MASTERED],
           easeFactor, intervalDays, nextReviewAt, lastReviewedAt)  // motor de repetición espaciada

StudyPlan(id, userId, currentLevel, targetLevel, examDate, dailyMinutes, createdAt)
StudyDay(id, studyPlanId, date, plannedActivities, status[PENDING|IN_PROGRESS|COMPLETED|DELAYED], completionPercent)

Achievement(id, code, title, description, iconRef)
UserAchievement(id, userId, achievementId, unlockedAt)

SpeakingRecording(id, userId, exerciseId, questionId, filePath, durationSeconds, createdAt, selfRating?)
WritingAttempt(id, userId, exerciseId, questionId, text, wordCount, startedAt, savedAt, aiTrainingFeedback?)
ListeningExercise(id, exerciseId, audioFilePath, transcript?, allowReplay: Boolean)
ReadingExercise(id, exerciseId, passageText, imageRef?)
ExamSimulation(id, userId, startedAt, finishedAt, mode[TRAINING|EXAM], resultsPerSkill: Map, weakAreas)

Progress(id, userId, skillId, topicId?, questionsAnswered, correctAnswers, masteryPercent, lastUpdated)
```

Notas de diseño derivadas directamente del análisis de contenido:
- `GrammarTopic.reviewRequired` y `VocabularyItem`/`Question` equivalentes existen porque **hay contenido real marcado como incompleto o contradictorio en la fuente** (sección 0.2) — así la UI puede, opcionalmente, mostrar un aviso "contenido pendiente de revisión" en vez de fallar o inventar.
- `VocabularyItemCategoryCrossRef` existe porque el vocabulario real se repite intencionalmente entre categorías (p.ej. "stress" en Salud y en Salud Emocional) — modelarlo como 1 ítem → N categorías evita duplicar filas.
- `ExamPhrase` se separa de `VocabularyItem` porque el bloque "Comparar Imágenes" son frases funcionales de examen, no vocabulario léxico 1:1 traducible.
- `Exercise.hasAnswerKey` existe porque, tal como se han encontrado los documentos, **Grammar (174 preguntas) no tiene key**, Speaking/Writing no tienen key por diseño, y Reading/Vocabulary/Extra sí la tienen — el motor de preguntas necesita saber si puede autocorregir o no.

---

## 11. Arquitectura Android

**Stack (regla 33):** Kotlin, Jetpack Compose + Material 3, Clean Architecture + MVVM, Coroutines + Flow/StateFlow, Room, DataStore, Navigation Compose, Hilt, WorkManager, JUnit + Android Instrumentation Tests.

**Módulos (regla 34):**
```
app
core-model        // entidades de dominio puras (sin Room/Compose)
core-database      // Room: DAOs, entities, migrations, seed importer (JSON → Room)
core-common        // utilidades, extensiones, resultado/estado genérico
core-ui            // theming Material 3, componentes compartidos (cards, progress bars, badges)
core-testing        // fixtures y helpers para tests

feature-home
feature-speaking
feature-listening
feature-reading
feature-writing
feature-core            // Grammar + Vocabulary (motor CORE)
feature-vocabulary
feature-grammar
feature-verbtenses       // Verb Tense Trainer (módulo especial, punto 13 del brief)
feature-games
feature-mistakes         // Error Notebook + repaso
feature-studyplan
feature-statistics
feature-achievements
feature-mockexam
feature-profile
feature-settings
```

Cada `feature-*` depende de `core-model`, `core-database` (vía repositorio, no DAO directo) y `core-ui`; nunca de otro `feature-*` directamente — la comunicación cruzada (p.ej. "recomendar Speaking Part 2 tras estudiar vocabulario de viajes") pasa por un `core-recommendation` ligero basado en reglas (regla 30, sin IA obligatoria en esta fase).

**Importación de contenido (regla 36):** un módulo `core-database:seed` con:
1. Los JSON versionados en `assets/seed/` (`grammar.json`, `vocabulary.json`, `phrasal_verbs.json`, `idioms.json`, `connectors.json`, `exam_phrases.json`, `questions_reading.json`, `questions_vocabulary.json`, `questions_grammar.json`, `speaking_prompts.json`, `writing_prompts.json`, `strategies.json`).
2. Un `SeedImporter` que puebla Room en el primer arranque (o mediante migración con `WorkManager` si se añade contenido después), validando que cada fila trae `sourceDocument/sourceSection/sourcePage`.
3. Los JSON se generan a mano/asistido a partir de los 4 ficheros de extracción de `docs/content-analysis/`, **no** directamente del PDF en tiempo de ejecución — evita reprocesar PDFs en el dispositivo y evita cualquier redistribución del PDF (regla 38/45).

---

## 12. Árbol de navegación

```
Bottom Navigation: HOME · PRACTICE · GAMES · PROGRESS · PROFILE

HOME
 ├─ Continue Training
 ├─ Quick sessions: 5 / 10 / 15 / 30 / 60 min · Full Mock Exam
 ├─ Today's Training (auto-generado)
 ├─ Review Mistakes
 └─ What should I study? (Training Intelligence)

PRACTICE
 ├─ Speaking (Part 1 · Part 2 · Part 3 · Part 4 · Speaking Coach)
 ├─ Listening (por parte · modo Training/Exam)
 ├─ Reading (por parte · Practice/Timed/Exam)
 ├─ Writing (por parte · Connectors/Phrasal Verbs/Idioms/Vocabulary tools)
 ├─ Core (Grammar · Vocabulary)
 ├─ Grammar (por nivel A1-A2-B1-B2/C-Extras · Verb Tense Trainer)
 └─ Vocabulary (por categoría · Flashcards · Spaced Repetition queue)

GAMES
 ├─ Vocabulary games (Flash Battle, Match, Missing Word, True/False, Word Race, Memory, Spelling)
 └─ Grammar games (Grammar Duel, Fill the Gap, Sentence Builder, Correct the Mistake, Choose the Tense,
                    Complete the Sentence, Timed Grammar, Grammar Survival)

PROGRESS
 ├─ Dashboard general (nivel objetivo, racha, tiempo, aciertos)
 ├─ Progreso por skill (5 tarjetas)
 ├─ Estadísticas avanzadas (gráficas)
 ├─ My Mistakes / Mastery per topic
 └─ Study Plan / Calendar

PROFILE
 ├─ Nivel actual / objetivo / fecha de examen
 ├─ Achievements
 ├─ Favorites
 ├─ Search (global)
 └─ Settings (notificaciones, modo offline, accesibilidad, Commute Mode, No Distractions Mode)
```

---

## 13. Plan de desarrollo por fases

Siguiendo estrictamente la regla 62 (no construir toda la app de golpe) y la 63 (prioridades MVP):

**FASE 1 — Cimientos (compilable desde el primer commit)**
1. Proyecto Android + Kotlin + Compose + Hilt + Navigation Compose configurados.
2. Módulos base: `core-model`, `core-database`, `core-common`, `core-ui`.
3. Esquema Room completo de la sección 10 + tests unitarios de DAOs.
4. `SeedImporter` + primeros JSON reales (Grammar A1 con texto disponible, Vocabulary bloque 1, Reading con key completa del Workbook — es el contenido con mejor cobertura real).
5. Navegación raíz + Home básico (aún sin lógica de recomendación).

**FASE 2 — Core + Grammar + Vocabulary (Prioridad 1 del brief)**
6. `feature-grammar` con los ~63 temas por nivel, Question Engine (`MULTIPLE_CHOICE`, `FILL_BLANK`, `MATCHING`, `ORDER_WORDS`) alimentado con las 174+50 preguntas de Grammar/Extra del Workbook.
7. `feature-vocabulary` + Flashcards + Spaced Repetition (algoritmo SM-2 simplificado sobre `ReviewItem`).
8. `feature-mistakes` (Error Notebook) conectado a cualquier fallo de Grammar/Vocabulary.
9. `feature-games` (subset de vocabulario: Flash Battle, Match, Missing Word, True/False).
10. Progreso básico + modo offline verificado end-to-end.

**FASE 3 — Reading, Writing (Prioridad 2, con más cobertura de datos reales)**
11. `feature-reading`: 5 partes, 3 modos (Practice/Timed/Exam), sembrado con los 48 ítems reales del Workbook.
12. `feature-writing`: editor, contador de palabras, guardado automático, historial; prompts reales del Workbook (27 ítems); herramientas auxiliares (Connectors/Phrasal Verbs/Idioms) enlazadas al vocabulario ya cargado.

**FASE 4 — Speaking, Listening (Prioridad 2, con más trabajo de assets pendiente)**
13. `feature-speaking`: grabación/reproducción local, plantillas de las 4 partes, prompts reales del Workbook (24 abiertos) + vocabulario de descripción de imágenes ya cargado. Requiere decidir origen de las imágenes (ver sección 14).
14. `feature-listening`: dado que **no hay banco de audio propio**, esta fase depende de la decisión de la sección 14 (grabar/generar audio, o dejar el módulo con estructura lista pero contenido mínimo hasta disponer de fuente).

**FASE 5 — Simulacro, plan de estudio, gamificación, estadísticas (Prioridad 3)**
15. `feature-mockexam` (Full Mock Exam con tiempos/partes reales de la sección 2).
16. `feature-studyplan` (calendario basado en las 4 fases del Complete Guide, adaptando días/minutos).
17. `feature-achievements`, XP, niveles.
18. `feature-statistics` avanzado con gráficas.

**FASE 6 — Pulido y QA**
19. Verb Tense Trainer dedicado (una vez resuelto el hueco de conjugaciones — sección 14).
20. Tests de UI, accesibilidad, rendimiento, revisión de todos los `REVIEW REQUIRED` pendientes.

**FASE 7 (futura, Prioridad 4):** AI Coach, Cloud Sync, social — fuera de alcance de esta fase de diseño (regla 46).

Cada fase termina en un estado compilable antes de pasar a la siguiente (regla 65/66).

---

## 14. Decisiones pendientes antes de generar los JSON semilla

Estas son las preguntas que bloquean (parcialmente) tener contenido *completo* — no bloquean empezar la Fase 1 de arquitectura/esqueleto, que puede arrancar con lo que ya está en texto plano (Grammar A1-B2/C explicativo, Reading completo, Vocabulary bloque 1 y 3):

1. **Tablas de conjugación e Extras de Grammar (22 páginas en imagen):** ¿procesarlas con OCR/visión sobre las imágenes del PDF en una pasada posterior, o prefieres transcribirlas tú manualmente y pasármelas? Son estándar (Present Simple, Phrasal Verbs, etc.) pero la regla 66 exige no inventar contenido atribuido al documento sin marcarlo.
2. **Listening no tiene banco de preguntas propio en ninguna fuente.** ¿Grabas tú audio nuevo más adelante, generamos audio TTS marcado claramente como "no oficial", o se deja el módulo con la estructura lista y sin contenido hasta tener una fuente?
3. **Imágenes para Speaking Part 2/3 y para los ejercicios de Reading/Listening con imagen:** no vienen embebidas de forma extraíble. ¿Las extraes tú del PDF (capturas) o buscamos imágenes libres de derechos que cumplan el mismo propósito pedagógico?
4. **Bloque "Para profesores" del Vocabulary:** ¿se incluye en la app (el usuario es estudiante, no profesor) o se descarta del scope?

### 14.1 Decisiones tomadas (2026-08-25)

1. **Tablas de conjugación + Extras de Grammar (imágenes):** se resolverán con una pasada de OCR/visión directamente sobre el PDF renderizado como imagen. En curso — ver [01b-essential-grammar-extract-visual.md](01b-essential-grammar-extract-visual.md) cuando esté disponible.
2. **Listening:** se construye la estructura completa (UI, Room, lógica) sin contenido real por ahora. Se pospone la carga de un banco de preguntas hasta decidir una fuente de audio.
3. **Imágenes para Speaking Part 2/3 y Reading:** se usarán imágenes de stock libres de derechos en vez de extraer las del PDF.
4. **Vocabulario "Para profesores":** descartado del scope de la app — no se sembrará esa categoría.

Con estas decisiones tomadas, queda pendiente tu confirmación final para empezar a implementar la **Fase 1** (proyecto Android, módulos base, Room, seed importer).
