# Essential Vocabulary A1-C1 — Structured Extraction

**Source:** `2 ESSENTIAL VOCABULARY A1-C1 - Master APTIS.pdf`
**Extraction method:** `pdftotext -layout` (Windows PDF-render tool for the `Read` tool was unavailable — `pdftoppm`/poppler not installed — so the CLI `pdftotext`/`perl` toolchain was used instead to get authoritative page boundaries and full text).

## 0. Page count correction

`[REVIEW REQUIRED: source page-count estimate was wrong]` — The system-reported page count for this PDF was **97**. The actual page count, verified by splitting the extracted text on form-feed (`\x0c`) page-break characters and confirming page 60 renders empty/out-of-range, is **59 pages**. All extraction below uses real page numbers 1–59.

## 1. Document-level taxonomy

The document is **not** organized by CEFR level per item or per page — despite the cover page claiming "+2000 PALABRAS — A1-C1 LEVEL". There are no A1/A2/B1/B2/C tags anywhere in the body content. Instead it has three top-level parts, and within Part 1 the real organizing axis is **thematic category**, not level:

| Part | Pages | Title on divider page | Content status |
|---|---|---|---|
| 1 | 4–39 | "GENERAL VOCABULARY" | Populated — 29 thematic sections |
| 2 | 41–50 | "VOCABULARIO B2-C LEVEL" | **BLANK** — 10 pages contain only the footer watermark, no vocabulary |
| 3 | 52–59 | "FOR TEACHERS VOCABULARY" | Populated — 8 thematic sections |

Pages 1 (cover), 2 (index/TOC), 3 (Part 1 divider), 40 (Part 2 divider), 51 (Part 3 divider) are structural, not content pages.

`[REVIEW REQUIRED: promised B2-C level content is missing]` — Page 40 is a section-divider reading "VOCABULARIO / B2-C LEVEL" and the table of contents (page 2) explicitly advertises a "B2-C LEVEL VOCABULARY" part, but pages 41–50 (10 full pages — nearly 17% of the document) contain **zero vocabulary items**, only the repeated footer "www.masteraptis.com / Agustin Mata - uprgranada@gmail.com". This looks like a production/export error in the source PDF (content was likely deleted or never inserted before export). For the Android data model this means: **do not expect any dedicated B2-C-tagged vocabulary set from this source** — B2/C-level items must be sourced from context clues in Part 1 entries (e.g., "cybersecurity", "biodiversity", "renewable energy" read as higher-level) or from another document in the set.

`[REVIEW REQUIRED: "+2000 palabras" claim not substantiated]` — Total extractable entries across the whole document is approximately **1,100–1,150** (see per-section counts below), including thematic repeats (e.g. "fever/fiebre" appears in two of the three SALUD lists) and the exam-phrase entries in COMPARAR IMÁGENES. This is roughly half of the "+2000 palabras" claimed on the cover, consistent with the blank B2-C section accounting for the shortfall.

`[REVIEW REQUIRED: TOC categories narrower than delivered content]` — The index (page 2) lists **"Educación"** and **"Escuela"** as two separate thematic categories under Essential Vocabulary. Only one page actually exists for this area, titled **"MATERIAL ESCOLAR"** (page 11), and it only covers school *supplies* (book, pencil, backpack, homework, etc.) — not general education/schooling vocabulary (no "student", "teacher", "subject", "grade level" etc. in Part 1 — those concepts only appear in Part 3, For Teachers). Architecture implication: map "Educación"/"Escuela" categories to the narrower `MATERIAL ESCOLAR` item set, or plan to backfill from the Grammar document / another source.

No phrasal-verb list, idiom list, or general connectors list exists in this document (see Section 5).

---

## 2. Part 1 — General/Essential Vocabulary (pages 4–39)

Each section below is a distinct page-header topic as it physically appears in the PDF. Item count is an exact count for clean single-column lists, and a careful manual count (flagged "~") for two-column lists where `pdftotext -layout` occasionally shifted rows (see per-section review flags below).

### 2.1 SALUD (Health) — pages 4, 6, and part of page "6b" (3 separate word lists on health)
**Pages:** 4, 6, 6 (three distinct lists recur under the same "SALUD" header, apparently a progressive/reinforcement design — no level tag distinguishes them)
**Item count:** ~96 entries across all three lists (with intentional overlap — e.g., "fever/fiebre" and "headache/dolor de cabeza" appear in more than one list)

List 1 (page 4) — sample:
| English | Spanish |
|---|---|
| doctor | médico |
| nurse | enfermero/a |
| hospital | hospital |
| clinic | clínica |
| patient | paciente |
| medicine | medicina |
| pill | pastilla |
| prescription | receta médica |
| fever | fiebre |
| stomachache | dolor de estómago |
| cough | tos |
| cold | resfriado |
| flu | gripe |
| pain | dolor |
| emergency | emergencia |
| ambulance | ambulancia |
| surgery | cirugía |
| infection | infección |
| vaccine | vacuna |
| thermometer | termómetro |

`[REVIEW REQUIRED: column misalignment]` in the source layout for the tail of this list — "blood test / análisis de sangre", "treatment / tratamiento", "recovery / recuperación", "health / salud", "disease / enfermedad", "symptom / síntoma", "diagnosis / diagnóstico", "check-up / chequeo médico" render as visually staggered rows in `pdftotext -layout` output; pairing above is inferred from context, not 1:1 verified against the original PDF glyph positions.

