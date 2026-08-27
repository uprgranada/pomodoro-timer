# CERTISTEP — Auditoría de contenido pendiente (2026-08-26, actualizado 2026-08-27)

Versión con formato visual: ver el Artifact "CERTISTEP Content Audit" enviado al usuario en el chat
(pendiente de una nueva versión que refleje la actualización de 2026-08-27 más abajo).
Este fichero es la copia de referencia en el repo, con el mismo contenido en texto plano.

**Actualización 2026-08-27** — el usuario aportó una carpeta ("Material Pendiente") con:
1. `GRAMMAR ANSWERS KEY.pdf` (184 respuestas) → cruzado con las 184 preguntas ya extraídas del
   Workbook (p.38-59, no p.75-76 como se estimó originalmente) y cargado como
   `certistep/core/database/src/main/assets/seed/grammar_exercises.json` (16 ejercicios CORE,
   `hasAnswerKey: true`). **Resuelto.**
2. `Vocabulario B2-C completo.pdf` (362 términos) → fusionado en `vocabulary.json` como nueva
   categoría "Vocabulario Avanzado (B2-C)" (antes hueco real de fábrica del PDF original, ver
   sección 3). **Resuelto.**
3. ~~Carpeta `Listening/`~~ — **Resuelto 2026-08-27 (Tests 2-6 completados)**: los 6 tests completos
   (24 ejercicios, 179 preguntas, ~167MB de audio en `assets/audio/listening/test{1-6}/`) están
   cargados en `listening_exercises.json`. Formato Cambridge FCE, sin key — **no es el formato
   oficial de APTIS**, disclaimer visible en la app. Único hueco real: el Test 2, Parte 1 solo trae
   7 situaciones en vez de 8 (la propia fuente las trae así) y falta el archivo de audio de la
   pregunta 6 (salto de numeración Track16→Track18, sin Track17) — la pregunta se mantiene visible
   en la app como pregunta de solo texto en vez de desaparecer silenciosamente (se amplió
   `ListeningPlayerScreen` para soportar preguntas sin audio). El resto de los 5 tests están
   completos sin incidencias.
4. `CERTISTEP.png` → revisado; es una lámina compuesta de mockup (~80 iconos en miniatura sobre un
   único archivo aplanado), no exports individuales utilizables. **No resuelve** la necesidad de
   logo/icono vectorial ni de insignias adicionales (ver sección "Lo que se necesita del usuario").

Separa tres cosas: (A) errores/contradicciones que ya vienen así en el material comprado — solo FYI,
sin acción posible; (B) contenido ya extraído y verificado, pendiente de cargar en la app — trabajo
futuro propio, sin necesitar nada del usuario; (C) huecos reales donde sí se necesita algo del usuario.

## 1. Complete APTIS Guide (53 pág. reales, no 150) — 100% extraído

Contradicciones internas del propio documento (FYI):
- p.11 vs p.38: Listening 40min (tabla) vs 25min (texto).
- p.11 vs p.48-52: Reading "4 partes" (tabla) vs 5 partes numeradas (texto).
- p.11 vs p.41-46: Writing 50min totales (tabla) vs 60min sumando partes (3+7+10+20+20).
- p.24: Speaking 12min declarados vs ~9min sumando partes (hueco menor).
- p.11-12: Core sin desglose por partes, estrategias ni ejemplo propio.
- p.19-22: plan "30 días" no cuadra explícitamente con los rangos de fase (10+7+7=24).

## 2. Essential Grammar A1-C1 (142 pág. reales, no 182) — 100% extraído (incl. pasada OCR)

~~Pendiente de cargar en la app (ya transcrito, solo falta seed)~~ — **Resuelto 2026-08-27**:
- ~~p.43-45: tabla de verbos irregulares (90 verbos).~~ Eran 154, no 90 (la cifra "90" de la
  auditoría original estaba mal). Cargados como nuevo topic "Verbos Irregulares (tabla completa)"
  (nivel Extra) en `grammar.json`, visible desde la pantalla de Grammar.
- ~~p.47-48: lista de verbos más usados.~~ 90 verbos cargados como nueva categoría de Vocabulary
  "100 Verbos Más Usados (Grammar)" en `vocabulary.json` (con flashcards + repaso espaciado).
