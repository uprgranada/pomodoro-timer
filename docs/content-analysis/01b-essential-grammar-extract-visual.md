# Essential Grammar — Visual/Image Content Extract (Supplement)

Source: `C:\Users\uprgr\Documents\APTIS\1 ESSENTIAL GRAMMAR A1-C1 - Master APTIS.pdf` (142 pages, personal purchased copy, watermarked "Agustin Mata - uprgranada@gmail.com").

This file supplements `01-essential-grammar-extract.md` by transcribing the ~22 pages whose core content is embedded as image/graphic tables that `pdftotext` cannot read. All 22 target pages were successfully rendered to PNG and visually transcribed — no page was illegible.

**Rendering method used:** `pdftoppm`/poppler were not available on this machine, and no Python interpreter was installed either (both were the originally planned fallbacks). Instead, pages were rasterized using the built-in Windows **`Windows.Data.Pdf.PdfDocument` WinRT API**, driven from PowerShell (loading the WinRT type via `[Windows.Data.Pdf.PdfDocument,Windows.Data.Pdf,ContentType=WindowsRuntime]`, awaiting its async `LoadFromFileAsync`/`RenderToStreamAsync` calls via `System.WindowsRuntimeSystemExtensions.AsTask`, and rendering each page to a PNG at 3x scale). The resulting PNGs were then read directly with the Read tool. This confirmed the PDF has exactly 142 pages. All 22 pages rendered cleanly and were fully legible at 3x scale — no illegible content was encountered.

**Important note on source quality:** Several of the source tables contain their own typos, dropped words, or mis-ordered rows (e.g. a missing "not" in a negation table, a mistranslated interrogative, a duplicated row). These are transcribed **exactly as they appear** in the PDF and flagged inline with **[SOURCE ERROR]** — they are not transcription mistakes on my part, and I have not silently corrected them.

---

## Present Simple (A1) — page 40

**Structure:** Se agrega -s al verbo de tercera persona singular.

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I work. | Trabajo. | We work. | Trabajamos. |
| You work. | Trabajas. | You all work. | Trabajáis. |
| She works. | Trabaja. | You all work. | Trabajan. |
| He works. | Trabaja. | They work. | Trabajan. |
| It works. | Funciona. | | |

**NEGACIÓN** — sujeto + do/does + el infinitivo sin "to" (Do not = Don't, Does not = Doesn't)

| Singular | | Plural | |
|---|---|---|---|
| I do not work. | No trabajo. | We do not work. | No trabajamos. |
| You do not work. | No trabajas. | You all do not work. | No trabajáis. |
| She does not work. | No trabaja. | You all do not work. | No trabajan. |
| He does not work. | No trabaja. | They do not work. | No trabajan. |
| It does not work. | No funciona. | | |

**INTERROGACIÓN** — do/does + sujeto + infinitivo sin "to"

| Singular | | Plural | |
|---|---|---|---|
| Do I work? | ¿Trabajo? | Do we work? | ¿Trabajamos? |
| Do you work? | ¿Trabajas? | Do you all work? | ¿Trabajáis? |
| Does she work? | ¿Trabaja? | Do you all work? | ¿Trabajan? |
| Does he work? | ¿Trabaja? | Do they work? | ¿Trabajan? |
| Does it work? | ¿Funciona? | | |

**USOS:** Hablar de acciones habituales o rutinas / Hablar de hechos generales o científicos / Con horarios o programas: "The plane leaves at 4 o'clock"

**Spelling rules box:** -o -ss -sh -ch -x se le añaden -es → do/does, miss/misses, wish/wishes, fix/fixes. Vocal + y se le añade una -s → say/says. Consonante + y se le añade una -es → try/tries.

---

## Present Continuous (A1) — page 41

**Structure:** sujeto + "to be" conjugado en el presente (am, is, are) + -ing

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I am working. | Estoy trabajando. | We are working. | Estamos trabajando. |
| You are working. | Estás trabajando. | You all are working. | Estáis trabajando. |
| She is working. | Está trabajando. | You all are working. | Están trabajando. |
| He is working. | Está trabajando. | They are working. | Están trabajando. |
| It is working. | Está funcionando. | | |

**NEGACIÓN** — sujeto + am/is/are + not + -ing (Are not = Aren't, Is not = Isn't)

| Singular | | Plural | |
|---|---|---|---|
| I am not working. | No estoy trabajando. | We are not working. | No estamos trabajando. |
| You are not working. | No estás trabajando. | You all are not working. | No estáis trabajando. |
| She is not working. | No está trabajando. | You all are not working. | No están trabajando. |
| **He is working.** [SOURCE ERROR: "not" missing in both English and Spanish] | **Está trabajando.** | They are not working. | No están trabajando. |
| **It is working.** [SOURCE ERROR: "not" missing] | **Está funcionando.** | | |

I verified this by zooming into the source image at higher resolution — the "He" and "It" rows genuinely lack "not"/"No" in the printed table; every other row in every other negation table in this document does include the negative correctly.

**INTERROGACIÓN** — "to be" conjugado en el presente (am, is, are) + subjeto + -ing

| Singular | | Plural | |
|---|---|---|---|
| Am I working? | ¿Estoy trabajando? | Are we working? | ¿Estamos trabajando? |
| Are you working? | ¿Estás trabajando? | Are you all working? | ¿Estáis trabajando? |
| Is she working? | ¿Está trabajando? | Are you all working? | ¿Están trabajando? |
| Is he working? | ¿Está trabajando? | Are they working? | ¿Están trabajando? |
| Is it working? | ¿Está funcionando? | | |

**USOS:** Decir lo que pasa en el momento que se está hablando / Expresar lo que haremos con total seguridad en un futuro próximo

---

## Past Simple (A1) — page 42

**Structure:** Se agrega -ed al verbo si es regular. Viene de la segunda columna (tabla de verbos irregulares) si es irregular.

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I worked. | Trabajé. | We worked. | Trabajamos. |
| You worked. | Trabajaste. | You all worked. | Trabajasteis. |
| She worked. | Trabajó. | You all worked. | Trabajaron. |
| He worked. | Trabajó. | They worked. | Trabajaron. |
| It worked. | Funcionó. | | |