List 2 (page 4/5) — sample (22 English terms, 18 Spanish, ~40 entries total incl. one-sided extras):
| English | Spanish |
|---|---|
| Health | Salud |
| Sick | Enfermo |
| Illness | Enfermedad |
| Disease | Enfermedad grave |
| Ache | Dolor leve |
| Allergy | Alergia |
| Wound | Herida |
| Cut | Corte |
| Bruise | Moretón / Hematoma |
| Burn | Quemadura |
| Sneeze | Estornudo |
| Vomit | Vómito |
| Dizziness | Mareo |
| Bleeding | Sangrado |
| Syrup | Jarabe |
| Injection / Shot | Inyección |
| First aid | Primeros auxilios |
| Health insurance | Seguro médico |
| X-ray | Radiografía |
| Crutches | Muletas |
| Wheelchair | Silla de ruedas |

List 3 (page 6) — sample (~28 entries):
| English | Spanish |
|---|---|
| asthma | asma |
| blood pressure | presión arterial |
| heart attack | ataque cardíaco |
| stroke | accidente cerebrovascular |
| virus | virus |
| bacteria | bacteria |
| inflammation | inflamación |
| therapy | terapia |
| physiotherapy | fisioterapia |
| mental health | salud mental |
| anxiety | ansiedad |
| depression | depresión |
| stress | estrés |
| checkup | revisión médica |
| surgeon | cirujano/a |
| emergency room | sala de emergencias |
| pharmacy | farmacia |
| chronic | crónico/a |
| acute | agudo/a |

`[REVIEW REQUIRED: column misalignment]` — same issue as List 1 affects rows from "appointment" onward in this list (right-hand column pairs — e.g. "prescription drug/medicamento recetado", "over-the-counter medicine/medicina sin receta", "vaccination/vacunación", "immunization/inmunización" — visually wrap across lines in the layout extraction).

### 2.2 VIAJES Y VACACIONES (Travel & Vacations)
**Page:** 7 | **Item count:** ~42
Sample: Travel/Viajar, Trip/Viaje (corto), Journey/Trayecto, Vacation (US)/Vacaciones, Holiday (UK)/Vacaciones, Tourist/Turista, Tourism/Turismo, Tourist attractions/Atracciones turísticas, Destination/Destino, Passport/Pasaporte, Visa/Visa, Suitcase/Maleta, Backpack/Mochila, Luggage-Baggage/Equipaje, Airport/Aeropuerto, Plane-Airplane/Avión, Flight/Vuelo, Boarding pass/Tarjeta de embarque, Check-in/Registro, Gate/Puerta de embarque, Departure/Salida, Arrival/Llegada, Delay/Retraso, Cancelled/Cancelado, Hotel/Hotel, Hostel/Hostal, Reservation-Booking/Reserva, Room/Habitación, Single room/Habitación individual, Double room/Habitación doble, Reception/Recepción, Key card/Tarjeta de habitación, Guest/Huésped, Beach/Playa, Sea-Ocean/Mar-Océano, Mountain/Montaña, Tour/Excursión, Guide/Guía, Map/Mapa, Travel agency/Agencia de viajes, Travel insurance/Seguro de viaje, Currency exchange/Cambio de moneda.
`[REVIEW REQUIRED]` TOC lists "Viajes" and "Vacaciones" as two separate categories; delivered content merges them into one page/section.

### 2.3 COMIDAS (Food) — 2 lists (meat/carbs page + meals/fruit-veg page)
**Pages:** 8, 9 | **Item count:** ~66
Page 8 sample: meat/carne, beef/carne de res, pork/cerdo, chicken/pollo, turkey/pavo, lamb/cordero, sausage/salchicha, bacon/tocino, ham/jamón, steak/filete-bistec, fish/pescado, salmon/salmón, tuna/atún, shrimp/camarón-gamba, crab/cangrejo, lobster/langosta, eggplant/berenjena, bread/pan, rice/arroz, pasta/pasta, noodles/fideos, flour/harina, sugar/azúcar, salt/sal, pepper/pimienta, oil/aceite, vinegar/vinagre, butter/mantequilla, cheese/queso, egg/huevo, milk/leche, yogurt/yogur.
Page 9 sample: food/comida, meal/comida, breakfast/desayuno, lunch/almuerzo, dinner/cena, snack/tentempié-bocadillo, appetizer/aperitivo, dessert/postre, drink-beverage/bebida, cake/pastel-torta, pie/tarta, cookie/galleta, ice cream/helado, chocolate/chocolate, candy/caramelo-dulce, pudding/flan-pudin, jelly/gelatina, honey/miel, syrup/jarabe-sirope, fruit/fruta, vegetable/verdura, apple/manzana, banana/plátano-banana, orange/naranja, grape/uva, watermelon/sandía, pineapple/piña, strawberry/fresa, cherry/cereza, lemon/limón, tomato/tomate, onion/cebolla, garlic/ajo, potato/patata-papa.

### 2.4 COCINA (Cooking)
**Page:** 10 | **Item count:** 20 (exact)
Full list: to cook/cocinar, to bake/hornear, to boil/hervir, to fry/freír, to grill/asar a la parrilla, to chop/picar, to mix/mezclar, pot/olla, pan/sartén, oven/horno, stove/estufa, microwave/microondas, knife/cuchillo, fork/tenedor, spoon/cuchara, plate/plato, bowl/cuenco-tazón, napkin/servilleta, glass/vaso, cup/taza.

### 2.5 MATERIAL ESCOLAR (School supplies)
**Page:** 11 | **Item count:** 19 (exact)
Full list: book/libro, notebook/cuaderno, pen/bolígrafo, pencil/lápiz, eraser/goma, ruler/regla, sharpener/sacapuntas, backpack-school bag/mochila, desk/escritorio-pupitre, board/pizarra, chalk/tiza, marker/rotulador, folder/carpeta, paper/papel, test-exam/prueba-examen, quiz/examen corto, homework/tarea, project/proyecto, report card/boletín de calificaciones.

