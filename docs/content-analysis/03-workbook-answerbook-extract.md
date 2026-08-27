# APTIS Workbook + Answerbook — Structured Extraction

**Source:** `3 WORKBOOK + ANSWERBOOK A1-C1 - Master APTIS.pdf` (Agustin Mata / masteraptis.com)

**[REVIEW REQUIRED: page-count discrepancy]** The task brief stated 76 pages. Verified independently via `pdftotext` page-boundary probing (binary search on `-f N -l N` extraction until pages returned empty output): the actual document is **88 pages**. Page 88 is an explicit closing "MAS RECURSOS" resource-links page, confirming the document ends there by design. All 88 pages were extracted and read in full, in four ~20-page chunks (1–20, 21–40, 41–60, 61–88) via `pdftotext -layout`, since the Read tool's PDF-render path (`pdftoppm`) is not installed in this environment — `pdftotext` gave complete, verifiable text-layer coverage instead (form-feed / page-count cross-checked twice). Coverage is complete: 88/88 pages, 0 pages skipped.

A recurring visual watermark ("MASTER APTIS" / "CERTIFÍCATE RÁPIDO", interleaved character-by-character with body text in the raw extraction on many pages) and the page footer ("www.masteraptis.com — Agustin Mata - uprgranada@gmail.com") have been cleaned out of all quotes below. Spanish diacritics were mangled by the extractor (e.g. "artículo" → "art�culo"); reproduced Spanish text below has been manually corrected.

---

## 1. Document Organization

This is **not** organized by CEFR level, and only loosely by skill. Its real structure is two parallel halves:

1. **WORKBOOK** (pages 5–71): practice material, grouped by **skill**, then within Grammar/Vocabulary by **topic/test**, with **no answers inline**.
2. **ANSWERBOOK** (pages 72–83): a **separate, clearly-labelled section** at the back ("READING ANSWER", "GRAMMAR ANSWER", "VOCABULARY ANSWER", "GRAMMAR & VOCABULARY ANSWER"), mirroring the Workbook's section order and giving answer-key letters/numbers only — **no worked explanations anywhere in this document** (see §5).
3. Pages 84–88 are **not exercises at all** — they are link-out pages to external YouTube videos and an interactive web platform (masteraptis.com) for Speaking, Reading, Listening, and advanced Grammar/Vocabulary practice. Flagged in §4.

High-level table of contents (as printed on pages 3–4):

| Workbook section | Contents |
|---|---|
| SPEAKING | Mock Speaking Exam I, II |
| READING | Mock Reading Exam I, II |
| WRITING | Mock Writing Exam I, II (+ an unlisted "Practice Test 3") |
| MASTER APTIS GRAMMAR | 17 grammar topics (one, Spelling, is missing from the actual body — see §6.2) |
| VOCABULARY | Aptis Vocabulary I, II, III |

| Answerbook section | Contents |
|---|---|
| READING ANSWER | Keys for Mock Reading Exam I, II |
| GRAMMAR ANSWER | Intended keys for the 17 grammar topics — **effectively blank**, see §6.3 |
| VOCABULARY ANSWER | Keys for Aptis Vocabulary I, II, III |
| EXTRA GRAMMAR & VOCABULARY | A bonus combined Grammar (25Q) + Vocabulary (25Q) test, **with its own keys**, printed near the end of the Workbook (pp.67–71) and answered on pp.82–83 |

There is **no Listening section** in this print Workbook at all (Listening only appears as external interactive links on p.86).

---

## 2. Exercise Inventory

Legend for **Type**: MC-3 = 3-option multiple choice; MC-2 = 2-option multiple choice; ORDER = sentence-ordering; BANK-GAP = fill gap from a shared word bank (each option used once); SYNONYM = match word to closest-meaning synonym from a bank; COLLOC = match word to its most common collocate from a bank; HEADING = match paragraph to heading; OPEN-SPOKEN = unscripted spoken response (no fixed answer); OPEN-WRITTEN = free-text writing task (no fixed answer, quality-graded).

### 2.1 SPEAKING (pages 5–11) — open response, no answer key exists for this skill by design