- ~~p.130-131: tabla ampliada de Connectors (registro informal/formal).~~ 23 conectores cargados en
  `connectors.json`; se añadieron los campos `formalEquivalent`/`example` al modelo de Connector
  (Room v5→v6) para no perder el contraste informal/formal ni los ejemplos de la fuente.

**Actualización 2026-08-27 (revisión pedida por el usuario) — estado de cada error:**
- ~~p.47-48: "to provide"/"to break" con traducción mal o vacía; "to hear" duplicado.~~
  **Corregido**: `to provide` → "proveer" (ya estaba entre paréntesis en la propia columna inglesa,
  no inventado); `to break` → "romper" (traducción obvia y no ambigua); las dos entradas duplicadas
  de "to hear" se fusionaron en una sola ("oír / escuchar") para no repetir la misma flashcard dos veces.
- **p.96: Future Perfect Simple, cabecera "will have" en vez de "will not have"** — ya estaba
  corregido desde antes (`grammar.json` ya traía la forma correcta "will not have" en
  `structureNegative`, con un campo `commonErrors` documentando el error de origen). Sin cambios
  necesarios.
- **p.41, p.46, p.90, p.91, p.92 (Present/Past Continuous, Present Perfect Simple/Continuous, Past
  Perfect Simple)** — revisados uno a uno: el error concreto que describes vive en la tabla
  detallada por pronombre (afirmación/negación/interrogación, singular/plural) que se recuperó por
  OCR en `01b-essential-grammar-extract-visual.md`, pero **esa tabla detallada nunca llegó a
  cargarse en la app** — lo que hay en `grammar.json` para estos 5 temas es una fórmula genérica
  simplificada (p.ej. "Sujeto + am/is/are + not + verbo-ing"), que ya es correcta en sí misma y no
  reproduce el fallo puntual de una fila concreta. Es decir: **no hay nada que corregir en la app
  porque el error nunca entró**, no porque lo hayamos dejado pasar. Si quieres, puedo cargar las 5
  tablas completas por pronombre (ya las tengo revisadas y lo que habría que corregir identificado)
  — sería una mejora de contenido, no solo una corrección.
- **p.43-45: orden alfabético de páginas** — no aplica como "corrección": la tabla de verbos
  irregulares ya se cargó reordenada alfabéticamente (ver arriba), el orden físico de las páginas
  del PDF nunca se refleja en la app.
- **p.114: "wish", ejemplo duplicado** — esta sección ("Liking Expressions — Advanced") no está
  cargada en la app en absoluto todavía (no existe ningún topic "Wish" en `grammar.json`), así que
  tampoco hay nada que corregir ahí por ahora; sería contenido nuevo, no una corrección.
- **p.34: "5.1.1" repetida; p.35-37: "5.2" reutilizado** — son numeraciones internas de las
  secciones del PDF original. La app nunca almacena esa numeración (cada tema de Grammar solo
  tiene un nombre, no un número de sección), así que no existe nada que corregir aquí tampoco.

Para verificar visualmente:
- p.13-14: tabla -ED/-ING y vocabulario de adjetivos, columnas descuadradas por marca de agua.

## 3. Essential Vocabulary A1-C1 (59 pág. reales, no 97) — 100% extraído de lo que existe

**Hueco real en el origen**: p.41-50 (10 páginas), sección "VOCABULARIO B2-C LEVEL" completamente
en blanco en el PDF — error de exportación del autor. Por esto la portada promete "+2000 palabras"
y la cifra real es ~1.116.

~~Pendiente de cargar en la app~~ — **Resuelto 2026-08-27**: se lanzó una re-extracción completa de
las páginas 4-39 (agente en segundo plano, ver `docs/content-analysis/02b-essential-vocabulary-bloque1-complete.md`
para el detalle íntegro). Resultado: **989 entradas** (no ~987 como estimaba la portada, ni ~45 como
tenía la muestra parcial de Fase 0). Se sustituyeron las ~53 entradas de muestra que ya existían en
`vocabulary.json` (mismo `sourceDocument`) por estas 989, repartidas en 30 categorías temáticas (12
ya existían — Salud, Viajes y Vacaciones, Comidas, Cocina, Tecnología, Tiempo, Clima, Sentimientos,
Deportes, Ocio, Cuerpo, Salud Emocional — y 18 son nuevas: Material Escolar, Trabajo, Casa y Hogar,
Rutina y Vida Diaria, Compras y Consumo, Transporte y Movilidad, Cultura y Sociedad, Medio Ambiente,
Ciencia y Espacio, Política y Ciudadanía, Economía y Finanzas, Relaciones Humanas, Arte y
Creatividad, Internet, Emergencias, Naturaleza, Servicios Públicos, Comparar Imágenes — esta última
es vocabulario de apoyo para Speaking Part 2/3, páginas 38-39 del PDF). Solo 2 entradas genuinamente
truncadas en la fuente (p.16, "fridge/refrigerator" y "sink" — interferencia de marca de agua),
marcadas `[REVIEW REQUIRED]` en el propio campo de traducción, no inventadas.
- p.52-59: bloque "Para profesores" (129 palabras) — excluido por decisión del usuario, no releído.