### 2.6 TRABAJO (Work) — 2 lists
**Pages:** 12, 13 | **Item count:** ~52
Page 12 sample: job/trabajo-empleo, profession/profesión, career/carrera profesional, worker/trabajador, employee/empleado, employer/empleador, manager/gerente-encargado, boss/jefe, coworker/compañero de trabajo, assistant/asistente-auxiliar, engineer/ingeniero, architect/arquitecto, teacher/maestro-profesor, doctor/médico, nurse/enfermero/a, lawyer/abogado, secretary/secretaria, accountant/contador, technician/técnico, receptionist/recepcionista, cleaner/limpiador/a, driver/conductor, chef-cook/chef-cocinero, waiter-waitress/camarero-camarera, police officer/policía, fireman-firefighter/bombero.
Page 13 sample: resume-CV/currículum vitae, office/oficina, company/empresa, business/negocio, factory/fábrica, shop-store/tienda, construction site/obra, restaurant/restaurante, school/escuela, warehouse/almacén, remote work/trabajo remoto, home office/oficina en casa, cover letter/carta de presentación, application/solicitud, job interview/entrevista de trabajo, contract/contrato, salary/salario, wage/sueldo, paycheck/cheque de pago, promotion/ascenso, raise/aumento, training/capacitación, probation period/período de prueba, experience/experiencia, skills/habilidades, qualifications/cualificaciones.

### 2.7 TECNOLOGÍA (Technology)
**Page:** 14 | **Item count:** ~32
Sample: computer/computadora, laptop/portátil, desktop/ordenador de escritorio, tablet/tableta, smartphone/teléfono inteligente, mobile phone/teléfono móvil, screen-monitor/pantalla-monitor, keyboard/teclado, mouse/ratón, touchpad/panel táctil, charger/cargador, battery/batería, USB flash drive/memoria USB, headphones/auriculares, speaker/altavoz, webcam/cámara web, microphone/micrófono, internet/internet, Wi-Fi/wifi, network/red, website/sitio web, web page/página web, browser/navegador, link-hyperlink/enlace-hipervínculo, search engine/motor de búsqueda, to surf the web/navegar por internet, download/descargar, upload/subir, online/en línea, offline/fuera de línea, cloud/nube, email/correo electrónico.

### 2.8 CASA Y HOGAR (House & Home) — 2 lists
**Pages:** 15, 16 | **Item count:** ~69
Page 15 sample: house/casa, apartment-flat/departamento-piso, building/edificio, floor/piso, roof/techo, wall/pared, door/puerta, window/ventana, balcony/balcón, garden/jardín, yard/patio, garage/garaje, gate/portón-verja, stairs/escaleras, elevator-lift/ascensor, hallway-corridor/pasillo, entrance/entrada, chimney/chimenea, living room/sala de estar, bedroom/dormitorio-habitación, bathroom/baño, kitchen/cocina, dining room/comedor, laundry room/cuarto de lavado, guest room/habitación de invitados, office-study/oficina-estudio, attic/ático, basement/sótano, closet-wardrobe/armario-ropero, pantry/despensa.
Page 16 sample: furniture/muebles, bed/cama, mattress/colchón, pillow/almohada, blanket/manta, sheet/sábana, sofa-couch/sofá, armchair/sillón, chair/silla, table/mesa, coffee table/mesa de centro, nightstand/mesita de noche, wardrobe-closet/armario-clóset, shelf-bookshelf/estante-librero, dresser/tocador-cómoda, desk/escritorio, mirror/espejo, drawer/cajón, stove-cooker/estufa-cocina, oven/horno, microwave/microondas, fridge-refrigerator/refrigerador, freezer/congelador, sink/fregadero, dishwasher/lavavajillas, toaster/tostadora, kettle/hervidor, blender/licuadora, pot/olla, pan/sartén, plate/plato, bowl/bol-tazón, mug/taza, cup/taza, fork/tenedor, knife/cuchillo, spoon/cuchara, napkin-serviette/servilleta, cutting board/tabla de cortar.

`[REVIEW REQUIRED: column misalignment, page 16]` — In the extracted layout the right-hand (kitchenware) column visibly shifts by one row starting at "fridge / refrigerator" (e.g. raw extraction shows "dishwasher → l lt" and "toaster → lavavajillas" — clearly garbled). The pairing given above (fridge→refrigerador, dishwasher→lavavajillas, toaster→tostadora, kettle→hervidor, blender→licuadora) is inferred by matching plausible English-Spanish equivalents, not verified against original glyph coordinates. Recommend visually re-checking page 16 of the source PDF before finalizing this subsection in the database.

### 2.9 TIEMPO (Time)
**Page:** 17 | **Item count:** ~32
Full/near-full list: Time/Tiempo, Hour/Hora, Minute/Minuto, Second/Segundo, Day/Día, Week/Semana, Month/Mes, Year/Año, Morning/Mañana, Afternoon/Tarde, Evening/Noche (al anochecer), Night/Noche, Midnight/Medianoche, Noon/Mediodía, Sunrise/Amanecer, Sunset/Atardecer, Today/Hoy, Yesterday/Ayer, Tomorrow/Mañana, Calendar/Calendario, Watch/Reloj (de muñeca), Clock/Reloj (de pared), Schedule/Horario, Early/Temprano, Late/Tarde, Soon/Pronto, Now/Ahora, Always/Siempre, Sometimes/A veces, Never/Nunca, Before/Antes, After/Después.