| Exercise | Category | Type | # Prompts | Page |
|---|---|---|---|---|
| Mock Speaking Test I – Part 1 | Speaking Part 1 (personal Qs) | OPEN-SPOKEN | 3 (30s each) | 6 |
| Mock Speaking Test I – Part 2 | Speaking Part 2 (1 image) | OPEN-SPOKEN | 3 (1 describe + 2 opinion, 45s each) | 6–7 |
| Mock Speaking Test I – Part 3 | Speaking Part 3 (2 images) | OPEN-SPOKEN | 3 (1 compare + 2 opinion, 45s each) | 7 |
| Mock Speaking Test I – Part 4 | Speaking Part 4 (long monologue) | OPEN-SPOKEN | 3 linked Qs (1 min prep + 2 min speaking) | 8 |
| Mock Speaking Test II – Part 1 | Speaking Part 1 | OPEN-SPOKEN | 3 | 9 |
| Mock Speaking Test II – Part 2 | Speaking Part 2 | OPEN-SPOKEN | 3 | 9 |
| Mock Speaking Test II – Part 3 | Speaking Part 3 | OPEN-SPOKEN | 3 | 10 |
| Mock Speaking Test II – Part 4 | Speaking Part 4 | OPEN-SPOKEN | 3 | 11 |

### 2.2 READING (pages 12–24) — answer key present in full

| Exercise | Category | Type | # Qs | Page |
|---|---|---|---|---|
| Mock Reading Test I – Task 1 | Reading Part 1 (cloze letter) | MC-3 | 5 (+ example 0) | 13 |
| Mock Reading Test I – Task 2 | Reading Part 2 (sentence order) | ORDER | 6 (+ example A) | 13 |
| Mock Reading Test I – Task 3 | Reading Part 3 (banked cloze) | BANK-GAP | 7 (+ example 00) | 14 |
| Mock Reading Test I – Task 4 | Reading Part 5 (heading match) | HEADING | 5 (+ example 0) | 15–17 |
| Mock Reading Test II – Task 1 | Reading Part 1 (cloze letter) | MC-3 | 5 (+ example 0) | 18 |
| Mock Reading Test II – Task 2 | Reading Part 2 (sentence order) | ORDER | 6 (+ example A) | 18–19 |
| Mock Reading Test II – Task 3 | Reading Part 3 (banked cloze) | BANK-GAP | 7 (+ example 00) | 19–20 |
| Mock Reading Test II – Task 4 | Reading Part 5 (heading match) | HEADING | 7 | 21–23 |

Reading total: 8 exercises, **48 scored questions**, all answered in the key (p.73–74).

### 2.3 WRITING (pages 24–36) — open response, no answer key by design

| Exercise | Category | Type | # Items | Page |
|---|---|---|---|---|
| Mock Writing Test I – Task 1 | Writing Part 1 (short answers, 3–5 words) | OPEN-WRITTEN | 3 Qs | 25 |
| Mock Writing Test I – Task 2 | Writing Part 2 (form, 20–30 words) | OPEN-WRITTEN | 1 | 25 |
| Mock Writing Test I – Task 3 | Writing Part 3 (chat replies, 30–40 words each) | OPEN-WRITTEN | 3 turns | 25–26 |
| Mock Writing Test I – Task 4 | Writing Part 4 (email, ~50 words) | OPEN-WRITTEN | 1 | 26 |
| Mock Writing Test I – Task 5 | Writing Part 5 (email, 120–150 words) | OPEN-WRITTEN | 1 | 27 |
| Mock Writing Test II – Task 1–5 | same 5-part structure | OPEN-WRITTEN | 3+1+3+1+1 | 28–29 |
| Practice Test 3 – Task 1–5 (unlabeled 5th task) | same 5-part structure | OPEN-WRITTEN | 3+1+3+1+1 | 30–33 |

Writing total: 15 exercises, **27 open-response items**, no answer key (correct — Writing is quality-graded in the real exam, not right/wrong).

### 2.4 MASTER APTIS GRAMMAR (pages 34–59) — **answer key effectively missing, see §6.3**