Para verificar visualmente:
- p.4, 6, 16, 37, 56: tablas con columnas descuadradas por marca de agua.
- p.19: "Guilty" ilegible en la extracción bruta (traducción correcta); "Embarrassed"/"Ashamed" comparten traducción.

## 4. Workbook + Answerbook (88 pág. reales, no 76) — 100% extraído

**Huecos reales en el origen**:
- ~~p.75-76: answer key de "Master Aptis Grammar" (184 preguntas, no 174 como se estimó
  originalmente) prácticamente en blanco.~~ **Resuelto 2026-08-27** — el usuario aportó
  `GRAMMAR ANSWERS KEY.pdf` con las 184 respuestas; cargadas en `grammar_exercises.json`.
- ~~p.37: ejercicio "Spelling" listado en el índice pero inexistente en el libro.~~ **Confirmado
  2026-08-27**: se omite, tal y como ya se venía haciendo (nunca se cargó porque no existe).
- ~~p.78: Vocabulary I pregunta 25 sin respuesta en el key~~ — **Resuelto 2026-08-27**: se descubrió
  que "Aptis Vocabulary I" nunca se había cargado en la app (solo II y III). Se lanzó una
  re-extracción completa (páginas reales confirmadas: 61-62, ver
  `docs/content-analysis/03d-workbook-vocabulary1-complete.md`) y se cargaron sus 5 tareas (26
  preguntas) en `reading_exercises.json`, bajo CORE/Vocabulary igual que II y III. La pregunta 25
  ("gale-force ___") no tenía respuesta impresa en el key original (se confirmó que es un defecto
  genuino de paginación del PDF, no un fallo de extracción) — se usó la respuesta **A) winds**
  aportada por el usuario, dejando constancia explícita en el `explanation` de que no viene del key
  original. Un segundo hallazgo menor: la Task 3 dice "(A-K)" en las instrucciones pero el banco
  solo llega a J — transcrito verbatim, sin corregir.

~~Solo existen fuera del PDF (enlaces externos)~~ — **Resuelto 2026-08-27**: el usuario aportó las
URLs reales (antes solo se sabía que existían, no cuáles eran). Se creó una función nueva en la
app, "Recursos externos" (accesible desde Profile), con 11 enlaces reales agrupados por categoría —
`ExternalResourceEntity`/DAO nuevos, seed `external_resources.json`, pantalla con `LocalUriHandler`
para abrir cada enlace en el navegador (Room v6→v7):
- p.84: 6 vídeos de YouTube (Speaking) + 1 enlace adicional de playlist aportado por el usuario (7 en total).
- p.85: plataforma interactiva de Reading — el libro cita masteraptis.com; el usuario aportó
  englishrevealed.co.uk como alternativa real.
- p.86: sets interactivos de Listening — **el contenido real de este bloque ya está cargado en la
  app** (Listening Test 1-6, ver arriba); el enlace se guarda solo como referencia.
- p.87: enlaces de Grammar avanzada / Vocabulario (examenglish.com).
- Adicional: simulaciones completas de examen APTIS (aptisweb.com/aptis-exam-library) — no estaba
  en la auditoría original, aportado ahora por el usuario.