### 2.10 CLIMA (Weather)
**Page:** 18 | **Item count:** ~33
Full/near-full list: Weather/Clima, Temperature/Temperatura, Forecast/Pronóstico, Sunny/Soleado, Cloudy/Nublado, Overcast/Cubierto, Rain/Lluvia, It's raining/Está lloviendo, Snow/Nieve, It's snowing/Está nevando, Wind/Viento, Windy/Ventoso, Storm/Tormenta, Thunder/Trueno, Lightning/Relámpago, Fog/Niebla, Foggy/Con niebla, Hail/Granizo, Humid/Húmedo, Dry/Seco, Hot/Caluroso, Warm/Cálido, Cool/Fresco, Cold/Frío, Freezing/Helado, Degrees/Grados, Clear/Despejado, Drizzle/Llovizna, Climate/Clima (general), Heatwave/Ola de calor, Frost/Escarcha, Breeze/Brisa, Shower/Chubasco.

### 2.11 SENTIMIENTOS (Feelings)
**Page:** 19 | **Item count:** ~39
Sample: Happy/Feliz, Sad/Triste, Angry/Enojado-Furioso, Excited/Emocionado, Nervous/Nervioso, Scared-Afraid/Asustado, Calm/Tranquilo, Tired/Cansado, Bored/Aburrido, Confused/Confundido, Frustrated/Frustrado, Surprised/Sorprendido, Embarrassed/Avergonzado, Lonely/Solo-Solitario, Shy/Tímido, Proud/Orgulloso, Grateful/Agradecido, Hopeful/Esperanzado, Anxious/Ansioso, In love/Enamorado, Jealous/Celoso, Worried/Preocupado, Relieved/Aliviado, Hurt/Herido, Ashamed/Avergonzado, Envious/Envidioso, Curious/Curioso, Confident/Seguro de sí mismo, Content/Satisfecho, Stressed/Estresado, Amazed/Asombrado, Nostalgic/Nostálgico, Inspired/Inspirado.
`[REVIEW REQUIRED: duplicate translation]` — "Embarrassed" and "Ashamed" both translate as "Avergonzado" in the source (Ashamed's more precise gloss appears as "Avergonzado (culpa)" i.e. shame from guilt, vs. plain embarrassment) — worth a disambiguating note field in the data model rather than two identical Spanish strings.
`[REVIEW REQUIRED: garbled entry]` — the raw extraction for "Guilty" renders as "( i l t) / Culpable" — an obvious OCR/text artifact; the English term is clearly "Guilty" (label garbled, translation intact).

### 2.12 DEPORTES (Sports)
**Page:** 20 | **Item count:** ~43
Sample: Sport/Deporte, Team/Equipo, Player/Jugador, Match-Game/Partido-Juego, Score/Puntuación-Marcador, Goal/Gol, Coach/Entrenador, Referee/Árbitro, Stadium/Estadio, Ball/Pelota-Balón, Win/Ganar, Lose/Perder, Draw-Tie/Empate, Championship/Campeonato, League/Liga, Athlete/Atleta, Medal/Medalla, Trophy/Trofeo, Olympic Games/Juegos Olímpicos, Soccer-Football/Fútbol, Basketball/Baloncesto, Tennis/Tenis, Baseball/Béisbol, Volleyball/Voleibol, Swimming/Natación, Running/Correr-Atletismo, Cycling/Ciclismo, Golf/Golf, Skiing/Esquí, Surfing/Surf, Ice skating/Patinaje sobre hielo, Martial arts/Artes marciales, Boxing/Boxeo, Climbing/Escalada, Horse riding/Equitación, Gymnastics/Gimnasia, Table tennis/Tenis de mesa, Badminton/Bádminton, Wrestling/Lucha libre, Yoga/Yoga.

### 2.13 OCIO (Leisure)
**Page:** 21 | **Item count:** ~42
Sample: Leisure/Ocio, Hobby/Pasatiempo, Entertainment/Entretenimiento, Movie-Film/Película, Cinema/Cine, Series-TV show/Serie-Programa TV, Music/Música, Song/Canción, Concert/Concierto, Dance/Bailar, Sing/Cantar, Read/Leer, Painting/Pintura, Drawing/Dibujo, Photography/Fotografía, Video games/Videojuegos, Board games/Juegos de mesa, Puzzle/Rompecabezas, Gardening/Jardinería, Cooking/Cocinar, Baking/Repostería, Knitting/Tejer, Sewing/Coser, Crafting/Manualidades, Hiking/Senderismo, Camping/Acampar, Fishing/Pescar, Traveling/Viajar, Going out/Salir, Shopping/Ir de compras, Watching TV/Ver la televisión, Playing an instrument/Tocar un instrumento, Piano/Piano, Guitar/Guitarra, Drums/Batería, Relaxing/Relajarse, Collecting/Coleccionar, Chess/Ajedrez, Journaling/Escribir un diario, Volunteering/Voluntariado, Socializing/Socializar, Meditation/Meditación.

### 2.14 CUERPO (Body)
**Page:** 22 | **Item count:** ~44
Sample: Body/Cuerpo, Head/Cabeza, Face/Cara, Eye/Ojo, Ear/Oreja, Nose/Nariz, Mouth/Boca, Teeth/Dientes, Tongue/Lengua, Neck/Cuello, Shoulder/Hombro, Arm/Brazo, Elbow/Codo, Hand/Mano, Finger/Dedo, Chest/Pecho, Back/Espalda, Stomach/Estómago, Leg/Pierna, Knee/Rodilla, Foot/Pie, Toe/Dedo del pie, Skin/Piel, Hair/Cabello-Pelo, Brain/Cerebro, Heart/Corazón, Lungs/Pulmones, Liver/Hígado, Bones/Huesos, Muscles/Músculos, Blood/Sangre, Nerve/Nervio, Nail/Uña, Spine/Columna vertebral, Waist/Cintura, Hip/Cadera, Ankle/Tobillo, Wrist/Muñeca, Throat/Garganta, Palm/Palma, Heel/Talón, Eyelid/Párpado, Eyebrow/Ceja, Eyelash/Pestaña.
`[REVIEW REQUIRED]` TOC calls this category "Cuerpo y Salud" (Body and Health), but the page content is purely anatomical vocabulary — no health-condition crossover terms (those live in SALUD instead). Fine for the data model as long as both categories are linked/tagged together in the UI.

### 2.15 RUTINA Y VIDA DIARIA (Daily routine)
**Page:** 23 | **Item count:** 23 (exact)
Full list: routine/rutina, schedule/horario, task/tarea, to wake up/despertarse, to get up/levantarse, to get dressed/vestirse, to have breakfast/desayunar, appointment/cita, to run errands/hacer recados, to clean/limpiar, chores/tareas domésticas, laundry/lavandería-colada, to cook/cocinar, to go grocery shopping/hacer la compra, meeting/reunión, lunch break/pausa para comer, to rest/descansar, to study/estudiar, habit/hábito, daily routine/rutina diaria, to go to bed/irse a dormir, to tidy up/ordenar, to commute/desplazarse al trabajo.

### 2.16 COMPRAS Y CONSUMO (Shopping & Consumption)
**Page:** 24 | **Item count:** 22 (exact)
Full list: size/talla, fitting room/probador, receipt/recibo, refund/reembolso, discount/descuento, sale/rebajas, brand/marca, price tag/etiqueta del precio, shopping cart/carrito, aisle/pasillo, cashier/cajero/a, customer/cliente, to try on/probarse, to return/devolver, warranty/garantía, delivery/entrega, shipping/envío, online shopping/compras online, product review/reseña, seller/vendedor, stock/inventario, bargain/ganga, checkout/caja (pagar).

### 2.17 TRANSPORTE Y MOVILIDAD (Transportation)
**Page:** 25 | **Item count:** 23 (exact)
Full list: ticket/billete, platform/andén, timetable/horario, traffic jam/atasco, driver's license/carnet de conducir, seatbelt/cinturón de seguridad, lane/carril, fuel/combustible, subway-metro/metro, bus stop/parada de autobús, car rental/alquiler de coches, route/ruta, highway-motorway/autopista, speed limit/límite de velocidad, roundabout/rotonda, parking lot/aparcamiento, to commute/desplazarse, helmet/casco, luggage/equipaje, departure/salida, arrival/llegada, delay/retraso, taxi rank/parada de taxis.

### 2.18 SALUD EMOCIONAL Y BIENESTAR (Emotional health & wellbeing)
**Page:** 26 | **Item count:** 20 (exact)
Full list: mood/estado de ánimo, stress/estrés, motivation/motivación, mental health/salud mental, anxiety/ansiedad, depression/depresión, confidence/confianza, self-esteem/autoestima, to relax/relajarse, to breathe/respirar, therapy/terapia, counselor/consejero, to meditate/meditar, mindfulness/atención plena, burnout/agotamiento, to express feelings/expresar sentimientos, relationship/relación, empathy/empatía, resilience/resiliencia, support/apoyo.
`[REVIEW REQUIRED]` Substantial term overlap with SALUD list 3 (stress, anxiety, depression, mental health, therapy all repeat) — intentional reinforcement or duplicate-source-material; flag for de-duplication logic in the DB layer (unique constraint on English term, or a many-to-many item↔category mapping instead of one row per category).

### 2.19 CULTURA Y SOCIEDAD (Culture & Society)
**Page:** 27 | **Item count:** 20 (exact)
Full list: tradition/tradición, custom/costumbre, festival/festival, heritage/patrimonio, media/medios de comunicación, news/noticias, documentary/documental, literature/literatura, novel/novela, actor/actor-actriz, theatre/teatro, audience/público, culture/cultura, myth/mito, belief/creencia, museum/museo, exhibition/exposición, to celebrate/celebrar, community/comunidad, society/sociedad.

### 2.20 MEDIO AMBIENTE (Environment)
**Page:** 28 | **Item count:** 20 (exact)
Full list: pollution/contaminación, recycling/reciclaje, climate change/cambio climático, global warming/calentamiento global, renewable energy/energía renovable, solar panels/paneles solares, drought/sequía, flood/inundación, waste/residuos, deforestation/deforestación, wildlife/vida salvaje, ecosystem/ecosistema, carbon footprint/huella de carbono, greenhouse gases/gases de efecto invernadero, compost/compost, biodiversity/biodiversidad, to protect/proteger, to recycle/reciclar, to reuse/reutilizar, to reduce/reducir.

### 2.21 CIENCIA Y ESPACIO (Science & Space)
**Page:** 29 | **Item count:** 20 (exact)
Full list: experiment/experimento, discovery/descubrimiento, researcher/investigador, lab/laboratorio, microscope/microscopio, theory/teoría, data/datos, evidence/evidencia, planet/planeta, galaxy/galaxia, universe/universo, gravity/gravedad, telescope/telescopio, astronaut/astronauta, spacecraft/nave espacial, orbit/órbita, atom/átomo, molecule/molécula, invention/invento, innovation/innovación.

### 2.22 POLÍTICA Y CIUDADANÍA (Politics & Citizenship)
**Page:** 30 | **Item count:** 20 (exact)
Full list: government/gobierno, prime minister/primer ministro, president/presidente, law/ley, rights/derechos, freedom/libertad, citizen/ciudadano, election/elección, candidate/candidato, parliament/parlamento, minister/ministro, vote/voto, democracy/democracia, debate/debate, campaign/campaña, constitution/constitución, justice/justicia, court/tribunal, public services/servicios públicos, taxes/impuestos.

### 2.23 ECONOMÍA Y FINANZAS (Economy & Finance)
**Page:** 31 | **Item count:** 20 (exact)
Full list: savings/ahorros, expenses/gastos, income/ingresos, budget/presupuesto, tax/impuesto, bill/factura, investment/inversión, loan/préstamo, mortgage/hipoteca, interest rate/tipo de interés, salary/salario, debt/deuda, credit card/tarjeta de crédito, bank account/cuenta bancaria, withdrawal/retirada de dinero, deposit/depósito, receipt/recibo, financial advisor/asesor financiero, economy/economía, cost of living/costo de vida.

### 2.24 RELACIONES HUMANAS (Human relationships)
**Page:** 32 | **Item count:** 20 (exact)
Full list: friendship/amistad, partner/pareja, relative/pariente, colleague/compañero, neighbour/vecino, trust/confianza, support/apoyo, honesty/honestidad, argument/discusión, agreement/acuerdo, to apologize/disculparse, to get along/llevarse bien, boundaries/límites, respect/respeto, to forgive/perdonar, conflict/conflicto, connection/conexión, breakup/ruptura, communication/comunicación, affection/afecto.

### 2.25 ARTE Y CREATIVIDAD (Art & Creativity)
**Page:** 33 | **Item count:** 20 (exact)
Full list: painting/pintura, sculpture/escultura, exhibition/exposición, gallery/galería, drawing/dibujo, sketch/boceto, masterpiece/obra maestra, creativity/creatividad, photographer/fotógrafo, design/diseño, architecture/arquitectura, stage/escenario, audience/audiencia, actor/actor, actress/actriz, performance/actuación, palette/paleta, canvas/lienzo, brush/pincel, composition/composición.

### 2.26 INTERNET (Internet & digital culture)
**Page:** 34 | **Item count:** 20 (exact)
Full list: cybersecurity/ciberseguridad, password/contraseña, username/nombre de usuario, social media/redes sociales, post/publicación, follower/seguidor, algorithm/algoritmo, artificial intelligence/inteligencia artificial, chatbot/chatbot, upload/subir, download/descargar, privacy/privacidad, account/cuenta, email/correo electrónico, spam/correo basura, malware/malware, website/sitio web, browser/navegador, link/enlace, screen time/tiempo de pantalla.
`[REVIEW REQUIRED]` TOC calls this "Internet y cultura digital" — content is purely internet/tech-safety terms, no broader "digital culture" concepts (e.g. no streaming, influencer, content creator terms).

### 2.27 EMERGENCIAS (Emergencies)
**Page:** 35 | **Item count:** 20 (exact)
Full list: emergency/emergencia, ambulance/ambulancia, accident/accidente, injury/lesión, rescue/rescate, fire/fuego, smoke/humo, fire extinguisher/extintor, police/policía, danger/peligro, warning/advertencia, evacuation/evacuación, first aid/primeros auxilios, heartbeat/latido, paramedic/paramédico, wound/herida, bruise/moretón, collapse/desmayo, emergency exit/salida de emergencia, siren/sirena.
`[REVIEW REQUIRED]` TOC calls this "Emergencias y seguridad" (Emergencies and safety); "seguridad" (security/safety) concepts like home security, safety equipment (beyond fire extinguisher) are not covered here.

### 2.28 NATURALEZA (Nature & outdoor activities)
**Page:** 36 | **Item count:** ~31
Sample: plant/planta, tree/árbol, grass/hierba, rock/roca, landscape/paisaje, nature reserve/reserva natural, viewpoint/mirador, tent/tienda de campaña, sleeping bag/saco de dormir, campfire/fogata, flashlight/linterna, binoculars/prismáticos, to hike/hacer senderismo, to climb/escalar, to explore/explorar, to observe/observar, hiking/senderismo, camping/acampada, trail/sendero, path/camino, compass/brújula, map/mapa, forest/bosque, mountain/montaña, valley/valle, river/río, lake/lago, waterfall/cascada, cliff/acantilado, cave/cueva, wildlife/fauna.

### 2.29 SERVICIOS PÚBLICOS (Public services)
**Page:** 37 | **Item count:** ~20
Sample: town hall/ayuntamiento, electricity/electricidad, gas supply/suministro de gas, health service/servicio sanitario, public transport/transporte público, permit/permiso, application/solicitud, water bill/factura del agua, garbage collection/recogida de basura, customer service/atención al cliente, social services/servicios sociales, library/biblioteca pública, emergency services/servicios de emergencia, tax office/oficina de impuestos, public worker/funcionario, sewage system/alcantarillado, street lighting/alumbrado público, maintenance/mantenimiento, public park/parque público, civil registry/registro civil.
`[REVIEW REQUIRED: column misalignment]` — same layout-wrap issue as page 16 affects the right-hand column here; pairings are inferred from plausible context, not glyph-verified.

### 2.30 COMPARAR IMÁGENES (Comparing images — exam-technique phrases, not single words)
**Pages:** 38, 39 | **Item count:** ~39 phrases (not vocabulary words — functional/exam-strategy language for the APTIS picture-comparison speaking task)

Page 38 — Expresiones útiles (useful expressions): In the first image/En la primera imagen, In the second image/En la segunda imagen, Both images show/Ambas imágenes muestran, In both pictures/En ambas fotos, In contrast/En contraste, However/Sin embargo, On the one hand / On the other hand/Por un lado / Por otro lado, While/Mientras que, Unlike/A diferencia de, Similar to/Similar a, Different from/Diferente de.

Page 38 — Verbos útiles (useful verbs): Show/Mostrar, Depict/Representar, Compare/Comparar, Contrast/Contrastar, Look like/Parecer, Focus on/Centrarse en, Represent/Representar, Appear/Aparecer, Seem/Parecer.

Page 39 — Adjetivos comparativos (comparative adjectives): Bigger/Más grande, Smaller/Más pequeño, Brighter/Más brillante, Darker/Más oscuro, More modern/Más moderno, Older/Más antiguo, More crowded/Más concurrido, Quieter/Más tranquilo, Cleaner/Más limpio, More colorful/Más colorido, More natural/Más natural.

Page 39 — Ubicaciones en la imagen (locations in the image): In the background/En el fondo, In the foreground/En primer plano, In the top right corner/En la esquina superior derecha, In the bottom left corner/En la esquina inferior izquierda, In the middle/En el centro, On the left / On the right/A la izquierda / A la derecha.

`[REVIEW REQUIRED: data-model implication]` — This section is structurally different from the rest of the document (functional exam phrases, not lexical items with clean 1:1 word translation). Recommend a separate `ExamPhrase` or `FunctionalLanguage` entity distinct from `VocabularyItem`, tagged to the specific APTIS speaking-task type ("picture comparison"), rather than force-fitting into the vocabulary table.

---

## 3. Part 2 — B2-C Level Vocabulary (pages 41–50)

**Status: EMPTY.** No vocabulary content exists on any of these 10 pages. Each page contains only the recurring footer text "www.masteraptis.com" and "Agustin Mata - uprgranada@gmail.com" — confirmed by direct text-length measurement per page (each of pages 41–50 extracts to exactly 80 characters, matching only the footer boilerplate, vs. 500–2000+ characters on every populated content page). See Section 1 flag above.

---

## 4. Part 3 — For Teachers Vocabulary (pages 52–59)

All 8 sub-categories promised in the table of contents (page 2) are present and match exactly.

### 4.1 CLASSROOM
**Page:** 52 | **Item count:** 17 (exact)
Full list: classroom/aula, whiteboard/pizarra blanca, blackboard/pizarra, marker/rotulador, chalk/tiza, projector/proyector, screen/pantalla, desk/escritorio-pupitre, chair/silla, textbook/libro de texto, worksheet/ficha de trabajo, notebook/cuaderno, pen/bolígrafo, pencil/lápiz, eraser/borrador, ruler/regla, scissors/tijeras.

### 4.2 ACTIVIDADES (Activities)
**Page:** 53 | **Item count:** 17 (exact)
Full list: lesson plan/planificación de la clase, activity/actividad, group work/trabajo en grupo, pair work/trabajo en pareja, individual work/trabajo individual, discussion/discusión, debate/debate, role play/juego de roles, brainstorming/lluvia de ideas, presentation/presentación, project/proyecto, homework/tarea-deberes, assessment/evaluación, quiz/prueba-cuestionario, test/examen, exam/examen, feedback/retroalimentación.

### 4.3 EVALUACIÓN (Assessment)
**Page:** 54 | **Item count:** 17 (exact)
Full list: grade/nota-calificación, mark/nota, pass/aprobar, fail/suspender, progress/progreso, improvement/mejora, skill/habilidad, knowledge/conocimiento, understanding/comprensión, comprehension/comprensión lectora, listening/comprensión auditiva, speaking/expresión oral, writing/expresión escrita, reading/lectura, exam results/resultados del examen, self-assessment/autoevaluación, peer assessment/evaluación entre compañeros.

### 4.4 GESTIÓN DEL AULA (Classroom management)
**Page:** 55 | **Item count:** 14 (exact)
Full list: rules/normas, behavior/comportamiento, discipline/disciplina, attention/atención, participation/participación, motivation/motivación, reward/recompensa, punishment/castigo, conflict/conflicto, resolution/resolución, support/apoyo, encouragement/estímulo-motivación, supervision/supervisión, classroom management/gestión del aula.

### 4.5 TECNOLOGÍA (Educational technology)
**Page:** 56 | **Item count:** 14 (exact)
Full list: digital tools/herramientas digitales, educational software/software educativo, online learning/aprendizaje en línea, platform/plataforma, learning management system (LMS)/sistema de gestión de aprendizaje, interactive whiteboard/pizarra interactiva, video conference/videoconferencia, e-learning/aprendizaje electrónico, app/aplicación, computer/ordenador, tablet/tableta, smartphone/teléfono inteligente, website/sitio web, resource/recurso.
`[REVIEW REQUIRED: column misalignment]` — the raw extraction shows English and Spanish terms shifted by one row against each other in this table (e.g. "digital tools" lines up with "herramientas digitales" but by row 3 the pairing visibly drifts). Pairing above reconstructed by matching plausible term pairs; recommend visual re-check of page 56.

### 4.6 COMUNICACIÓN (Communication)
**Page:** 57 | **Item count:** 16 (exact)
Full list: teacher/profesor-maestra, student/estudiante-alumno, parent/padre-madre, colleague/colega, headteacher/principal/director(a), assistant/asistente, mentor/mentor, support staff/personal de apoyo, meeting/reunión, consultation/consulta, advice/consejo, instructions/instrucciones, explanation/explicación, question/pregunta, answer/respuesta, discussion/discusión.

### 4.7 NIVELES ESCOLARES (School levels)
**Page:** 58 | **Item count:** 20 (exact)
Full list: kindergarten/educación infantil-jardín de infancia, preschool/preescolar, primary school/escuela primaria-colegio, elementary school/primaria, middle school/secundaria básica-preadolescencia, junior high school/presecundaria-secundaria baja, high school/instituto-secundaria, upper secondary/bachillerato, vocational school/escuela profesional-FP, technical school/instituto técnico, college/facultad-universidad (según país), university/universidad, undergraduate studies/estudios de grado, bachelor's degree/título universitario-grado, master's degree/máster, postgraduate studies/estudios de posgrado, doctoral degree/PhD/doctorado, language school/escuela de idiomas, evening classes/clases nocturnas, online course/curso online.

### 4.8 DESARROLLO PROFESIONAL (Professional development)
**Page:** 59 (final page) | **Item count:** 14 (exact)
Full list: training/formación, workshop/taller, seminar/seminario, conference/conferencia, certificate/certificado, qualification/titulación, continuing education/educación continua, professional development/desarrollo profesional, experience/experiencia, career/carrera profesional, skill development/desarrollo de habilidades, observation/observación, reflection/reflexión, peer review/evaluación entre colegas.

---

## 5. Cross-cutting lists (phrasal verbs / idioms / connectors / audio)

`[REVIEW REQUIRED: architecture decision needed]` This document contains **none** of the following, confirmed by full-text review of all 59 pages:

- **Phrasal verbs list:** Not present. No page or section is labeled "phrasal verbs" and no systematic multi-word-verb list appears (a few multi-word terms like "to go to bed", "to run errands", "to try on" appear embedded in thematic lists, but there is no dedicated phrasal-verb taxonomy). **Phrasal verbs must be sourced from the Grammar document**, not from this Vocabulary document — do not build a `PhrasalVerb` extraction pipeline against this PDF.
- **Idioms list:** Not present anywhere in the document.
- **Connectors list:** Not present as a general-purpose linking-words list. The closest analog is the small "Expresiones útiles" set inside COMPARAR IMÁGENES (Section 2.30 above — "However/Sin embargo", "In contrast/En contraste", "While/Mientras que", "Unlike/A diferencia de"), but that set is scoped specifically to the picture-comparison speaking task, not general essay/writing connectors. A general connectors list, if it exists in this course, likely lives in the Grammar document.
- **Audio/pronunciation guidance:** None found. No IPA transcriptions, no "🔊 audio available" markers, no phonetic respelling, and no reference to an accompanying audio file or app feature anywhere in the extracted text.

---

## 6. Summary counts for quick reference

| Part | Sections | Approx. total items |
|---|---|---|
| Part 1 — General/Essential Vocabulary | 29 thematic sections (incl. Comparar Imágenes as phrases) | ~987 |
| Part 2 — B2-C Level Vocabulary | 0 (blank) | 0 |
| Part 3 — For Teachers Vocabulary | 8 thematic sections | ~129 |
| **Grand total** | **37 populated sections** | **~1,116** |

Note: this total includes intentional cross-list repetition (e.g., "stress/estrés" appears in both SALUD and SALUD EMOCIONAL) and the 39 exam-technique phrases in Comparar Imágenes, which arguably shouldn't be counted as the same entity type as single/compound-word vocabulary (see Section 2.30 review flag). A de-duplicated, phrase-excluded count would be meaningfully lower, roughly 950–1,000 unique lexical items.

## 7. Review flags — consolidated list

1. Source page-count estimate (97) was wrong; actual is 59 pages.
2. Cover claims "+2000 palabras A1-C1" but only ~1,100 entries exist, and the entire promised "B2-C LEVEL VOCABULARY" section (pages 41–50, 10 pages) is blank.
3. No CEFR level tags anywhere in body content — level cannot be derived from this source; would need manual/external tagging.
4. TOC categories "Educación" and "Escuela" collapse into a single narrower "MATERIAL ESCOLAR" (school supplies only) section.
5. Column misalignment in `pdftotext -layout` extraction affects at least 3 two-column tables (SALUD list 1 tail, SALUD list 3 tail, CASA Y HOGAR page 16 kitchenware table, SERVICIOS PÚBLICOS page 37, TECNOLOGÍA-for-teachers page 56) — pairings given are inferred from context and should be visually spot-checked against the original PDF before being trusted as ground truth in the database.
6. "Embarrassed" and "Ashamed" both map to Spanish "Avergonzado" in SENTIMIENTOS — a distinguishing usage note may be needed.
7. Garbled OCR artifact for the word "Guilty" in SENTIMIENTOS (label rendered as "( i l t)" in raw extraction; translation "Culpable" intact).
8. TOC label "Cuerpo y Salud" for the CUERPO page is broader than delivered content (pure anatomy, no health-condition crossover).
9. TOC label "Internet y cultura digital" for the INTERNET page is broader than delivered content (pure internet/security terms, no broader digital-culture vocabulary).
10. TOC label "Emergencias y seguridad" for the EMERGENCIAS page is broader than delivered content (emergency-response terms only, minimal general safety/security vocabulary).
11. COMPARAR IMÁGENES (Section 2.30) is structurally a functional-phrase set for one specific speaking-task type, not lexical vocabulary — recommend a separate `ExamPhrase` entity rather than folding into `VocabularyItem`.
12. Significant intentional term repetition across categories (SALUD ↔ SALUD EMOCIONAL, CASA ↔ COCINA kitchenware, etc.) — needs a de-duplication or many-to-many category-tagging strategy in the data model rather than one-category-per-item.
13. No phrasal verbs, idioms, or general connectors lists exist in this document at all — confirm these live in the separate Grammar document before designing those entity types against this source.
14. No audio/pronunciation guidance exists in this document.