| # | Topic | Type | # Qs | Page |
|---|---|---|---|---|
| 1 | Modal Verbs | MC-3 | 20 | 34–35 |
| 2 | Past Modals | MC-3 | 10 | 36 |
| 3 | Auxiliary Verbs | MC-3 | 10 | 36–37 |
| 4 | Relative Clauses | MC-3 | 10 | 37–38 |
| 5 | Zero, First & Second Conditional | MC-3 | 20 | 38–39 |
| 6 | Future Forms | MC-3 | 15 | 39–40 |
| 7 | Used To and Would | MC-3 | 10 | 40–41 |
| 8 | Comparative & Superlative | MC-3 | 10 | 41 |
| 9 | -ing & -ed Adjectives | MC-2 | 9 | 41–42 |
| — | **Spelling** | — | **0 (missing — see §6.2)** | expected between 42–42 |
| 10 | Reported Speech | MC-3 | 10 | 42 |
| 11 | Gerund and Infinitive | MC-3 | 10 | 43 |
| 12 | Articles | MC-3 | 10 | 44 |
| 13 | Enough and Too Much | MC-3 | 10 | 45 |
| 14 | Past Simple & Present Perfect | MC-3 | 10 | 45–46 |
| 15 | Narrative Tenses | MC-3 | 10 | 46–47 |
| 16 | Countable, Uncountable & Plural Nouns | MC-2/3 mix | 10 | 47 |

Grammar total: 16 present exercises, **174 scored questions**, **0 answered** in the printed key (17th topic, Spelling, entirely absent).

### 2.5 VOCABULARY — Aptis Vocabulary I, II, III (pages 48–53)

Each test: "(25 questions – 13 minutes)" — matches the official APTIS Vocabulary component format.

| Exercise | Type | # Qs | Page (Vocab I / II / III) |
|---|---|---|---|
| Task 1 – definition matching | BANK-GAP (definition→word) | 5 (+ example 0) | 48 / 49 / 50 |
| Task 2 – sentence-gap matching | BANK-GAP | 5 | 48 / 49 / 50 |
| Task 3 – synonym matching | SYNONYM | 5 | 48–49 / 49 / 50–51 |
| Task 4 – collocation matching | COLLOC | 5 | 49 / 49–50 / 51 |
| Task 5 – collocation matching | COLLOC | 5 | 49 / 50 / 51 |

Vocabulary total: 15 exercises, **75 questions**, 74 answered (1 gap — see §6.4).

### 2.6 EXTRA GRAMMAR & VOCABULARY (bonus combined test, pages 51–53, keys pp.82–83)

| Exercise | Category | Type | # Qs | Page |
|---|---|---|---|---|
| Grammar – Task 1 | CORE Grammar | MC-3 | 7 | 51 |
| Grammar – Task 2 | CORE Grammar | MC-3 | 18 (locally numbered 1–18; see §6.5) | 52 |
| Vocabulary – Task 1 | definition matching | BANK-GAP | 5 (+ example 0) | 52 |
| Vocabulary – Task 2 | sentence-gap matching | BANK-GAP | 5 | 53 |
| Vocabulary – Task 3 | synonym matching | SYNONYM | 5 | 53 |
| Vocabulary – Task 4 | collocation matching | COLLOC | 5 | 53 |
| Vocabulary – Task 5 | collocation matching | COLLOC | 5 | 53 |

Extra G&V total: 7 exercises, **50 questions**, all answered.

### 2.7 Document-wide totals

| Skill | Exercises | Questions/items | Answer key? |
|---|---|---|---|
| Speaking | 8 | 24 prompts | N/A (open) |
| Reading | 8 | 48 | Complete |
| Writing | 15 | 27 items | N/A (open) |
| Grammar (Master Aptis) | 16 (+1 missing) | 174 | **Missing** |
| Vocabulary (Aptis I–III) | 15 | 75 | 74/75 |
| Extra Grammar & Vocabulary | 7 | 50 | Complete |
| **Totals** | **69 exercises** (70 intended) | **398 items** (347 scored/closed-answer + 24 spoken + 27 written) | — |

---

## 3. Answer-Matching Worked Examples (by exercise TYPE)

### TYPE: MC-3 grammar, 3-option cloze — *(Extra Grammar Task 1, p.51; key p.82 — the only Master-Aptis-style grammar drill with a surviving answer key)*