**NEGACIÓN** — sujeto + did not + el infinitivo sin "to" (Did not = Didn't)

| Singular | | Plural | |
|---|---|---|---|
| I did not work. | No trabajé. | We did not work. | No trabajamos. |
| You did not work. | No trabajaste. | You all did not work. | No trabajasteis. |
| She did not work. | No trabajó. | You all did not work. | No trabajaron. |
| He did not work. | No trabajó. | They did not work. | No trabajaron. |
| It did not work. | No funcionó. | | |

**INTERROGACIÓN** — did + sujeto + el infinitivo sin "to"

| Singular | | Plural | |
|---|---|---|---|
| Did I work? | ¿Trabajé? | Did we work? | ¿Trabajamos? |
| Did you work? | ¿Trabajaste? | Did you all work? | ¿Trabajasteis? |
| Did she work? | ¿Trabajó? | Did you all work? | ¿Trabajaron? |
| Did he work? | ¿Trabajó? | Did they work? | ¿Trabajaron? |
| Did it work? | ¿Funcionó? | | |

**USOS:** Acciones acabadas que ocurrieron en un momento del pasado. / Contar como eran las cosas en el pasado: "In the 19th century, London was a …."

**Nota importante (source box):** IMPORTANTE ESTUDIARSE LA TABLA DE VERBOS IRREGULARES. Verbo regular: -d o -ed. Verbo Irregular: columna de la tabla de verbos irregulares.

---

## Irregular Verbs reference table (A1) — pages 43–45

**[SOURCE ORDERING NOTE]** The three physical PDF pages are **not** in alphabetical reading order. Page 43 covers A–F, page 44 covers Sing–Write (S–W), and page 45 covers Get–Shut (G–Sh). That is, the true alphabetical reading order is **43 → 45 → 44**, even though the PDF page numbers run 43, 44, 45 in sequence. This is reproduced below in alphabetical order, with the actual source page noted per verb, exactly as printed (no missing rows were found once reassembled in the correct order).

Columns: INFINITIVO | PASADO SIMPLE | PARTICIPIO PASADO | ESPAÑOL

### Page 43 (A–F)

| Infinitivo | Pasado Simple | Participio Pasado | Español |
|---|---|---|---|
| Arise | Arose | Arisen | Surgir, Levantarse |
| Awake | Awoke | Awoken | Despertarse |
| Be/ am, are, is | Was / Were | Been | Ser / Estar |
| Bear | Bore | Borne / Born | Soportar, dar a luz |
| Beat | Beat | Beaten | Golpear |
| Become | Became | Become | Llegar a Ser |
| Begin | Began | Begun | Empezar |
| Bend | Bent | Bent | Doblar |
| Bet | Bet | Bet | Apostar |
| Bind | Bound | Bound | Atar, encuadernar |
| Bid | Bid | Bid | Pujar |
| Bite | Bit | Bitten | Morder |
| Bleed | Bled | Bled | Sangrar |
| Blow | Blew | Blown | Soplar |
| Break | Broke | Broken | Romper |
| Breed | Bred | Bred | Criar |
| Bring | Brought | Brought | Traer Llevar |
| Broadcast | Broadcast | Broadcast | Radiar |
| Build | Built | Built | Edificar |
| Burn | Burnt / Burned | Burnt / Burned | Quemar |
| Burst | Burst | Burst | Reventar |
| Buy | Bought | Bought | Comprar |
| Cast | Cast | Cast | Arrojar |
| Catch | Caught | Caught | Coger |
| Come | Came | Come | Venir |
| Cost | Cost | Cost | Costar |
| Cut | Cut | Cut | Cortar |
| Choose | Chose | Chosen | Elegir |
| Cling | Clung | Clung | Agarrarse |
| Creep | Crept | Crept | Arrastrarse |
| Deal | Dealt | Dealt | Tratar |
| Dig | Dug | Dug | Cavar |
| Do (Does) | Did | Done | Hacer |
| Draw | Drew | Drawn | Dibujar |
| Dream | Dreamt /Dreamed | Dreamt /Dreamed | Soñar |
| Drink | Drank | Drunk | Beber |
| Drive | Drove | Driven | Conducir |
| Eat | Ate | Eaten | Comer |
| Fall | Fell | Fallen | Caer |
| Feed | Fed | Fed | Alimentar |
| Feel | Felt | Felt | Sentir |
| Fight | Fought | Fought | Luchar |
| Find | Found | Found | Encontrar |
| Flee | Fled | Fled | Huir |
| Fly | Flew | Flown | Volar |
| Forbid | Forbade | Forbidden | Prohibir |
| Forget | Forgot | Forgotten | Olvidar |
| Forgive | Forgave | Forgiven | Perdonar |
| Freeze | Froze | Frozen | Helar |

### Page 45 (G–Sh)

| Infinitivo | Pasado Simple | Participio Pasado | Español |
|---|---|---|---|
| Get | Got | Got / Gotten | Obtener |
| Give | Gave | Given | Dar |
| Go (Goes) | Went | Gone | Ir |
| Grow | Grew | Grown | Crecer |
| Grind | Ground | Ground | Moler |
| Hang | Hung | Hung | Colgar |
| Have | Had | Had | Haber o Tener |
| Hear | Heard | Heard | Oir |
| Hide | Hid | Hidden | Ocultar |
| Hit | Hit | Hit | Golpear |
| Hold | Held | Held | Agarrar Celebrar |
| Hurt | Hurt | Hurt | Herir |
| Keep | Kept | Kept | Conservar |
| Know | Knew | Known | Saber Conocer |
| Kneel | Knelt | Knelt | Arrodillarse |
| Knit | Knit | Knit | Hacer punto |
| Lay | Laid | Laid | Poner |
| Lead | Led | Led | Conducir |
| Lean | Leant | Leant | Apoyarse |
| Leap | Leapt | Leapt | Brincar |
| Learn | Learnt / Learned | Learnt / Learned | Aprender |
| Leave | Left | Left | Dejar |
| Lend | Lent | Lent | Prestar |
| Let | Let | Let | Permitir |
| Lie | Lay | Lain | Echarse |
| Light | Lit | Lit | Encender |
| Lose | Lost | Lost | Perder |
| Make | Made | Made | Hacer |
| Mean | Meant | Meant | Significar |
| Meet | Met | Met | Encontrar |
| Mistake | Mistook | Mistaken | Equivocar |
| Overcome | Overcame | Overcome | Vencer |
| Pay | Paid | Paid | Pagar |
| Put | Put | Put | Poner |
| Read | Read | Read | Leer |
| Ride | Rode | Ridden | Montar |
| Ring | Rang | Rung | Llamar |
| Rise | Rose | Risen | Levantarse |
| Run | Ran | Run | Correr |
| Say | Said | Said | Decir |
| See | Saw | Seen | Ver |
| Seek | Sought | Sought | Buscar |
| Sell | Sold | Sold | Vender |
| Send | Sent | Sent | Enviar |
| Set | Set | Set | Poner(se) |
| Sew | Sewed | Sewed / Sewn | Coser |
| Shake | Shook | Shaken | Sacudir |
| Shear | Shore | Shorn | Esquilar |
| Shine | Shone | Shone | Brillar |
| Shoot | Shot | Shot | Disparar |
| Show | Showed | Shown | Mostrar |
| Shrink | Shrank | Shrunk | Encogerse |
| Shut | Shut | Shut | Cerrar |

### Page 44 (Sing–Write)

| Infinitivo | Pasado Simple | Participio Pasado | Español |
|---|---|---|---|
| Sing | Sang | Sung | Cantar |
| Sink | Sank | Sunk | Hundir |
| Sit | Sat | Sat | Sentarse |
| Sleep | Slept | Slept | Dormir |
| Slide | Slid | Slid | Resbalar |
| Smell | Smelt | Smelt | Oler |
| Sow | Sowed | Sowed / Sown | Sembrar |
| Speak | Spoke | Spoken | Hablar |
| Speed | Sped | Sped | Acelerar |
| Spell | Spelt | Spelt | Deletrear |
| Spend | Spent | Spent | Gastar |
| Spill | Spilt / Spilled | Spilt / Spilled | Derramar |
| Spin | Spun | Spun | Hilar |
| Spit | Spat | Spat | Escupir |
| Split | Split | Split | Hender / partir / rajar |
| Spoil | Spoilt / Spoiled | Spoilt / Spoiled | Estropear |
| Spread | Spread | Spread | Extender |
| Spring | Sprang | Sprung | Saltar |
| Stand | Stood | Stood | Estar en pie |
| Steal | Stole | Stolen | Robar |
| Stick | Stuck | Stuck | Pegar Engomar |
| Sting | Stung | Stung | Picar |
| Stink | Stank/Stunk | Stunk | Apestar |
| Stride | Strode | Stridden | Dar zancadas |
| Strike | Struck | Struck | Golpear |
| Swear | Swore | Sworn | Jurar |
| Sweat | Sweat | Sweat | Sudar |
| Sweep | Swept | Swept | Barrer |
| Swell | Swelled | Swollen | Hinchar |
| Swim | Swam | Swum | Nadar |
| Swing | Swung | Swung | Columpiarse |
| Take | Took | Taken | Coger |
| Teach | Taught | Taught | Enseñar |
| Tear | Tore | Torn | Rasgar |
| Tell | Told | Told | Decir |
| Think | Thought | Thought | Pensar |
| Throw | Threw | Thrown | Arrojar Tirar |
| Thrust | Thrust | Thrust | Introducir |
| Tread | Trod | Trodden | Pisar, hollar |
| Understand | Understood | Understood | Entender |
| Undergo | Underwent | Undergone | Sufrir |
| Undertake | Undertook | Undertaken | Emprender |
| Wake | Woke | Woken | Despertarse |
| Wear | Wore | Worn | Llevar puesto |
| Weave | Wove | Woven | Tejer |
| Weep | Wept | Wept | Llorar |
| Wet | Wet | Wet | Mojar |
| Win | Won | Won | Ganar |
| Wind | Wound | Wound | Enrollar |
| Withdraw | Withdrew | Withdrawn | Retirarse |
| Wring | Wrung | Wrung | Torcer |
| Write | Wrote | Written | Escribir |

---

## Past Continuous (A1) — page 46

**Structure:** "to be" conjugado en el pasado (was, were) + -ing

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I was working. | Estaba trabajando. | We were working. | Estábamos trabajando. |
| You were working. | Estabas trabajando. | You all were working. | Estabais trabajando. |
| She was working. | Estaba trabajando. | You all were working. | Estaban trabajando. |
| He was working. | Estaba trabajando. | They were working. | Estaban trabajando. |
| It was working. | Está funcionando. [SOURCE ERROR: present tense used instead of "Estaba funcionando"] | | |

**NEGACIÓN** — "to be" conjugado en el pasado (was, were) + not + -ing (Was not = Wasn't, Were not = Weren't)

| Singular | | Plural | |
|---|---|---|---|
| I was not working. | No estaba trabajando. | We were not working. | No estábamos trabajando. |
| You were not working. | No estabas trabajando. | You all were not working. | No estabais trabajando. |
| She was not working. | No estaba trabajando. | You all were not working. | No estaban trabajando. |
| He was not working. | No estaba trabajando. | They were not working. | No estaban trabajando. |
| It was not working. | No estaba funcionando. | | |

**INTERROGACIÓN** — "to be" conjugado en el pasado (was, were) + -ing

| Singular | | Plural | |
|---|---|---|---|
| Was I working? | ¿Estaba trabajando? | Were we working? | ¿Estábamos trabajando? |
| Were you working? | ¿Estabas trabajando? | Were you all working? | ¿Estabais trabajando? |
| Was she working? | ¿Estaba trabajando? | Were you all working? | ¿Estaban trabajando? |
| Was he working? | ¿Estaba trabajando? | Were they working? | ¿Estaban trabajando? |
| Was it working? | ¿Estaba funcionando? | | |

**USOS:** Decir lo que estaba ocurriendo en un momento concreto del pasado.

---

## 100 Most-Used Verbs list (A1) — pages 47–48

**[SOURCE COMPLETENESS NOTE]** Despite the title "100 VERBOS MAS UTILIZADOS EXAMEN APTIS", the list across pages 47–48 contains only **90 rows** (47 on page 47, 43 on page 48). The list is not actually complete to 100 within the scope of these two pages — the remaining ~10 verbs, if they exist, would be on a subsequent page not in scope for this extraction. Also note: "to hear (oír)" appears twice (once on each page — a duplicate), page 48's first row "to provide (proveer)" has a **blank** Spanish-only cell (the source table itself leaves it empty), and the final row "to break" has its Spanish-column mistakenly showing "to break" again instead of a translation **[SOURCE ERROR]**.

### Page 47

| Inglés | Español |
|---|---|
| to be (ser/estar) | ser/estar |
| to have (tener) | tener |
| to do (hacer) | hacer |
| to say (decir) | decir |
| to go (ir) | ir |
| to get (obtener) | obtener/conseguir |
| to make (hacer) | hacer |
| to know (saber) | saber/conocer |
| to think (pensar) | pensar |
| to take (tomar) | tomar/coger |
| to see (ver) | ver |
| to come (venir) | venir |
| to want (querer) | querer |
| to use (usar) | usar |
| to find (encontrar) | encontrar |
| to give (dar) | dar |
| to tell (contar) | contar |
| to work (trabajar) | trabajar |
| to call (llamar) | llamar |
| to try (intentar) | intentar |
| to ask (preguntar) | preguntar |
| to need (necesitar) | necesitar |
| to feel (sentir) | sentir |
| to become (convertirse en) | convertirse en |
| to leave (dejar/salir) | dejar/salir |
| to put (poner) | poner |
| to mean (significar) | significar |
| to keep (mantener) | mantener |
| to let (dejar/permitir) | dejar/permitir |
| to begin (empezar) | empezar |
| to seem (parecer) | parecer |
| to help (ayudar) | ayudar |
| to talk (hablar) | hablar |
| to turn (girar) | girar |
| to start (comenzar) | comenzar |
| to show (mostrar) | mostrar |
| to hear (oír) | oír |
| to play (jugar) | jugar |
| to run (correr) | correr |
| to move (mover) | mover |
| to like (gustar) | gustar |
| to live (vivir) | vivir |
| to believe (creer) | creer |
| to hold (sostener) | sostener |
| to bring (traer) | traer |
| to happen (pasar) | pasar |
| to write (escribir) | escribir |

### Page 48

| Inglés | Español |
|---|---|
| to provide (proveer) | *(blank in source)* |
| to sit (sentarse) | sentarse |
| to stand (estar de pie) | estar de pie |
| to hear (escuchar) | escuchar |
| to allow (permitir) | permitir |
| to follow (seguir) | seguir |
| to stop (parar) | parar |
| to create (crear) | crear |
| to speak (hablar) | hablar |
| to read (leer) | leer |
| to spend (gastar/pasar) | gastar/pasar |
| to grow (crecer) | crecer |
| to open (abrir) | abrir |
| to walk (caminar) | caminar |
| to win (ganar) | ganar |
| to offer (ofrecer) | ofrecer |
| to remember (recordar) | recordar |
| to love (amar) | amar |
| to consider (considerar) | considerar |
| to appear (aparecer) | aparecer |
| to buy (comprar) | comprar |
| to wait (esperar) | esperar |
| to serve (servir) | servir |
| to die (morir) | morir |
| to send (enviar) | enviar |
| to expect (esperar) | esperar |
| to build (construir) | construir |
| to stay (quedarse) | quedarse |
| to fall (caer) | caer |
| to reach (alcanzar) | alcanzar |
| to kill (matar) | matar |
| to remain (permanecer) | permanecer |
| to suggest (sugerir) | sugerir |
| to raise (levantar) | levantar |
| to pass (pasar) | pasar |
| to sell (vender) | vender |
| to require (requerir) | requerir |
| to explain (explicar) | explicar |
| to decide (decidir) | decidir |
| to hope (esperar) | esperar |
| to develop (desarrollar) | desarrollar |
| to carry (llevar) | llevar |
| to break | to break **[SOURCE ERROR: should be a Spanish translation, e.g. "romper"]** |

---

## Will / Shall (A2) — page 57

Intro text: "Se usan para hablar del futuro, decisiones y ofertas. Son fundamentales porque en inglés el tiempo futuro no tiene una forma verbal específica como en español; usamos estos modales para expresar lo que va a pasar, se promete o se decide hacer."

WILL = Más común e informal. SHALL = Utilizado en contextos formales. Se utiliza principalmente con los sujetos I (Yo) y We (Nosotros).

### WILL

| Sujeto | Afirmativa | Negativa | Interrogativa |
|---|---|---|---|
| I | I will go. → Iré | I will not (won't) go. → No iré | Will I go? → ¿Iré? |
| You | You will succeed. → Tendrás éxito | You won't succeed. → No tendrás éxito | Will you succeed? → ¿Tendrás éxito? |
| He/She/It | He will arrive soon. → Él llegará pronto | He won't arrive soon. → Él no llegará pronto | Will he arrive soon? → ¿Llegará pronto? |
| We | We will travel tomorrow. → Viajaremos mañana | We won't travel tomorrow. → No viajaremos mañana | Will we travel tomorrow? → ¿Viajaremos mañana? |
| They | They will finish the work. → Terminarán el trabajo | They won't finish the work. → No terminarán el trabajo | Will they finish the work? → ¿Terminarán el trabajo? |

### SHALL

| Sujeto | Afirmativa | Negativa | Interrogativa |
|---|---|---|---|
| I | I shall go. → Iré | I shall not (shan't) go. → No iré | Shall I go? → ¿Debo ir? / ¿Voy? |
| We | We shall succeed. → Tendremos éxito | We shall not (shan't) succeed. → No tendremos éxito | Shall we succeed? → ¿Tendremos éxito? |

(Only "I" and "We" rows are given for SHALL, consistent with the intro note that Shall is used mainly with I/We.)

---

## May / Might (A2) — page 58

Intro: "Los verbos modales might y may se utilizan en inglés para hablar de posibilidades, suposiciones o dar y pedir permisos."

**Cuadro Resumen**

| | Significado | Matiz | Ejemplo |
|---|---|---|---|
| May | Puede que… ¿Puedo…? | Estas seguro de que vas a obtener una respuesta positiva preguntando. Muchas posibilidades de que pase. | May I use your phone? / ¿Puedo usar tu teléfono? |
| Might | Puede que… ¿Puedo…? | Más formal para preguntar. Puede que obtengas una respuesta negativa preguntando. Pocas posibilidades. | You might be allowed later. / Quizás te dejen después. |

**Estructura MAY**

| Tipo | Inglés | Español |
|---|---|---|
| Afirmativo | I may visit my friend tomorrow. | Puede que visite a mi amigo mañana. |
| Negativo | She may not come to the party. | Puede que ella no venga a la fiesta. |
| Interrogativo | May I borrow your pen? | ¿Puedo tomar tu bolígrafo? |

**Estructura MIGHT**

| Tipo | Inglés | Español |
|---|---|---|
| Afirmativo | He might travel next week. | Podría viajar la próxima semana. |
| Negativo | They might not finish on time. | Podrían no terminar a tiempo. |
| Interrogativo | Might we ask a question? | ¿Podríamos hacer una pregunta? |

---

## Future Simple (A2) — page 69

**Structure:** sujeto + will + infinitivo sin "to"

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I will work. | Trabajaré. | We will work. | Trabajaremos. |
| You will work. | Trabajarás | You all will work. | Trabajaréis. |
| She will work. | Trabajará. | You all will work. | Trabajarán. |
| He will work. | Trabajará. | They will work. | Trabajarán. |
| It will work. | Funcionará. | | |

**NEGACIÓN** — sujeto + will not (won't) + infinitivo sin "to"

| Singular | | Plural | |
|---|---|---|---|
| I will not work. | No trabajaré. | We will not work. | No trabajaremos. |
| You will not work. | No trabajarás | You all will not work. | No trabajaréis. |
| She will not work. | No trabajará. | You all will not work. | No trabajarán. |
| He will not work. | No trabajará. | They will not work. | No trabajarán. |
| It will not work. | No funcionará. | | |

**INTERROGACIÓN** — will + sujeto + infinitivo sin "to"

| Singular | | Plural | |
|---|---|---|---|
| Will I work? | ¿Trabajaré? | Will we work? | ¿Trabajaremos? |
| Will you work? | ¿Trabajarás? | Will you all work? | ¿Trabajaréis? |
| Will she work? | ¿Trabajará? | Will you all work? | ¿Trabajarán? |
| Will he work? | ¿Trabajará? | Will they work? | ¿Trabajarán? |
| Will it work? | ¿Funcionará? | | |

**USOS:** Hacer predicciones o anunciar hechos futuros / Hablar de horarios establecidos / Expresar una decisión repentina

---

## Future Continuous (A2) — page 70

**Structure:** sujeto + will be + -ing

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I will be working. | Estaré trabajando. | We will be working. | Estaremos trabajando. |
| You will be working. | Estarás trabajando. | You all will be working. | Estaréis trabajando. |
| She will be working. | Estará trabajando. | You all will be working. | Estarán trabajando. |
| He will be working. | Estará trabajando. | They will be working. | Estarán trabajando. |
| It will be working. | Estará funcionando. | | |

**NEGACIÓN** — sujeto + will not (won't) be + -ing

| Singular | | Plural | |
|---|---|---|---|
| I will not be working. | No estaré trabajando. | We will not be working. | No estaremos trabajando. |
| You will not be working. | No estarás trabajando. | You all will not be working. | No estaréis trabajando. |
| She will not be working. | No estará trabajando. | You all will not be working. | No estarán trabajando. |
| He will not be working. | No estará trabajando. | They will not be working. | No estarán trabajando. |
| It will not be working. | No estará funcionando. | | |

**INTERROGACIÓN** — will + sujeto + be + -ing

| Singular | | Plural | |
|---|---|---|---|
| Will I be working? | ¿Estaré trabajando? | Will we be working? | ¿Estaremos trabajando? |
| Will you be working? | ¿Estarás trabajando? | Will you all be working? | ¿Estaréis trabajando? |
| Will she be working? | ¿Estará trabajando? | Will you all be working? | ¿Estarán trabajando? |
| Will he be working? | ¿Estará trabajando? | Will they be working? | ¿Estarán trabajando? |
| Will it be working? | ¿Estará funcionando? | | |

**USOS:** Expresar lo que está ocurriendo en un momento determinado del futuro

---

## Present Perfect Simple (B1) — page 90

**Structure:** sujeto + "to have" conjugado en presente (has, have) + participio pasado

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I have worked. | He trabajado. | We have worked. | Hemos trabajado. |
| You have worked. | Has trabajado. | You all have worked. | Habéis trabajado. |
| She has worked. | Ha trabajado. | You all have worked. | Han trabajado. |
| He has worked. | Ha trabajado. | They have worked. | Han trabajado. |
| It has worked. | Ha funcionado. | | |

**NEGACIÓN** — sujeto + has/have + not + participio pasado (Have not = Haven't, Has not = Hasn't)

| Singular | | Plural | |
|---|---|---|---|
| I have not worked. | No he trabajado. | We have not worked. | No hemos trabajado. |
| You have not worked. | No has trabajado. | You all have not worked. | No habéis trabajado. |
| She has not worked. | No ha trabajado. | You all have not worked. | No han trabajado. |
| He has not worked. | No ha trabajado. | They have not worked. | No han trabajado. |
| It has not worked. | No ha funcionado. | | |

**INTERROGACIÓN** — "to have" conjugado en presente (has, have) + participio pasado

**[SOURCE ERROR — this table is genuinely scrambled in the printed page]** The Singular column is malformed: the "you" row is missing, "she" incorrectly gets the translation meant for "you" ("Has trabajado" instead of "Ha trabajado"), there is a duplicate non-question row ("He has worked?" is printed as a statement, not "Have you worked?"), and the last row's Spanish translation wrongly includes a negation ("¿No ha funcionado?" instead of "¿Ha funcionado?"). Transcribed exactly as printed:

| Singular (as printed) | | Plural | |
|---|---|---|---|
| Have I worked? | ¿He trabajado? | Have we worked? | ¿Hemos trabajado? |
| Has she worked? | ¿Has trabajado? *(mismatched translation)* | Have you all worked? | ¿Habéis trabajado? |
| Has he worked? | ¿Ha trabajado? | Have you all worked? | ¿Han trabajado? |
| He has worked? *(not phrased as a question)* | ¿Ha trabajado? | Have they worked? | ¿Han trabajado? |
| Has it worked? | ¿No ha funcionado? *(erroneous "No")* | | |

**USOS:** Acción ocurrió pasado y el resultado importa ahora / Para hablar de cosas que has hecho alguna vez / Para decir algo reciente que ha pasado hace relativamente poco

---

## Present Perfect Continuous (B1) — page 91

**Structure:** sujeto + has/have + been + -ing

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I have been working. | He estado trabajando. | We have been working. | Hemos estado trabajando. |
| You have been working. | Has estado trabajando. | You all have been working. | Habéis estado trabajando. |
| She has been working. | Ha estado trabajando. | You all have been working. | Han estado trabajando. |
| He has been working. | Ha estado trabajando. | They have been working. | Han estado trabajando. |
| It has been working. | Ha estado funcionando. | | |

**NEGACIÓN** — sujeto + has/have not + been + -ing

| Singular | | Plural | |
|---|---|---|---|
| I have not been working. | No he estado trabajando. | We have not been working. | **Hemos estado trabajando.** [SOURCE ERROR: missing "No"] |
| You have not been working. | No has estado trabajando. | You all have not been working. | No habéis estado trabajando. |
| She has not been working. | No ha estado trabajando. | You all have not been working. | No han estado trabajando. |
| He has not been working. | No ha estado trabajando. | They have not been working. | No han estado trabajando. |
| It has not been working. | No ha estado funcionando. | | |

**INTERROGACIÓN** — has/have + sujeto + been + -ing

| Singular | | Plural | |
|---|---|---|---|
| Have I been working? | ¿He estado trabajando? | Have we been working? | ¿Hemos estado trabajando? |
| Have you been working? | ¿Has estado trabajando? | Have you all been working? | ¿Habéis estado trabajando? |
| Has she been working? | ¿Ha estado trabajando? | Have you all been working? | ¿Han estado trabajando? |
| Has he been working? | ¿Ha estado trabajando? | Have they been working? | ¿Han estado trabajando? |
| Has it been working? | ¿Ha estado funcionando? | | |

**USOS:** Acciones que empezaron en el pasado y continúan ahora / Acciones que acaban de terminar y tienen efecto ahora / Acciones temporales o repetidas recientemente / Para enfatizar la actividad, no el resultado

---

## Past Perfect Simple (B1) — page 92

**Structure:** sujeto + had + participio pasado

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I had worked. | Había trabajado. | We had worked. | Habíamos trabajado. |
| You had worked. | Habías trabajado. | You all had worked. | Habíais trabajado. |
| She had worked. | Había trabajado. | You all had worked. | Habían trabajado. |
| He had worked. | Había trabajado. | They had worked. | Habían trabajado. |
| It had worked. | Había funcionado. | | |

**NEGACIÓN** — sujeto + had not (hadn't) + participio pasado

| Singular | | Plural | |
|---|---|---|---|
| I had not worked. | No había trabajado. | We had not worked. | No habíamos trabajado. |
| You had not worked. | No habías trabajado. | You all had not worked. | No habíais trabajado. |
| She had not worked. | No había trabajado. | You all had not worked. | No habían trabajado. |
| He had not worked. | No había trabajado. | They had not worked. | No habían trabajado. |
| It had not worked. | No había funcionado. | | |

**INTERROGACIÓN** — had + sujeto + participio pasado

**[SOURCE ERROR]** The plural column's first row is printed as "Had you all worked?" instead of "Had we worked?" — the "we" row appears to have been dropped and the "you all" row duplicated in its place. Transcribed exactly as printed:

| Singular | | Plural (as printed) | |
|---|---|---|---|
| Had I worked? | ¿Había trabajado? | Had you all worked? *(should be "Had we worked?")* | ¿Habíamos trabajado? |
| Had you worked? | ¿Habías trabajado? | Had you all worked? | ¿Habíais trabajado? |
| Had she worked? | ¿Había trabajado? | Had you all worked? *(duplicate)* | ¿Habían trabajado? |
| Had he worked? | ¿Había trabajado? | Had they worked? | ¿Habían trabajado? |
| Had it worked? | ¿Había funcionado? | | |

**USOS:** Situar una acción pasada en un periodo de tiempo.

---

## Past Perfect Continuous (B1) — page 93

**Structure:** sujeto + had been + -ing

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I had been working. | Había estado trabajando. | We had been working. | Habíamos estado trabajando. |
| You had been working. | Habías estado trabajando. | You all had been working. | Habíais estado trabajando. |
| She had been working. | Había estado trabajando. | You all had been working. | Habían estado trabajando. |
| He had been working. | Había estado trabajando. | They had been working. | Habían estado trabajando. |
| It had been working. | Había estado funcionando. | | |

**NEGACIÓN** — sujeto + had not (hadn't) been + -ing

| Singular | | Plural | |
|---|---|---|---|
| I had not been working. | No había estado trabajando. | We had not been working. | No habíamos estado trabajando. |
| You had not been working. | No habías estado trabajando. | You all had not been working. | No habíais estado trabajando. |
| She had not been working. | No había estado trabajando. | You all had not been working. | No habían estado trabajando. |
| He had not been working. | No había estado trabajando. | They had not been working. | No habían estado trabajando. |
| It had not been working. | No había estado funcionando. | | |

**INTERROGACIÓN** — had + sujeto (printed as "sujuto" — minor typo) + been + -ing

| Singular | | Plural | |
|---|---|---|---|
| Had I been working? | ¿Había estado trabajando? | Had we been working? | ¿Habíamos estado trabajando? |
| Had you been working? | ¿Habías estado trabajando? | Had you all been working? | ¿Habíais estado trabajando? |
| Had she been working? | ¿Había estado trabajando? | Had you all been working? | ¿Habían estado trabajando? |
| Had he been working? | ¿Había estado trabajando? | Had they been working? | ¿Habían estado trabajando? |
| Had it been working? | ¿Había estado funcionando? | | |

(No USOS box present on this page.)

---

## Future Perfect Simple (B2/C) — page 96

**Structure (afirmación):** sujeto + will have + participio pasado

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I will have worked. | Habré trabajado. | We will have worked. | Habremos trabajado. |
| You will have worked. | Habrás trabajado. | You all will have worked. | Habréis trabajado. |
| She will have worked. | Habrá trabajado. | You all will have worked. | Habrán trabajado. |
| He will have worked. | Habrá trabajado. | They will have worked. | Habrán trabajado. |
| It will have worked. | Habrá funcionado. | | |

**NEGACIÓN** — structure line printed as "sujeto + will have + participio pasado" **[SOURCE ERROR: should read "will not have"]**. (Will not = Won't)

**[SOURCE ERROR]** Plural rows 1 and 2 are inconsistent — row 1 shows an affirmative English sentence with an affirmative Spanish translation (no negation at all), and row 2 shows an affirmative English sentence paired with a negative Spanish translation. Transcribed exactly as printed:

| Singular | | Plural (as printed) | |
|---|---|---|---|
| I will not have worked. | No habré trabajado. | **We will have worked.** [SOURCE ERROR: missing "not", translation "Habremos trabajado" also not negated] | Habremos trabajado. |
| You will not have worked. | No habrás trabajado. | **You all will have worked.** [SOURCE ERROR: missing "not" in English, though Spanish is negated] | No habréis trabajado. |
| She will not have worked. | No habrá trabajado. | You all will not have worked. | No habrán trabajado. |
| He will not have worked. | No habrá trabajado. | They will not have worked. | No habrán trabajado. |
| It will not have worked. | No habrá funcionado. | | |

**INTERROGACIÓN** — will + sujeto + have + participio pasado

| Singular | | Plural | |
|---|---|---|---|
| Will I have worked? | ¿Habré trabajado? | Will we have worked? | ¿Habremos trabajado? |
| Will you have worked? | ¿Habrás trabajado? | Will you all have worked? | ¿Habréis trabajado? |
| Will she have worked? | ¿Habrá trabajado? | Will you all have worked? | ¿Habrán trabajado? |
| Will he have worked? | ¿Habrá trabajado? | Will they have worked? | ¿Habrán trabajado? |
| Will it have worked? | ¿Habrá funcionado? | | |

**USOS:** Decir que una acción habrá terminado en un momento concreto del futuro

---

## Future Perfect Continuous (B2/C) — page 97

**Structure:** sujeto + will + have been + -ing

**AFIRMACIÓN**

| Singular | | Plural | |
|---|---|---|---|
| I will have been working. | Habré estado trabajando. | We will have been working. | Habremos estado trabajando. |
| You will have been working. | Habrás estado trabajando. | You all will have been working. | Habréis estado trabajando. |
| She will have been working. | Habrá estado trabajando. | You all will have been working. | Habrán estado trabajando. |
| He will have been working. | Habrá estado trabajando. | They will have been working. | Habrán estado trabajando. |
| It will have been working. | Habrá estado funcionando. | | |

**NEGACIÓN** — sujeto + will not (won't) + have been + -ing

| Singular | | Plural | |
|---|---|---|---|
| I will not have been working. | No habré estado trabajando. | We will not have been working. | No habremos estado trabajando. |
| You will not have been working. | No habrás estado trabajando. | You all will not have been working. | No habréis estado trabajando. |
| She will not have been working. | No habrá estado trabajando. | You all will not have been working. | No habrán estado trabajando. |
| He will not have been working. | No habrá estado trabajando. | They will not have been working. | No habrán estado trabajando. |
| It will not have been working. | No habrá estado funcionando. | | |

**INTERROGACIÓN** — will + sujeto + have been + -ing

| Singular | | Plural | |
|---|---|---|---|
| Will I have been working? | ¿Habré estado trabajando? | Will we have been working? | ¿Habremos estado trabajando? |
| Will you have been working? | ¿Habrás estado trabajando? | Will you all have been working? | ¿Habréis estado trabajando? |
| Will she have been working? | ¿Habrá estado trabajando? | Will you all have been working? | ¿Habrán estado trabajando? |
| Will he have been working? | ¿Habrá estado trabajando? | Will they have been working? | ¿Habrán estado trabajando? |
| Will it have been working? | ¿Habrá estado funcionando? | | |

(No USOS box present on this page.)

---

## Phrasal Verbs (basic) — page 129

Columns: INFORMAL | FORMAL | EJEMPLO. Minor source typos in the example sentences are transcribed as printed.

| Informal | Formal | Ejemplo |
|---|---|---|
| Pin down (Determinar) | Ascertain | It is importan[t] to ascertain the reasons… *(source has "importan", missing final "t")* |
| Bring along (Acarrear) / Brings/Will bring along | Lead to / Will lead to | If we continue throwing plastic, it will bring along the rise of sea level |
| Go through (Sufrir/soportar) / Going/gone through | Endure | Women have always gone through so much when…. |
| Along with (Junto con) | Not only, but | Anxiety along with depression, are some of the issues that women…. |
| Come to (se trata de) | On the issue of | ….. when int[it] come[s] to global warming *(source reads "int come to")* |
| And to top it off (Para colmo) | To make matters worse | To top it off, some of the employers make them redundant as…. |
| Come up with (Inventarse) | Put together | We need to come up with a plan to address… |
| Point out (Señalar) | I would like to bring focus to the fact…. | I must point out…. |
| It turns out (Parece ser) | It appears to be… | It turns out that the older generations… |
| Figure out (resolver/averiguar) | Put together a plan how to… | We need to figure out how to make people… |
| Carry out (Llevar a cabo) / Carrying out | Conduct | The government is supposed to be carrying out a plan… |
| To star[t] with (Para empezar) | To get started | To star[t] with, I will mention the disheartening situation…. *(source consistently spells "star" for "start")* |
| To sum up (Para resumir) | By and large, …. | To sum up, global warming is a growing problem…. |

---

## Connectors (table format) — pages 130–131

Columns: INFORMAL | FORMAL | EJEMPLO. Many FORMAL cells are genuinely blank/dashed in the source (not an extraction gap) — shown as "—" below. Source typos are transcribed as printed.

### Page 130

| Informal | Formal | Ejemplo |
|---|---|---|
| Let us dive deeper into it and pin down (Vamos a meternos de lleno en el tema y determinar…) | Le[t]'s undertake this issue and ascer[t]ian *(source: "Le tus undertake this issue and ascertian")* | Let us dive deeper into it and pin down the reasons why…. |
| I must make clear that (Debo aclarar) | — | Yet, I must make clear that the ones who complain….. |
| Whithout[Without] a doubt whatsoever (Sin lugar a dudas) | — | I am sure, without a doubt whatsoever, that people are not aware enough….. |
| It is fair to point out (Vale la pena señalar) | It is fair to highlight | It is fair to point out that a study carried out…. |
| It is crystal clear (Está más claro que el agua…) | It is perspicous[perspicuous] | It is cristal[crystal] clear that the natural greenhouse effects… |
| I consider X to be (consider que esto es…) | — | I consider global warming to be the main cause |
| It appears to be (Parece ser) | — | It appears to be that the earth's sea level has risen… |
| We tend to (tendemos a) | — | We tend to focus on carbon… |
| It entails (esto conlleva) | — | Gender discrimination entails the unfavorable treatment… |
| As for (en cuanto a ) | — | As for deforestation, it become[s]… |
| At first glance (A primera vista) | — | As[At] first glance, global warming and climate change… |
| On the plus side (Por ell[el] ado[lado] Bueno) | — | On the plus side, people… |
| Some of the pitfalls (Algunas de las desventajas) | — | Some of the pitfalls are…. |

### Page 131

| Informal | Formal | Ejemplo |
|---|---|---|
| Yet (Sin embargo) | — | Yet. Humans have been enhancing the…. |
| Hence (Por eso) | — | Hence, they need to stick together and… |
| Thus (Por consiguiente) | — | Thus, the way forward…. |
| What is more (Además) | — | What is more, it is causing… |
| Taking into account that | — | Taking into account that too much plastic… |
| I truly believe (Yo realmente creo) / In my humble opinión[opinion] (En mi humilde opinión) | — | I truly believe that some actions must be implemented… / In my humble opinion, some actions must be implemented… |
| As aforementioned (Como ya he mencionado antes) | — | As aforementioned, global warming is the …. |
| Last but not least (Por ultimo y no menos importante) | — | Last but not least, I must point out that the rise in… |
| On another note (Por otro lado) | On the one hand, / On the other hand, | On another note, the sea level is rising steeply… |
| Simply but (Dicho de otra manera) | *(blank — no dashes, cell genuinely empty)* | *(blank — no dashes, cell genuinely empty)* |

---

## Idioms — page 132

Columns: INFORMAL | FORMAL | EJEMPLO. This page has only 4 rows (short page — no additional content below it).

| Informal | Formal | Ejemplo |
|---|---|---|
| Facts speak for themselves (Hechos hablan por sí solos) | ES INFORMAL SOLO | Yet, fact[s] speak for themselves |
| Speak volumes (algo habla por si mismo) | Self-evident facts | Yet, their ways of coping with maternity speaks volumes |
| It is on the tip of my tongue (Lo tengo en la punta de la lengua) | SIRVE EN LOS SPEAKING CUANDO TE QUEDAS EN BLANCO | — |
| I've gone blank (Me he quedado en blanco) | SIRVE EN LOS SPEAKING CUANDO TE QUEDAS EN BLANCO | — |

---

## Phrasal Verbs (advanced) — pages 133–139

**[SOURCE FORMAT NOTE]** Unlike the basic phrasal verbs page (129), this "EXTRAS" section is **not** in an INFORMAL/FORMAL/EJEMPLO table format. Page 133 is a section-divider title page ("EXTRAS — PHRASAL VERBS NIVEL AVANZADO") with no table content. Pages 134–139 present phrasal verbs grouped by base verb, as bulleted lists: each bullet gives the phrasal verb, its Spanish meaning, and an italicized English example sentence in parentheses. Transcribed below exactly as printed.

### Page 134 — TURN, LOOK, TAKE

**TURN**
- Turn into: convertirse (*They want to turn the offices into apartments.*)
- Turn up: aparecer/llegar (*Angela turned up late again*)
- Turn out: resultar ser, acabar siendo.. (*I'm sure it will all turn out well in the end.*)
- Turn on/off: encender y apagar (*Can you turn on the heating, please?*)
- Turn down: rechazar (*The salary was not good, so I turn down the promotion*)
- Turn up/down: subir/bajar volumen (*I need to focus, can you turn the volume down?*)

**LOOK**
- Look up: buscar información en una fuente (*I'll look that word up in a dictionary*)
- Look for: buscar (*What are you looking for? -My glasses, I can't find them anywhere*)
- Look forward to (+ing): esperar con ganas (*I look forward to celebrating my bday*)
- Look after: cuidar (*Can you look after my plants while I am away on holidays?*)
- Look into: investigar (*The police are looking into the case*)

**TAKE**
- Take up: ocupar espacio, empezar a hacer, apuntarse a algo: (*Cristina has taken up Pilates*)
- Take on: contratar = hire o employ (*The company is taking people on*)
- Take after: parecerse (*You really take after your father*)
- Take off: despegar (*The plane will take off in 5 minutes, so fasten your seatbelts*)
- Take off: quitarse algo de ropa (*Can you take your shoes off before you come in?*)
- Take in: asimilar, digerir (*Don't ask me to understand. That's a lot to take in*)

### Page 135 — CARRY, PICK, RUN, CUT, CALL

**CARRY**
- Carry on: continuar (*We will carry on with the concert unless it rains*)
- Carry out: llevar a cabo (*She carried out the project*)

**PICK**
- Pick up: recoger/aprender una habilidad (*Can you pick me up at 3pm?*)
- Pick on: hacer la puñeta/meterse con alguien (*Don't pick on me, it wasn't my fault*)

**RUN**
- Run out of: quedarse sin algo (*I need to go to the shop, we've run out of milk*)
- Run into: encontrarse con alguien = bump into (*I ran into Maria the other day, she looks amazing*)

**CUT**
- Cut down on: reducir el consumo de algo … (*We really need to cut down on the amount of meat we eat*)

**CALL**
- Call off: anular, cancelar : (*The meeting was called off because of the rain*)

### Page 136 — KEEP, COME, PLAN, PUT, BRING

**KEEP**
- Keep up with: mantenerse informado (*You need to keep up with the news*)
- Keep off: mantenerse alejado (*keep you[r] hands off – it is mine*)
- Keep out: no dejar entrar, pasar (*the coat keeps out the wind*)

**COME**
- Come across: encontrarse con algo (*He came across some old trousers in the closet*)
- Come up with: ocurrirse una idea o solución (*She came up with the best solution*)

**PLAN**
- Plan ahead: planear con antelación (*It is important to plan ahead your holiday*)

**PUT**
- Put on: engordar (put on weight) o ponerse algo de ropa (*Which shoes are you going to put on?*)
- Put off: posponer (*put off a meeting*) (*The meeting was put off because of the rain*)
- Put off: disuadir, echar para atrás (*I wanted to buy that phone, but the price put me off*) - put sb off sth
- Put someone up: hospedar (*Can you put us up next week? we have nowhere to go*)

**BRING**
- Bring up: sacar un tema (*I will bring the matter up at the next meeting.*)
- Bring up: criar (*I was brought up in a little village in the North of Spain*)

### Page 137 — SET, GIVE, FIND/FIGURE, CLOSE, WORK

**SET**
- Set up: fundar o crear una empresa (*English Coaching was set up in 2018*)
- Set off: partir, ponerse en marcha (*We will set off very early to make sure we get there on time*)

**GIVE**
- Give up: rendirse o dejar de hacer algo (*I gave up my job last year*)
- Give away: regalar (*I will give away some of the clothes I don't use to the charity*)
- Give out: repartir, distribuir, entregar (*Can you give the exams out, please?*)
- Give off: desprender, soltar (un olor, gas) (*When they die, plants give off gases such as carbon dioxide and methane.*)

**FIND/FIGURE**
- Figure out: averiguar (*I can't figure out why he said that.*)
- Find out: averiguar/descubrir/enterarse (*We may never find out the truth about what happened.*)

**CLOSE**
- Close down: cerrar (quiebra)= (*many shops are closing down because of COVID-19*)

**WORK**
- Work out: hacer deporte, entrenar/calcular (*I work out twice a week*)
- Work out: funcionar, ir bien (*I hope your new job works out.*)

### Page 138 — GET, FALL, GO, CATCH

**GET**
- Get by: ir tirando, apañárselas (*How can he get by on so little money?*)
- Get in/out: subir y bajar del coche (*Get in the car, it is raining heavily*)
- Get on/off: subir y bajar del transporte (bus, metro, tren, avión, etc.) (*As soon as I got off the bus and it started to rain*)
- Get on with: llevarse bien (*I don't get on well with my sister*)
- Get along with: llevarse bien (*Angela and her sister don't get along*)
- Get rid of: deshacerse de (*We got rid of our unwelcome guests by saying we had to go to bed.*)

**FALL**
- Fall out with: discutir (*She left after falling out with her parents*)
- Fall behind: quedarse atrás (*I've fallen behind on the mortgage payments.*)

**GO**
- Go down with OR come down with (but this one is sth that is not serious, like a cold): contraer una enfermedad infecciosa (*Many people have gone down with COVID-19*)
- Go up: subir (*The price of the oil has gone up*)
- Go down: bajar (*The use of plastics is going down lately*)
- Go on: continuar (*Show must go on*)

**CATCH**
- Catch on: ponerse a la moda: (*Flare jeans are really catching on*)
- Catch up: ponerse al día (*We should grab a coffee some day and catch up*)

### Page 139 — MAKE, PASS, SIGN, SHOW

**MAKE**
- Make up: inventarse algo/hacer las paces (*Did you make that story up? I am sure she didn't do it*)
- Make up for: compensar (*We will make up for the classes we missed next month*)

**PASS**
- Pass out: desmayarse (*She passed out because of the heat*)
- Pass away: morir (*Many people passed away because of COVID-19*)

**SIGN**
- Sign in: iniciar sesión (*you need to log in on instagram if you want to post a photo*)
- Sign up: apuntarse, registrarse (*If you don't sign up you can't log in*)

**SHOW**
- Show off: fanfarronear (*He's always showing off to his classmates.*)

(Page 139 is the last page of the advanced phrasal verbs section — no further base-verb groups follow.)

---

## Verb Tense Summary — structures (Extra) — page 141

**CUADRO RESUMEN — ESTRUCTURA TIEMPOS VERBALES**

| Tiempo verbal | Estructura afirmativa | Estructura negativa | Estructura interrogativa |
|---|---|---|---|
| Present Simple | Sujeto + verbo base (+ s/es en 3ª persona) | Sujeto + do/does + not + verbo base | Do/Does + sujeto + verbo base |
| Present Continuous | Sujeto + am/is/are + verbo + ing | Sujeto + am/is/are + not + verbo + ing | Am/Is/Are + sujeto + verbo + ing |
| Present Perfect Simple | Sujeto + have/has + participio pasado | Sujeto + have/has + not + participio pasado | Have/Has + sujeto + participio pasado |
| Present Perfect Continuous | Sujeto + have/has + been + verbo + ing | Sujeto + have/has + not + been + verbo + ing | Have/Has + sujeto + been + verbo + ing |
| Past Simple | Sujeto + verbo en pasado | Sujeto + did + not + verbo base | Did + sujeto + verbo base |
| Past Continuous | Sujeto + was/were + verbo + ing | Sujeto + was/were + not + verbo + ing | Was/Were + sujeto + verbo + ing |
| Past Perfect Simple | Sujeto + had + participio pasado | Sujeto + had + not + participio pasado | Had + sujeto + participio pasado |
| Past Perfect Continuous | Sujeto + had + been + verbo + ing | Sujeto + had + not + been + verbo + ing | Had + sujeto + been + verbo + ing |
| Future Simple (will) | Sujeto + will + verbo base | Sujeto + will + not + verbo base | Will + sujeto + verbo base |
| Future Continuous | Sujeto + will + be + verbo + ing | Sujeto + will + not + be + verbo + ing | Will + sujeto + be + verbo + ing |
| Future Perfect Simple | Sujeto + will + have + participio pasado | Sujeto + will + not + have + participio pasado | Will + sujeto + have + participio pasado |
| Future Perfect Continuous | Sujeto + will + have + been + verbo + ing | Sujeto + will + not + have + been + verbo + ing | Will + sujeto + have + been + verbo + ing |

This master table is fully legible and internally consistent (no errors observed), and is a useful cross-check against the individual tense pages above — note it correctly uses "will not" throughout, confirming the "will have" typo on page 96's negation header was a one-off slip on that page.

---

## Verb Tense Summary — examples (Extra) — page 142

**CUADRO RESUMEN — EJEMPLOS TIEMPOS VERBALES**

| Tiempo verbal | Ejemplo en inglés | Traducción al español |
|---|---|---|
| Present Simple | I work from home every Monday. | Trabajo desde casa todos los lunes. |
| Present Continuous | I am working on a new project now. | Estoy trabajando en un nuevo proyecto ahora. |
| Present Perfect Simple | I have worked here since 2018. | He trabajado aquí desde 2018. |
| Present Perfect Continuous | I have been working on this report all day. | He estado trabajando en este informe todo el día. |
| Past Simple | I worked in London for two years. | Trabajé en Londres durante dos años. |
| Past Continuous | I was working when you called. | Estaba trabajando cuando llamaste. |
| Past Perfect Simple | I had worked there before moving to Spain. | Había trabajado allí antes de mudarme a España. |
| Past Perfect Continuous | I had been working for hours before I took a break. | Había estado trabajando durante horas antes de tomar un descanso. |
| Future Simple (will) | I will work on the presentation tomorrow. | Trabajaré en la presentación mañana. |
| Future Continuous | I will be working at 8 p.m. tonight. | Estaré trabajando a las 8 de la noche. |
| Future Perfect Simple | I will have worked here for 5 years by next summer. | Habré trabajado aquí durante 5 años para el próximo verano. |
| Future Perfect Continuous | I will have been working in this company for a decade by 2030. | Habré estado trabajando en esta empresa durante una década para 2030. |

This table is fully legible with no errors observed.

---

## Summary of pages transcribed

All 22 target pages/topics were successfully rendered and transcribed. None were illegible.

| Topic | Pages | Status |
|---|---|---|
| Present Simple | 40 | Transcribed |
| Present Continuous | 41 | Transcribed (1 source error flagged) |
| Past Simple | 42 | Transcribed |
| Irregular Verbs table | 43–45 | Transcribed (physical page order is 43, 45, 44 — noted) |
| Past Continuous | 46 | Transcribed (1 source error flagged) |
| 100 Most-Used Verbs | 47–48 | Transcribed (list totals 90, not 100; 2 source issues flagged) |
| Will / Shall | 57 | Transcribed |
| May / Might | 58 | Transcribed |
| Future Simple | 69 | Transcribed |
| Future Continuous | 70 | Transcribed |
| Present Perfect Simple | 90 | Transcribed (interrogative table scrambled in source — flagged) |
| Present Perfect Continuous | 91 | Transcribed (1 source error flagged) |
| Past Perfect Simple | 92 | Transcribed (1 source error flagged) |
| Past Perfect Continuous | 93 | Transcribed |
| Future Perfect Simple | 96 | Transcribed (structure header + negation table errors flagged) |
| Future Perfect Continuous | 97 | Transcribed |
| Phrasal Verbs (basic) | 129 | Transcribed |
| Connectors | 130–131 | Transcribed (many FORMAL cells genuinely blank in source) |
| Idioms | 132 | Transcribed (only 4 rows exist on this page) |
| Phrasal Verbs (advanced) | 133–139 | Transcribed (bulleted-list format, not table format; p.133 is a divider page) |
| Verb Tense Summary — structures | 141 | Transcribed |
| Verb Tense Summary — examples | 142 | Transcribed |