~~Pendiente de cargar en la app~~ — **Resuelto 2026-08-27**: re-extracción completa vía agente en
segundo plano (ver `docs/content-analysis/03c-workbook-mocktest2-complete.md` para el detalle
íntegro, incluye un mapa de páginas corregido — casi todos los rangos estimados originalmente
estaban desplazados 13-16 páginas respecto a la posición real, mismo patrón recurrente del
proyecto). Todo cargado y verificado (`assembleDebug` + tests en verde):
- **Mock Speaking Test II** (p.9-11, sin key): 4 ejercicios nuevos de Speaking (Part 1-4). Las
  imágenes originales de Part 2/3 no son extraíbles del PDF; se sustituyeron por imágenes ya
  aportadas por el usuario con temática similar (familia/relaciones), dejando constancia de la
  sustitución en el campo de fuente de cada ejercicio.
- **Mock Reading Test II** (p.18-23, key en p.74, no "p.75-88" como se estimaba): 4 ejercicios
  nuevos de Reading (25 preguntas). 2 entradas del key resultaron ser "fantasma" (restos sin
  corregir del formato del key del Test I: "00) L" y "0) I" no corresponden a nada en el Test II) —
  documentadas, no usadas; 1 letra de ordenar-frases se infirió por eliminación + cruce con el key
  al no sobrevivir su glifo en la capa de texto del PDF (marcado explícitamente como inferencia).
- **Mock Writing Test II + Practice Test 3** (p.28-31 y 32-35, no "p.28-33" — el bloque es más largo
  de lo estimado; sin key): 2 ejercicios nuevos de Writing, 11 tareas cada uno (formulario + 3
  respuestas de chat + 2 emails).
- **Aptis Vocabulary II y III** (p.62-64 y 64-65, no "p.49-51" — esas páginas siguen dentro de la
  sección de Grammar): 10 ejercicios nuevos bajo CORE/Vocabulary (50 preguntas con key completo).
  Un emparejamiento del key (Vocabulary II, "decline"→prohibit / "ban"→cut) encaja peor de lo
  esperado semánticamente — verificado que no es fallo de extracción, se dejó tal cual aparece en
  el key con la advertencia correspondiente.
- **Extra Grammar Task 2** (p.68-69, no "p.52" — key confirmado en p.82 como se predijo): 17 de 18
  preguntas cargadas; la pregunta 1 se omitió porque el key de la fuente da la respuesta "D" pero
  el documento solo imprime opciones A/B/C para esa pregunta — error genuino de la fuente sin
  respuesta determinable, no se adivinó ninguna. También se corrigió la página de "Extra Grammar
  Task 1" (ya cargado desde antes) de p.51 a la p.67 real.

## Lo que se necesita del usuario

**Necesario:**
1. ~~Imágenes para Speaking Part 2/3~~ — **Resuelto 2026-08-27 (segunda entrega del usuario)**: 12
   imágenes reales aportadas (`Imagenes para Speaking/`), a diferencia de `CERTISTEP.png` estas SÍ
   son exports individuales utilizables. Cargadas como 8 ejercicios de Part 2 (1 imagen cada uno) +
   4 ejercicios de Part 3 — nuevo, no existía antes — (comparación de 2 imágenes cada uno, ya
   venían como un único PNG con las 2 fotos apiladas). Q1 reutiliza el formato fijo real
   ("Can you describe this picture...") documentado en el Complete Guide p.27; Q2/Q3 son generadas
   por la app (marcadas como tal en `sourceDocument`, nunca atribuidas a un documento fuente que no
   las contiene) ya que ningún documento fuente trae preguntas verbatim ligadas a estas imágenes
   concretas. Nuevo componente `AssetImage` en `core:ui` para mostrar imágenes desde `assets/`
   (antes solo existía el patrón para audio). Room v5→v6 (solo por el cambio de Connectors, ver
   arriba — este punto no necesitó cambio de esquema, ya existía `imageRef` en `QuestionEntity`).
2. ~~Audio para Listening~~ — **Resuelto 2026-08-27**: los 6 tests completos (Test 1-6) están
   cargados con audio real.

**Opcional:**
3. ~~Vocabulario B2-C alternativo~~ — **Resuelto 2026-08-27** (362 términos aportados por el usuario).
4. ~~Answer key de Master Aptis Grammar~~ — **Resuelto 2026-08-27** (184 respuestas aportadas).
5. Logo/icono en vectorial — **sigue pendiente**. `CERTISTEP.png` aportado el 2026-08-27 es una
   lámina compuesta de mockup, no exports individuales; no sirve como sustituto.
6. Insignias de logros adicionales — **sigue pendiente**, por el mismo motivo que el punto 5.