1. "Would you mind if I _____ here? A) sat B) would C) be" → **A) sat**
2. "A: 'Can you help me with this?' B: '________. What do you want me to do?' A) Certain B) Sure C) Agreed" → **B) Sure**
3. "The children were playing in the garden when suddenly it __________ to rain. A) was starting B) had started C) started" → **C) started**
4. "A: 'I brought you a present to say thank you.' B: 'Oh, you shouldn't _________!' A) have B) do C) bring" → **A) have**
5. "If it weren't ____ the quick arrival of the ambulance, he would have died. A) about B) for C) until" → **B) for**

### TYPE: MC-3 grammar, second page of same drill (Extra Grammar Task 2, p.52; key p.82)

1. "He really _________ to clear up the mess he's made himself. A) must B) had C) ought" → key says **"1) D"** `[REVIEW REQUIRED: only options A/B/C ("must"/"had"/"ought") are printed for this item, but the answer key lists "1) D" — either a 4th option exists that text extraction failed to capture (this page has a dense two-column layout), or the key numbering is misaligned with the visible questions. Not guessing at a resolution.]`
2. "There's very ________ we can do about it, I'm afraid. A) few B) little C) much" → key: **2) B** → little
3. "I play ____ guitar in my free time. A) the B) with C) a" → key: **3) A** → the
4. "A: 'We saw a fantastic film last night, _________ we, Mark?' A) weren't B) didn't C) couldn't" → key: **4) B** → didn't
5. "I grew up in a small town ________ is about 20 miles from London. A) which B) where C) it" → key: **5) A** → which

### TYPE: MC-3 grammar, NO key available — *(Master Aptis Grammar / Modal Verbs, p.34)*

1. "You ________ drink the tap water. It's not safe. a) shouldn't b) mustn't c) can't" → `[REVIEW REQUIRED: no answer key exists for this exercise — see §6.3]`
2. "This meeting is not obligatory. You _______________ attend. a) don't must b) don't have to c) don't have" → `[REVIEW REQUIRED: no answer key]`

(All 174 Grammar questions across all 16 topics share this same missing-key problem — represented here by two illustrative items rather than repeating the flag 174 times.)

### TYPE: Reading cloze (MC-3, in a full letter/text) — *(Mock Reading Test I, Task 1, p.13; key p.73)*

Text: "My son, Kevin, left 0) __A__ two months ago and now he is looking for his first 1)______. The problem is that companies always 2)____ they want people with experience..."

| Q | Options | Correct |
|---|---|---|
| 0 (example) | A school / B home / C me | A (school) |
| 1 | A work / B job / C occupation | **B (job)** |
| 2 | A say / B tell / C ask | **A (say)** |
| 3 | A news / B text / C adverts | **C (adverts)** |
| 4 | A making / B having / C doing | **C (doing)** |
| 5 | A earn / B get / C spend | **A (earn)** |

### TYPE: Sentence ordering — *(Mock Reading Test I, Task 2, p.13; key p.73)*

Story about Harland Sanders (KFC founder). Sentence A given as the example opener. Correct order: **A(given) → E → B → G → C → F → D**, i.e.:
- 0) A — "Harland Sanders was born in the USA in 1890..."
- 6) E — "His father died when he was four..."
- 7) B — "That was when he first learned to cook."
- 8) G — "He left home when he was twelve..."
- 9) C — "Over the next nine years Harland developed his secret chicken recipe..."
- 10) F — "In the 1950s he decided to close down his restaurant..."
- 11) D — "Sanders continued to work for KFC as a public spokesman..."

### TYPE: Banked gap-fill (word bank, cloze in a text) — *(Mock Reading Test I, Task 3, p.14; key p.73)*

Text about a Hong Kong hotel selling rooms as homes. Word bank: A. queued, B. interest, C. afford, D. spend, E. residents, F. investors, G. property, H. save, I. lined, J. cost, K. demand, L. rooms.

| Q | Blank context | Correct |
|---|---|---|
| 00 (example) | "sold individual 00____ to be used as homes" | **L (rooms)** |
| 12 | "It's one of the ways 12____ are trying to cope..." | **F (investors)** |
| 13 | "Hundreds of people 13____ up for hours" | **A (queued)** |
| 14 | "a sign there is a 14____ for affordable housing" | **K (demand)** |
| 15 | "Hong Kong's low 15____ rate" | **B (interest)** |
| 16 | "Flats 16____ an average of US$14,000" | **J (cost)** |
| 17 | "residents feel they can no longer 17____ to buy" | **C (afford)** |
| 18 | "efforts to cool down 18____ prices" | **G (property)** |

