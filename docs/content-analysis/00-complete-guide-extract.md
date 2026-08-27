# Complete APTIS Guide — Structured Extraction

**Source:** `0 COMPLETE GUIDE A1-C1 - Master APTIS.pdf` ("Complete Aptis Guide", by Agustin Mata / masteraptis.com)

**[REVIEW REQUIRED: page-count discrepancy]** The task brief stated this PDF is 150 pages. Verified via two independent methods (pdftotext page-range extraction and the Windows `Windows.Data.Pdf` rendering API reporting `PageCount`), the actual document is **53 pages**. Page 53 is an explicit closing page ("CIERRE FINAL" / "¡¡Y AHORA TÚ YA SABES CÓMO HACERLO!!"), confirming the document ends there by design, not due to a read failure. All 53 pages were read in full (mix of direct text extraction + rendered-image inspection for pages with embedded screenshot graphics: 48, 49, 51, 52). Coverage is complete — 53/53 pages, 0 pages skipped. The "150 pages" figure likely refers to the combined page count of all four PDFs in the source folder (Complete Guide + Essential Grammar + Essential Vocabulary + Workbook/Answerbook), not this file alone.

A visual watermark ("MASTER APTIS" / "CERTIFÍCATE RÁPIDO") is interleaved character-by-character with body text on many pages in the raw extraction; this has been cleaned out of all quotes below.

---

## 1. Exam Structure

### 1.0 Overview table (p.11)

| Skill | Time | Parts (per overview table) |
|---|---|---|
| SPEAKING | 12 minutes (no pauses) | 4 |
| LISTENING | 40 minutes | 4 |
| READING | 35 minutes | 4 |
| WRITING | 50 minutes | 5 |
| CORE (Grammar + Vocabulary) | 25 minutes | 1 |

General notes (p.11–12):
- Speaking and Writing are scored by an automated system that evaluates language quality/correctness (correctly pronounced/written words + coherence).
- Listening, Reading and CORE are scored electronically via closed question types (multiple choice, etc.).
- **CORE = Grammar + Vocabulary.** Its score is distributed/added into the other skills — a good CORE score boosts other skills' scores; a low CORE score does not hurt them ("no afecta negativamente").
- Final result = one global level (A1–C) + a numeric score per skill.
- Exam takes place at official authorized centres, on computer, under supervision; Speaking is recorded via mic/headphones on the same computer. Total real-world duration ~2–3 hours including all parts.

### Official scoring/band descriptors (p.12) — *official exam descriptors, not app scoring*
- Each of the 4 skills produces a score of **0–50**, mapped to a **CEFR/MCER level (A1–C)**.
- The numeric score per skill determines a level per skill; levels are then averaged.
- The CORE (Grammar & Vocabulary) score is used to resolve/assign the final level when the candidate's average falls between two levels.

**[REVIEW REQUIRED: internal contradictions in stated timings/part counts]**
1. **LISTENING** — overview table (p.11) says 40 minutes / 4 parts, but the Listening section itself (p.38) says "Tienes 25 minutos y 2 escuchas por audio" (25 minutes, 2 listens per audio) for 25 questions. 40 vs 25 minutes is a direct contradiction in the source.
2. **READING** — overview table (p.11) says 4 parts, but the Reading section (p.48–52) explicitly enumerates **5** parts: "1 PARTE", "2 y 3 PARTE" (treated as two distinct parts), "4 PARTE", "5 PARTE". So the section-by-section breakdown yields 5 named parts against a stated "4 PARTES".
3. **WRITING** — overview table says 50 minutes total; per-part times given in the section (3 + 7 + 10 + 20 + 20 minutes) sum to **60 minutes**, not 50.
4. **SPEAKING** — overview says 12 minutes with 4 parts. Part timings given (Part 1: 3×30s ≈ 1.5 min; Part 2: 3×45s ≈ 2.25 min; Part 3: 3×45s ≈ 2.25 min; Part 4: 1 min prep + 2 min = 3 min) sum to ≈9 minutes, leaving ~3 minutes unaccounted for (possibly instructions/transitions, not stated explicitly — flagged as a minor gap rather than a contradiction).

---

### 1.1 SPEAKING (pages 24–36)

**Structure (p.24):** 4 parts, 12 minutes total, no pauses. Evaluates oral communication in English across situations. Scored by an automated system that only counts correctly pronounced words (mispronounced words are neither credited nor penalized).

| Part | Format | # Questions | Time | Question type |
|---|---|---|---|---|
| Part 1 | Personal questions about yourself | 3 questions | 30 seconds per answer | Open spoken response |
| Part 2 | One image shown | 3 questions, 45 sec each | 45s/question | Q1 = describe the image (always repeats format); Q2–3 = personal opinion, more abstract, unpredictable |
| Part 3 | Two images shown | 3 questions, 45 sec each | 45s/question | Q1 = describe & compare both images; Q2–3 = related opinion questions |
| Part 4 | Long-form task | 3 questions total | 1 min preparation + 2 min continuous speaking | Continuous monologue answering 3 linked questions back-to-back |

**Note (p.34):** Part 4 is described as the "hardest" part. The image shown in Part 4 is stated to be a **distractor** ("La imagen que nos ponen está para despistar") — not actually needed to answer.

### 1.2 LISTENING (pages 38–39)

**Structure (p.38):** Second part of the exam. Evaluates understanding of spoken English in different contexts (identifying key info, purpose of a conversation, specific details, following longer conversations). **25 questions total**, listening comprehension with single or multiple-choice answers. **[REVIEW REQUIRED: see timing contradiction above — 25 min per section text vs 40 min per overview table.]** 2 listens per audio.

Question types identified (p.38), not explicitly numbered as "parts" but presented as 5 task types:
1. Recognize a word/number/time — audio with 3 answer options, only one correct.
2. Short conversation between two people — 1 question, 3 possible answers.
3. Long conversation between two people — identify who says/thinks what; 4 questions.
4. Multiple people's opinions — 4 people give opinions on a topic; identify who said what; 4 questions.
5. Long monologue — one longer audio on a given topic, with 2 questions × 3 answer options each.

**[REVIEW REQUIRED]** The overview table states Listening has "4 PARTES" but 5 distinct question/task types are listed in the section itself; the guide does not explicitly map these 5 types onto 4 numbered parts.

### 1.3 READING (pages 48–52)