### TYPE: Heading/paragraph matching — *(Mock Reading Test I, Task 4, p.15–17; key p.73)*

Text about the history of pizza, 6 numbered paragraphs (0–5), headings A–I (3 distractors).

| Paragraph | Correct heading |
|---|---|
| 0 (example) | **I** — "Nothing compares to the original" |
| 19 (para 1) | **F** — "Where it comes from" |
| 20 (para 2) | **E** — "You can be thankful for the poor" |
| 21 (para 3) | **H** — "Tribute to the First Lady" |
| 22 (para 4) | **A** — "Domestic specialties for the whole country" |
| 23 (para 5) | **C** — "The reason why we can't take it home from the supermarket" |

### TYPE: Definition-matching (banked) — *(Aptis Vocabulary I, Task 1, p.48; key p.78)*

Bank: A. grow, B. control, C. increase, D. cut, E. permit, F. improve, G. examine, H. limit, I. prohibit, J. deteriorate, K. disagree.

| Q | Definition | Correct |
|---|---|---|
| 0 (example) | "To argue is to __." | **K (disagree)** |
| 1 | "To check is to _______" | **G (examine)** |
| 2 | "To restrict is to ______" | **H (limit)** |
| 3 | "To ban is to _________" | **I (prohibit)** |
| 4 | "To boost is to _______" | **C (increase)** |
| 5 | "To allow is to _______" | **E (permit)** |

### TYPE: Synonym matching — *(Aptis Vocabulary I, Task 3, p.48; key p.78)*

| Word | Correct synonym |
|---|---|
| 11. generic | **F (general)** |
| 12. provisional | **D (temporary)** |
| 13. envision | **H (visualise)** |
| 14. supervise | **C (manage)** |
| 15. impose | **J (enforce)** |

### TYPE: Collocation matching — *(Aptis Vocabulary I, Task 4, p.49; key p.78)*

| Word | Correct collocate |
|---|---|
| 16. completely | **G (useless)** |
| 17. steady | **H (progress)** |
| 18. make | **A (a mistake)** |
| 19. unacceptable | **I (behaviour)** |
| 20. strongly | **B (suggest)** |

`[REVIEW REQUIRED: Aptis Vocabulary I, Task 5, Q25 ("gale-force ___") has no answer in the key on p.78 — only 21) B, 22) D, 23) G, 24) E are printed; Q25 is silently skipped.]`

### TYPE: Open-written response — *(Mock Writing Test I, Task 5, p.27)*

Prompt: "Now, write an email to the Customer Service Team, explaining your feelings about the notice and suggesting possible alternatives. Write 120–150 words. You have 20 minutes." — No fixed answer; scored on language quality/coherence in the real exam, so the app schema should treat this as a free-text prompt with **no answer key field**, possibly with a rubric/checklist instead.

### TYPE: Open-spoken response — *(Mock Speaking Test I, Part 2, p.6)*

Prompt: "Can you describe this picture in detail for me (BEEP) (45 seconds)" + "Tell me about a time when you laughed a lot. (BEEP)" + "Do people from different countries laugh at the same things? (BEEP)" — requires an **image** (not reproducible — see §4) and has no fixed answer.

---

## 4. Non-Text-Reproducible References (audio/image/external)