**Structure (p.48):** Evaluates reading comprehension. States "4 partes" and 35 minutes total — **but 5 numbered parts are then presented** (see contradiction #2 above).

| Part | Format | Level/notes |
|---|---|---|
| Part 1 | Choose the correct verb/connector/noun to complete gaps in an email or letter | "Muy sencilla, nivel A1-A2" |
| Part 2 | Put jumbled sentences into the correct order so a short story/instruction makes sense | Simpler of the two ordering tasks |
| Part 3 | Same task type as Part 2 (sentence ordering) | Described as "más compleja" (more complex) than Part 2 |
| Part 4 | 4 people (A, B, C, D) give differing opinions on a topic; answer 7 questions, matching each to the correct person | People's opinions may match more than one question |
| Part 5 | Given a text with numbered paragraphs, choose the correct heading/title for each paragraph from a list (one extra distractor heading provided) | — |

### 1.4 WRITING (pages 41–46)

**Structure (p.41):** 5 parts, 50 minutes total **[see contradiction #3 above — stated part durations sum to 60 min]**. Evaluates writing ability from everyday/personal to formal/professional register.

| Part | Format | Word count | Time |
|---|---|---|---|
| Part 1 | 3 simple personal questions | 1–5 words per answer | 3 minutes |
| Part 2 | 1 more complex question, always themed around joining a club (technology/photography/fitness/language club) | 20–30 words | 7 minutes |
| Part 3 | 3 welcome questions from club members (by name), increasing in complexity/abstraction | 30–40 words total | 10 minutes |
| Part 4 | Informal email to a friend explaining opinion/plans after a club event is cancelled/postponed | up to 50 words | 20 minutes |
| Part 5 | Formal email to the club coordinator/receptionist about the same cancelled event | 120–150 words | 20 minutes |

### 1.5 CORE (Grammar + Vocabulary)

Not given a dedicated "section by section" chapter in this guide (unlike Speaking/Listening/Reading/Writing). Per the overview (p.11–12): 25 minutes, 1 part, tests Grammar + Vocabulary jointly, and its score feeds into (boosts) the other four skill scores rather than being reported/penalized standalone. No further structural or strategy detail for CORE appears in this document — **[REVIEW REQUIRED: incomplete — CORE has no per-part breakdown or worked example in this guide, unlike the other 4 skills; presumably covered in the separate Grammar/Vocabulary/Workbook PDFs.]**

---

## 2. Strategies (by skill/part)

### General / whole-exam (pages 5–10, 19–22, 53)
- The exam is described as predictable, automated, and rule-based rather than a pure measure of "real" English — the guide's core thesis is "estrategia > conocimiento" (strategy over raw knowledge).
- Simple, well-formed sentences are consistently favored over complex/ambitious sentences across all four skills.
- Use the full allotted time in every task; don't finish early.
- Follow the 4-phase 30-day study plan (see section 4).

### Speaking — general (p.24–25)
- Rest your hands over the headphones/earphones during Speaking to block out noise from other candidates in the shared exam room.
- Remember scoring only rewards correctly pronounced words — mispronounced words are neither counted nor penalized, so favor volume/complexity of correct output over caution.
- Invent content freely — no one verifies factual truth, only correct English is scored.
- Use "filler/stall" phrases when needed (see Frases Estrella below) to buy thinking time without going silent.
- Reading the question back aloud before answering is recommended — stated to help score and reduce nerves.

### Speaking Part 1
- Prepare/rehearse the very common recurring personal questions in advance, even if simple, since nerves are highest in the first part.

### Speaking Part 2
- Use the fixed "winning structure" (6-step template, see section 3) built from position/description vocabulary.
- The first question of Part 2 always asks for an image description — treat it as fully predictable and prepare a template answer.

### Speaking Part 3
- Recognize this part as always opening with an image comparison/description question — prepare comparison/contrast connective vocabulary in advance (see list in section 3 template area, p.31).

### Speaking Part 4
- Use the 1-minute prep time to identify adjectives/verbs that will fit the fixed introduction template.
- Chain all 3 answers together fluently using the 5-step "winning structure" (see section 4/examples) rather than pausing between them.

### Listening
- Difficulty increases progressively (easy → hard); if your level is good, skip the second listen on early/easy questions to save time for harder ones later.
- Read the answer options carefully before the audio starts, to know what to listen for.
- Listen to the full audio before answering — audios are designed to sound like they support one answer early on, then pivot by the end.
- Practice with: guide's own EXTRAS listening examples, Workbook simulations, and watching English-subtitled sitcoms (The Office, Friends, The Simpsons — praised for simple vocabulary).

### Writing
- Prioritize coherence and cohesion above all; specifically study connectors, idioms, phrasal verbs, and vocabulary as the highest-leverage prep areas.
- Capitalize sentence starts and end sentences with correct punctuation — called out as a very common, costly error since automated scoring penalizes it.
- Reserve time at the end to proofread spelling/punctuation.

### Writing Part 1
- Pre-write/rehearse answers to the common recurring questions in advance to save time.
- Remember end-of-sentence punctuation.

### Writing Part 2
- Reuse the question's own wording to build the answer (e.g., "Reasons why are you interested in..." → "I am interested in... because...").

### Writing Part 3
- Use the named person format ("Hello, [name]!") as an easy way to pad toward the required word count.
- Improvise the rest of each answer following the fixed opening pattern.

### Writing Part 4 & 5
- Use the provided semi-fixed email templates (greeting + fixed filler content ≈ half the required word count already) and personalize/extend the remainder.
- Part 4 template ≈36 words (of 50 max); Part 5 template ≈68 words (of 120–150 required).

### Reading
- Read all sentences/options carefully before starting.

### Reading Part 2/3 (sentence ordering)
- Find the opening sentence: introduces the topic generally, never starts with connectors like "However/Therefore/Moreover," never contains an unresolved referential pronoun ("this/these/he/she/it").
- Find the closing sentence: summarizes/closes the idea, often containing "In conclusion / As a result / Finally / Overall."
- Use connector logic to chain the middle: "Moreover/Furthermore" = continuation; "However/On the other hand" = contrast; "Therefore/As a result" = consequence; "Firstly/Then/After that/Finally" = temporal order.

### Reading Part 4
- With 7 questions across 4 people, read and answer all questions tied to Person A first, then move to Person B, and so on, rather than reading all 4 people's texts up front.

### Reading Part 5 (headings)
- First/last paragraphs are usually the easiest to match.
- There is usually one extra (unused) heading option.
- Time is generous — read carefully.
- Recommended to leave this part for last (called the hardest) and review it at least twice.

---

## 3. Speaking Part 2 Image-Description Support Material (pages 27–33)

The guide does **not** categorize this vocabulary under labeled headings like "position / people / objects / actions / places / clothing / atmosphere" as sub-sections — instead it groups it into (a) one **positional vocabulary list** for Part 2, (b) a **comparison/contrast vocabulary list** for Part 3, and (c) fixed **"winning structure" templates** that walk through people → background → action → clothing → atmosphere → closing. Reconstructed by category below with page references.

### 3.1 Position / location vocabulary (p.27)
| English | Spanish |
|---|---|
| In the foreground | En primer plano |
| In the background | En el fondo |
| In the middle | En el centro de la imagen |
| In the distance | A lo lejos |
| On the left-hand side | En el lado izquierdo |
| On the right-hand side | En el lado derecho |
| At the top of the image | En la parte superior de la imagen |
| At the bottom of the image | En la parte inferior de la imagen |
| Next to | Al lado de |
| Beside | Junto a |
| Near / Close to | Cerca de |
| Far from | Lejos de |
| Between | Entre |
| Among | Entre (dentro de un grupo) |
| Inside | Dentro de |
| Outside | Fuera de |

### 3.2 People / general description ("winning structure" step 1, p.28)
- Template opener: *"Overall, the picture seems to show [person/group of people] having a good time."*
- `They` = multiple people; `He/She` = one person (explicitly noted as a substitution rule, p.28).

### 3.3 Places / background (step 2, p.28)
Background-type phrases to slot after "In the background, we can see...":
- some kind of public space
- an urban environment
- a natural setting
- an indoor location
- Fallback if unclear: *"The background doesn't seem to be the main focus of the image."*

### 3.4 Actions (step 3, p.28)
- One person: *"It might be that it's an everyday situation, judging by the place."*
- Several people: *"It might be that they are just spending time together, because of their body language."*
- Ambiguous/odd image: *"It might be that nothing special is happening, judging by the scene."*

### 3.5 Clothing / context (step 4, p.28)
- One person: *"He/She is wearing short/long clothes. It might be summer/winter because of the clothes He/She is wearing."*
- Several people: *"They are wearing short/long clothes. It might be summer/winter because of the clothes they are wearing."*

### 3.6 Atmosphere (step 5, p.29)
- Template: *"The overall atmosphere seems to be + [calm / informal / positive / neutral / friendly]"*
- Engagement line: *"They look very interested in this activity"* / *"He/She looks very interested in this activity."*

### 3.7 Closing ("cierre comodín" — go-to closing lines, step 6, p.29)
- *"Overall, the image gives the impression of a fairly ordinary, real-life situation."*
- *"Overall, it gives the impression of a normal situation that many people could relate to."*
- Guiding rule stated in caps: **"FRASES SIMPLES > FRASES COMPLEJAS"** (simple sentences beat complex ones).

### 3.8 Comparison/contrast vocabulary — used for Part 3 (two images), p.31
| English | Spanish | English | Spanish |
|---|---|---|---|
| whereas | mientras que | although | aunque |
| on the other hand | por otro lado | despite | a pesar de |
| in contrast | en contraste | while | mientras |
| similarly | de manera similar | however | sin embargo |
| likewise | igualmente | equally | igualmente |
| both | ambos | shows that | muestra que |
| neither | ninguno | illustrates | ilustra |
| on the contrary | al contrario | highlights | resalta |
| in comparison | en comparación | seems to | parece |
| compared to | comparado con | suggests | sugiere |
| unlike | a diferencia de | indicates | indica |
| in the same way | de la misma manera | | |

### 3.9 Worked full example, Part 2 (p.30)
> "Overall, the picture seems to show a group of people having a good time. In the background, we can see a natural setting. The background doesn't seem to be the main focus of the image. It might be that they are just spending time together, because of their body language. They are wearing short clothes. It might be summer because of the clothes they are wearing. The overall atmosphere seems to be positive and calm. Overall, it gives the impression of a normal situation that many people could relate to."

---

## 4. Study Plan / Exam Preparation Methodology ("PLAN ESTUDIO 30 días", pages 19–22)

The guide proposes a 4-phase plan, explicitly framed as roughly 30 days total, though **[REVIEW REQUIRED: Phase 0 has no stated day-count]** — only Phases 1–3 have explicit day ranges, which sum to 24 days (10+7+7), leaving the "30 días" framing not fully reconciled with a Phase-0 duration in the text.

### FASE 0 — Preparativos para el examen (p.19)
- No explicit day count given.
- Core action: **book/confirm your exam date** via britishcouncil.es — framed as the psychological trigger that shifts you from "thinking about it" to "active preparation mode."
- Recommended commitment ritual: write a personal pledge on a sticky note (example given: *"Yo, Carlos García Fernández, me comprometo a dar todo de mi durante mi preparación y obtener un nivel C en el examen del día 27/10/2026"*) and post it visibly in your room.

### FASE 1 — Asentamiento bases: Grammar & Vocabulary (p.20)
- **Recommended duration: days 1–10.**
- Goal: build a solid base since CORE (Grammar+Vocabulary) score boosts all other skills.
- Daily 3-way split recommended:
  - 45 minutes grammar
  - 30 minutes vocabulary
  - 15 minutes exam-style exercises (with guided help to learn APTIS's own methodology)

### FASE 2 — Estructura del examen a fondo (p.21)
- **Recommended duration: days 1–7** (i.e., the next phase block, not cumulative with Phase 1's day numbers — the guide restarts the "1–7 días" counter for each phase rather than giving cumulative day numbers) — **[REVIEW REQUIRED: ambiguous whether phase day-ranges are cumulative across the 30-day plan or reset per phase; as written literally each phase restarts at "day 1," which would total only ~24 days across 3 phases with days overlapping in numbering].**
- Steps:
  1. Read the "Complete APTIS Guide" section by section.
  2. Memorize each part's structure (number of parts, timing, question types) for Speaking, Listening, Reading, Writing, Core.
  3. Learn templates/model phrases/structures for Writing (formal & informal emails).
  4. Practice time management using the simulations in the Workbook & Answerbook's "EXTRAS" section.
- Daily recommendation: 1 hour reading/learning structure + strategy per section, 30 minutes practicing simulations.

### FASE 3 — Etapa FINAL de la preparación (p.22)
- **Recommended duration: days 1–7** (same day-numbering caveat as Phase 2).
- Steps:
  1. Complete as many Workbook exercises as possible to build confidence.
  2. Run full exam simulations (Workbook & Answerbook EXTRAS) and self-correct.
  3. Log recurring errors (verb tenses, limited vocabulary, confusing phrasing) and review them.
  4. Reinforce Speaking specifically — called out as the first part of the exam and the one causing the most nerves, so it should be your strongest.
  5. Final full vocabulary review, since vocabulary matters across all parts.
- Daily recommendation: 1 hour Workbook + simulations, 30 minutes general review.

---

## 5. Sample Questions / Prompts (by skill/part)

### Speaking
- **Part 1** (p.26): "How do you spend your free time?" / "How is your hometown?" / "What is your favorite food?" / "How is your family?"
- **Part 2** (p.27, image-description opener is fixed-format, not a literal fixed sentence — worked example given, p.30): produces answers like *"Overall, the picture seems to show a group of people having a good time..."*
- **Part 4** worked example (p.36): "1. Tell us about a time when you felt alone. 2. Do you prefer to enjoy the time alone or with people? 3. Tell me ways to spend time alone."

### Listening
- No literal audio-script sample questions are given in this guide (only task-type descriptions, p.38) — **[REVIEW REQUIRED: no verbatim example items for Listening, unlike the other 3 skills — likely covered by audio content in the separate Workbook, not reproducible here.]**

### Writing
- **Part 1** (p.42): "What do you do?" / "What is your favourite colour?" / "What time do you get up?" / "When is your birthday?"
- **Part 2** (p.43): "Please tell us about what you use technology for most often and why" / "What is your favorite sport and why?" / "Please, tell us what kind of movies you like."
- **Part 4** template opener (p.45): *"Hi (Nombre inventado), I hope this email finds you well. How have you been? I have recently seen club's email, and it made me think of you..."*

### Reading
- **Part 1** (p.48, rendered image): fill-in-the-blank email — *"Hey Lewis, Can you [do] me a favour?.. I have a work meeting [ ] 6:00pm. I won't be home on time to [ ] dinner..."* signed "Love, Helen."
- **Part 2/3** (p.49, rendered image): sentence-ordering task, printer setup instructions — e.g. "Turn on your PC and connect a USB cable from the printer to the computer." / "In your document, go to 'File', find and press the option 'Print'..."
- **Part 4** (p.51, rendered image): 4-person opinion forum on travel habits ("How do you spend your free time?") with questions like "spends a lot of money on holiday?", "enjoys outdoor activities?", "is learning a new skill?"
- **Part 5** (p.52, rendered image): heading-matching task on a text titled "The FIFA World Cup," with heading options including "Humble Beginnings," "Record Holders," "The Future of The World Cup."

---

## Page-Reference Index (major sections)

| Section | Pages |
|---|---|
| Cover / legal notice / index (TOC) | 1–4 |
| Marketing/motivational framing ("APTIS is a game", "guía estratégica") | 5–8 |
| Introduction — what is APTIS, why choose it | 9–10 |
| Exam structure overview + scoring | 11–12 |
| Registration walkthrough (7 steps) | 13–18 |
| Study Plan Phase 0 | 19 |
| Study Plan Phase 1 | 20 |
| Study Plan Phase 2 | 21 |
| Study Plan Phase 3 | 22 |
| Speaking section divider | 23 |
| Speaking structure, strategies, key phrases/connectors | 24–25 |
| Speaking Part 1 | 26 |
| Speaking Part 2 (vocab + template + example) | 27–30 |
| Speaking Part 3 (vocab + template + example) | 31–33 |
| Speaking Part 4 (template + example) | 34–36 |
| Listening section divider | 37 |
| Listening structure & question types | 38 |
| Listening strategies | 39 |
| Writing section divider | 40 |
| Writing structure & strategies | 41 |
| Writing Part 1 | 42 |
| Writing Part 2 | 43 |
| Writing Part 3 | 44 |
| Writing Part 4 | 45 |
| Writing Part 5 | 46 |
| Reading section divider | 47 |
| Reading structure + Part 1 (+ example image) | 48 |
| Reading Parts 2/3 (+ example image) | 49 |
| Reading strategies (connectors for ordering) | 50 |
| Reading Part 4 (+ example image) + strategies | 51 |
| Reading Part 5 (+ example image) + strategies | 52 |
| Closing / motivational wrap-up | 53 |

---

## Summary of REVIEW REQUIRED flags (7 total)

1. Page-count mismatch: task brief said 150 pages; actual document is 53 pages (verified two ways).
2. Listening timing contradiction: 40 min (overview table) vs 25 min (Listening section text).
3. Reading part-count contradiction: "4 partes" (overview) vs 5 explicitly numbered parts in the section.
4. Writing time contradiction: 50 min total (overview) vs part times summing to 60 min.
5. Speaking part-count vs part-count sum is a minor ~3-minute unaccounted gap (12 min stated vs ~9 min from summed part times) — noted as a gap, not a hard contradiction.
6. CORE has no dedicated per-part breakdown, strategy list, or example in this guide — incomplete relative to the other 4 skills (likely deferred to companion PDFs).
7. Study Plan's "30 días" framing vs. Phases 1–3 each independently labeled "días 1–X" (ambiguous whether cumulative or per-phase), and Phase 0 has no explicit day allocation at all.