- **All Speaking exercises** (pp.6–11, 8 exercises) reference an implied **image prompt** for Parts 2–4 (e.g. "Can you describe this picture in detail for me", "Look at the photograph") that is not embedded as extractable content in this PDF — likely a separate image insert not captured by text extraction, or intentionally left for the interactive/video version. Flagged as needing a real image asset for the app.
- **Page 84 "PRÁCTICA SPEAKING"**: 6 sets of external **YouTube video links** (mock speaking test videos + spoken model answers), e.g. `youtu.be/V1cwBVyJd2w` (Test 1), `youtu.be/gprG90iNP7I` (Test 1 answers), etc. Not reproducible; would need video download/transcription if the app wants this content.
- **Page 85 "PRÁCTICA READING"**: links to an external interactive web platform with 3 columns (Reading Part 1/2/3, 13–15 exercises each) plus a 4th list (Reading Part 4, "READING 1"–"READING 14"). No question text present — just navigation labels ("EXERCISE 1"..."EXERCISE 15", "Haz click"). Would need to scrape masteraptis.com directly to get content.
- **Page 86 "PRÁCTICA LISTENING"**: links to 6 external interactive **Listening** sets (Listening 1–6), each with Parts 1–4. This is the *only* place Listening appears in this document, and it is 100% external/audio-based — no audio files or transcripts included in this PDF. Flagged: the app's Listening question bank cannot be sourced from this Workbook and needs another source (likely the "Complete Guide" or a dedicated audio pack).
- **Page 87 "GRAMMAR & VOCABULARY" interactive links**: "ENLACE EJERCICIOS GRAMÁTICA AVANZADA" (Exercises I–VI) and "ENLACE EJERCICIOS VOCABULARIO" (Exercises I–VI) — again just navigation labels linking out, no content captured.

---

## 5. Explanations Alongside Answers

**None found anywhere in this document.** Every answer key in the Answerbook (Reading, Vocabulary I–III, Extra Grammar & Vocabulary) is a bare list of question-number → letter/number pairs with no rationale, grammar rule reference, or "why this is correct" text. This is a notable contrast with what might be expected from the "Complete Guide" companion volume. For the app's "explanation" field, this Workbook can supply **question + correct answer** pairs only — explanation text will need to be authored separately or sourced from the Complete Guide / Essential Grammar volumes.

---

## 6. REVIEW REQUIRED Flags (summary — 5 total)

1. **Page-count discrepancy**: task brief said 76 pages; verified actual is **88 pages** (see header note).
2. **Missing Spelling exercise**: listed in the Grammar Contents/TOC (p.37, between "-ING AND -ED ADJECTIVES" and "REPORTED SPEECH") but **no such exercise exists anywhere in the book** — the page flow goes directly from -ing/-ed Adjectives (p.41–42) to Reported Speech (p.42) with no gap or blank page. This looks like a genuine content omission in the source, not an extraction failure (no orphan page was found, no page break unaccounted for).
3. **Grammar Answer key is effectively blank**: the "GRAMMAR ANSWER" section (p.75–76) — intended to key all 174 questions across the 16 Master Aptis Grammar topics (Modal Verbs, Past Modals, ..., Countable/Uncountable Nouns) — contains only the header "Grammar: Answers" and two stray page-number-looking digits ("20", "20"), with zero actual answer letters. This is either a production error in the source PDF or content that exists only as an unextractable image; either way, **none of the 174 Grammar questions in this Workbook can be verified against an answer key from this document**.
4. **Incomplete Vocabulary key**: Aptis Vocabulary I, Task 5, Question 25 ("gale-force ___") has no answer printed in the key (p.78) — only Q21–24 are answered, leaving Q25 unresolved.
5. **Extra Grammar Task 2 numbering restarts** at 1 (p.52, key p.82) instead of continuing from Task 1's 1–7 (which would imply 8–25). This is likely just a per-page print convention rather than an error, but the app's data model should track a `task_local_number` distinct from a `global_question_index` to avoid collisions when importing this exercise.

---

## 7. Schema Mapping Notes

Suggested field mapping for a Question/Answer/Exercise DB, based on what this document actually provides:

- **Exercise**: `id`, `title` (e.g. "Mock Reading Test I – Task 3"), `skill` (Speaking/Reading/Writing/Grammar/Vocabulary), `category`/`topic` (grammar topic name or "Reading Part 3"), `cefr_level` (mostly not stated per-exercise in this doc — omit or mark null), `exercise_type` (enum matching §2's Type legend), `question_count`, `source_page_start`, `source_page_end`, `has_answer_key` (boolean — many Grammar exercises are `false`).
- **Question**: `exercise_id`, `local_number` (as printed, may reset per task), `global_index` (assigned by importer), `prompt_text`, `options` (array, 2–3 items for MC types; word-bank array for BANK-GAP/SYNONYM/COLLOC/HEADING/ORDER types), `image_ref`/`audio_ref` (nullable — populate for Speaking/Listening once assets are sourced elsewhere).
- **Answer**: `question_id`, `correct_option` (nullable if key missing — see flags above), `explanation` (nullable — always null for this source, per §5).
