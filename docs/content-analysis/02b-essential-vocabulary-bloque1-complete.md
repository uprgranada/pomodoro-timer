# Essential Vocabulary A1-C1 — Bloque 1 (Part 1), transcripción COMPLETA

## Qué es este documento

Este archivo reemplaza, para efectos de contenido completo, la MUESTRA parcial (~45 palabras)
transcrita en la sección "2. Part 1" de `docs/content-analysis/02-essential-vocabulary-extract.md`
(líneas ~32-256 de ese archivo). Esa extracción de Fase 0 fue explícitamente una muestra
representativa, no la lista íntegra.

Este documento contiene la transcripción VERBATIM de **todas** las entradas inglés-español de las
páginas 4 a 39 del PDF fuente:

`C:\Users\uprgr\Documents\APTIS\2 ESSENTIAL VOCABULARY A1-C1 - Master APTIS.pdf`

**No se modifica ni se sobrescribe** `02-essential-vocabulary-extract.md`. Este es un archivo nuevo.

## Método de extracción

- Herramienta: `pdftotext` (xpdf 4.06) vía Bash, con tres modos comparados para resolver
  ambigüedades de columnas:
  - `-layout` (preserva maquetación visual — útil para ver la disposición de columnas, pero se
    desordena en páginas con salto de línea dentro de una celda de traducción).
  - `-table` (variante optimizada para tablas — igual de afectada por wraps de 2 líneas).
  - `-raw` (mantiene el orden del *content stream* del PDF — en este documento resultó ser el modo
    que reconstruye correctamente pares inglés-español incluso cuando la traducción ocupa 2 líneas
    visuales, porque el generador del PDF escribe cada celda como un objeto de texto consecutivo:
    término inglés, luego su traducción completa, antes de pasar al siguiente término).
- Se usó `-raw` como fuente primaria para reconstruir cada par, verificando cruzadamente con
  `-table`/`-layout` en las páginas que la Fase 0 marcó como con "columnas descuadradas por marca
  de agua" (p. 4, 6, 16, 37) y en cualquier otra página donde apareciera texto sospechoso.
- No se dispone de `pdftoppm`/`gs`/ImageMagick en este entorno, así que no fue posible renderizar
  las páginas como imagen para inspección visual directa. Donde el texto extraído es
  genuinemente ilegible o incompleto (no un simple problema de orden de columnas resoluble con
  `-raw`), se marca `[REVIEW REQUIRED]` en vez de adivinar el contenido.
- Los encabezados de página repetidos ("Agustin Mata - uprgranada@gmail.com", "www.masteraptis.com")
  y los títulos de sección (p. ej. "SALUD", "TRABAJO") NO se cuentan como entradas de vocabulario.
  Tampoco se cuentan las filas de rótulo de columna ("Inglés / Español") ni los subtítulos de
  categoría interna de la página 38-39 ("Expresiones útiles", "Verbos útiles", "Adjetivos
  comparativos", "Ubicaciones en la imagen") — se mencionan en las notas de cada página pero no
  aparecen como filas de la tabla.

## Hallazgo sobre el recuento total

La portada del documento estima **~987 palabras** para el Bloque 1 (páginas 4-39). El recuento
real de esta transcripción es **989 entradas inglés-español**. La diferencia es mínima (+2), pero
se reporta explícitamente porque, como en extracciones anteriores de este proyecto, el recuento
estimado de la portada no coincide exactamente con el contenido real.

## Resultado de verificación de las páginas marcadas por Fase 0 (4, 6, 16, 37)

- **Página 4**: el modo `-layout` desalinea visualmente la fila "blood test" (su traducción
  "análisis de sangre" ocupa 2 líneas), pero el contenido es recuperable sin ambigüedad vía
  `-raw`. Sin incidencias reales — no requiere REVIEW.
- **Página 6**: varias entradas con traducciones o términos ingleses de 2 líneas ("stroke" →
  "accidente cerebrovascular", "emergency room" → "sala de emergencias", "prescription drug" →
  "medicamento recetado", "over-the-counter medicine" → "medicina sin receta") se desordenan en
  `-layout`/`-table`, pero `-raw` las reconstruye limpiamente. Sin incidencias reales — no
  requiere REVIEW.
- **Página 16**: aquí SÍ hay corrupción real de texto, no solo desorden de columnas. Ver sección
  "Review flags" — 2 entradas afectadas ("fridge / refrigerator", "sink").
- **Página 37**: igual que las páginas 4 y 6, el desorden es solo visual (`-layout`/`-table`); con
  `-raw` todas las entradas ("garbage collection", "customer service", "emergency services", "tax
  office", "street lighting", etc.) se reconstruyen sin ambigüedad. Sin incidencias reales — no
  requiere REVIEW.

Adicionalmente se encontró una anomalía de texto en la **página 19** (SENTIMIENTOS), no
mencionada en la lista de Fase 0 — ver "Review flags".

---

## Página 4 — SALUD (bloque básico)

| Inglés | Español | Página |
|---|---|---|
| doctor | médico | 4 |
| nurse | enfermero/a | 4 |
| hospital | hospital | 4 |
| clinic | clínica | 4 |
| patient | paciente | 4 |
| medicine | medicina | 4 |
| pill | pastilla | 4 |
| prescription | receta médica | 4 |
| fever | fiebre | 4 |
| headache | dolor de cabeza | 4 |
| stomachache | dolor de estómago | 4 |
| cough | tos | 4 |
| cold | resfriado | 4 |
| flu | gripe | 4 |
| pain | dolor | 4 |
| emergency | emergencia | 4 |
| ambulance | ambulancia | 4 |
| surgery | cirugía | 4 |
| infection | infección | 4 |
| vaccine | vacuna | 4 |
| thermometer | termómetro | 4 |
| blood | sangre | 4 |
| blood test | análisis de sangre | 4 |
| treatment | tratamiento | 4 |
| recovery | recuperación | 4 |
| health | salud | 4 |
| disease | enfermedad | 4 |
| symptom | síntoma | 4 |
| diagnosis | diagnóstico | 4 |
| check-up | chequeo médico | 4 |

(30 entradas)

## Página 5 — SALUD (lista ampliada)

Nota: esta página reutiliza el mismo tema "SALUD" con una lista más extensa y con mayúscula
inicial; incluye repeticiones parciales respecto a la página 4 (p. ej. Headache/Nurse/Clinic ya
aparecían) — no es un error, es una característica del documento fuente.

| Inglés | Español | Página |
|---|---|---|
| Health | Salud | 5 |
| Sick | Enfermo | 5 |
| Illness | Enfermedad | 5 |
| Disease | Enfermedad grave | 5 |
| Pain | Dolor | 5 |
| Ache | Dolor leve | 5 |
| Headache | Dolor de cabeza | 5 |
| Stomachache | Dolor de estómago | 5 |
| Fever | Fiebre | 5 |
| Cough | Tos | 5 |
| Cold | Resfriado | 5 |
| Flu | Gripe | 5 |
| Allergy | Alergia | 5 |
| Infection | Infección | 5 |
| Wound | Herida | 5 |
| Cut | Corte | 5 |
| Bruise | Moretón / Hematoma | 5 |
| Burn | Quemadura | 5 |
| Sneeze | Estornudo | 5 |
| Vomit | Vómito | 5 |
| Dizziness | Mareo | 5 |
| Bleeding | Sangrado | 5 |
| Nurse | Enfermero/a | 5 |
| Clinic | Clínica | 5 |
| Medicine | Medicina | 5 |
| Pill | Pastilla | 5 |
| Syrup | Jarabe | 5 |
| Injection / Shot | Inyección | 5 |
| Vaccine | Vacuna | 5 |
| Prescription | Receta médica | 5 |
| Treatment | Tratamiento | 5 |
| Surgery | Cirugía | 5 |
| Recovery | Recuperación | 5 |
| First aid | Primeros auxilios | 5 |
| Appointment | Cita médica | 5 |
| Health insurance | Seguro médico | 5 |
| Check-up | Revisión médica | 5 |
| X-ray | Radiografía | 5 |
| Crutches | Muletas | 5 |
| Wheelchair | Silla de ruedas | 5 |

(40 entradas)

## Página 6 — SALUD (bloque temático adicional)

| Inglés | Español | Página |
|---|---|---|
| appointment | cita médica | 6 |
| checkup | revisión médica | 6 |
| surgeon | cirujano/a | 6 |
| clinic visit | visita a la clínica | 6 |
| emergency room | sala de emergencias | 6 |
| pharmacy | farmacia | 6 |
| prescription drug | medicamento recetado | 6 |
| over-the-counter medicine | medicina sin receta | 6 |
| vaccination | vacunación | 6 |
| immunization | inmunización | 6 |
| symptom | síntoma | 6 |
| chronic | crónico/a | 6 |
| acute | agudo/a | 6 |
| allergy | alergia | 6 |
| asthma | asma | 6 |
| blood pressure | presión arterial | 6 |
| heart attack | ataque cardíaco | 6 |
| stroke | accidente cerebrovascular | 6 |
| infection | infección | 6 |
| virus | virus | 6 |
| bacteria | bacteria | 6 |
| inflammation | inflamación | 6 |
| therapy | terapia | 6 |
| physiotherapy | fisioterapia | 6 |
| mental health | salud mental | 6 |
| anxiety | ansiedad | 6 |
| depression | depresión | 6 |
| stress | estrés | 6 |

(28 entradas)

## Página 7 — VIAJES Y VACACIONES

| Inglés | Español | Página |
|---|---|---|
| Travel | Viajar | 7 |
| Trip | Viaje (corto) | 7 |
| Journey | Trayecto | 7 |
| Vacation (US) | Vacaciones | 7 |
| Holiday (UK) | Vacaciones | 7 |
| Tourist | Turista | 7 |
| Tourism | Turismo | 7 |
| Tourist attractions | Atracciones turísticas | 7 |
| Destination | Destino | 7 |
| Passport | Pasaporte | 7 |
| Visa | Visa | 7 |
| Suitcase | Maleta | 7 |
| Backpack | Mochila | 7 |
| Luggage / Baggage | Equipaje | 7 |
| Airport | Aeropuerto | 7 |
| Plane / Airplane | Avión | 7 |
| Flight | Vuelo | 7 |
| Boarding pass | Tarjeta de embarque | 7 |
| Check-in | Registro | 7 |
| Gate | Puerta de embarque | 7 |
| Departure | Salida | 7 |
| Arrival | Llegada | 7 |
| Delay | Retraso | 7 |
| Cancelled | Cancelado | 7 |
| Hotel | Hotel | 7 |
| Hostel | Hostal | 7 |
| Reservation / Booking | Reserva | 7 |
| Room | Habitación | 7 |
| Single room | Habitación individual | 7 |
| Double room | Habitación doble | 7 |
| Reception | Recepción | 7 |
| Key card | Tarjeta de habitación | 7 |
| Guest | Huésped | 7 |
| Beach | Playa | 7 |
| Sea / Ocean | Mar / Océano | 7 |
| Mountain | Montaña | 7 |
| Tour | Excursión | 7 |
| Guide | Guía | 7 |
| Map | Mapa | 7 |
| Travel agency | Agencia de viajes | 7 |
| Travel insurance | Seguro de viaje | 7 |
| Currency exchange | Cambio de moneda | 7 |

(42 entradas)

## Página 8 — COMIDAS (bloque 1)

| Inglés | Español | Página |
|---|---|---|
| bread | pan | 8 |
| rice | arroz | 8 |
| pasta | pasta | 8 |
| noodles | fideos | 8 |
| flour | harina | 8 |
| sugar | azúcar | 8 |
| salt | sal | 8 |
| pepper | pimienta | 8 |
| oil | aceite | 8 |
| vinegar | vinagre | 8 |
| butter | mantequilla | 8 |
| cheese | queso | 8 |
| egg | huevo | 8 |
| milk | leche | 8 |
| yogurt | yogur | 8 |
| meat | carne | 8 |
| beef | carne de res | 8 |
| pork | cerdo | 8 |
| chicken | pollo | 8 |
| turkey | pavo | 8 |
| lamb | cordero | 8 |
| sausage | salchicha | 8 |
| bacon | tocino / panceta | 8 |
| ham | jamón | 8 |
| steak | filete / bistec | 8 |
| fish | pescado | 8 |
| salmon | salmón | 8 |
| tuna | atún | 8 |
| shrimp | camarón / gamba | 8 |
| crab | cangrejo | 8 |
| lobster | langosta | 8 |
| eggplant | berenjena | 8 |

(32 entradas)

## Página 9 — COMIDAS (bloque 2)

| Inglés | Español | Página |
|---|---|---|
| food | comida | 9 |
| meal | comida (una comida) | 9 |
| breakfast | desayuno | 9 |
| lunch | almuerzo | 9 |
| dinner | cena | 9 |
| snack | tentempié / bocadillo | 9 |
| appetizer | aperitivo | 9 |
| dessert | postre | 9 |
| drink / beverage | bebida | 9 |
| fruit | fruta | 9 |
| vegetable | verdura | 9 |
| apple | manzana | 9 |
| banana | plátano / banana | 9 |
| orange | naranja | 9 |
| grape | uva | 9 |
| watermelon | sandía | 9 |
| pineapple | piña | 9 |
| strawberry | fresa | 9 |
| cherry | cereza | 9 |
| lemon | limón | 9 |
| tomato | tomate | 9 |
| onion | cebolla | 9 |
| garlic | ajo | 9 |
| potato | patata / papa | 9 |
| cake | pastel / torta | 9 |
| pie | tarta | 9 |
| cookie | galleta | 9 |
| ice cream | helado | 9 |
| chocolate | chocolate | 9 |
| candy | caramelo / dulce | 9 |
| pudding | flan / pudin | 9 |
| jelly | gelatina | 9 |
| honey | miel | 9 |
| syrup | jarabe / sirope | 9 |

(34 entradas)

## Página 10 — COCINA

| Inglés | Español | Página |
|---|---|---|
| to cook | cocinar | 10 |
| to bake | hornear | 10 |
| to boil | hervir | 10 |
| to fry | freír | 10 |
| to grill | asar a la parrilla | 10 |
| to chop | picar | 10 |
| to mix | mezclar | 10 |
| pot | olla | 10 |
| pan | sartén | 10 |
| oven | horno | 10 |
| stove | estufa | 10 |
| microwave | microondas | 10 |
| knife | cuchillo | 10 |
| fork | tenedor | 10 |
| spoon | cuchara | 10 |
| plate | plato | 10 |
| bowl | cuenco / tazón | 10 |
| napkin | servilleta | 10 |
| glass | vaso | 10 |
| cup | taza | 10 |

(20 entradas)

## Página 11 — MATERIAL ESCOLAR

| Inglés | Español | Página |
|---|---|---|
| book | libro | 11 |
| notebook | cuaderno | 11 |
| pen | bolígrafo | 11 |
| pencil | lápiz | 11 |
| eraser | goma | 11 |
| ruler | regla | 11 |
| sharpener | sacapuntas | 11 |
| backpack / school bag | mochila | 11 |
| desk | escritorio / pupitre | 11 |
| board | pizarra | 11 |
| chalk | tiza | 11 |
| marker | rotulador | 11 |
| folder | carpeta | 11 |
| paper | papel | 11 |
| test / exam | prueba / examen | 11 |
| quiz | examen corto | 11 |
| homework | tarea | 11 |
| project | proyecto | 11 |
| report card | boletín de calificaciones | 11 |

(19 entradas)

## Página 12 — TRABAJO (bloque 1)

| Inglés | Español | Página |
|---|---|---|
| job | trabajo / empleo | 12 |
| profession | profesión | 12 |
| career | carrera profesional | 12 |
| worker | trabajador | 12 |
| employee | empleado | 12 |
| employer | empleador | 12 |
| manager | gerente / encargado | 12 |
| boss | jefe | 12 |
| coworker | compañero de trabajo | 12 |
| assistant | asistente / auxiliar | 12 |
| engineer | ingeniero | 12 |
| architect | arquitecto | 12 |
| teacher | maestro / profesor | 12 |
| doctor | médico | 12 |
| nurse | enfermero/a | 12 |
| lawyer | abogado | 12 |
| secretary | secretaria | 12 |
| accountant | contador | 12 |
| technician | técnico | 12 |
| receptionist | recepcionista | 12 |
| cleaner | limpiador/a | 12 |
| driver | conductor | 12 |
| chef / cook | chef / cocinero | 12 |
| waiter / waitress | camarero / camarera | 12 |
| police officer | policía | 12 |
| fireman / firefighter | bombero | 12 |

(26 entradas)

## Página 13 — TRABAJO (bloque 2)

| Inglés | Español | Página |
|---|---|---|
| resume / CV | currículum vitae | 13 |
| office | oficina | 13 |
| company | empresa | 13 |
| business | negocio | 13 |
| factory | fábrica | 13 |
| shop / store | tienda | 13 |
| construction site | obra | 13 |
| restaurant | restaurante | 13 |
| school | escuela | 13 |
| warehouse | almacén | 13 |
| remote work | trabajo remoto | 13 |
| home office | oficina en casa | 13 |
| cover letter | carta de presentación | 13 |
| application | solicitud | 13 |
| job interview | entrevista de trabajo | 13 |
| contract | contrato | 13 |
| salary | salario | 13 |
| wage | sueldo | 13 |
| paycheck | cheque de pago | 13 |
| promotion | ascenso | 13 |
| raise | aumento | 13 |
| training | capacitación | 13 |
| probation period | período de prueba | 13 |
| experience | experiencia | 13 |
| skills | habilidades | 13 |
| qualifications | cualificaciones | 13 |

(26 entradas)

## Página 14 — TECNOLOGÍA

| Inglés | Español | Página |
|---|---|---|
| computer | computadora | 14 |
| laptop | portátil | 14 |
| desktop | ordenador de escritorio | 14 |
| tablet | tableta | 14 |
| smartphone | teléfono inteligente | 14 |
| mobile phone | teléfono móvil | 14 |
| screen / monitor | pantalla / monitor | 14 |
| keyboard | teclado | 14 |
| mouse | ratón | 14 |
| touchpad | panel táctil | 14 |
| charger | cargador | 14 |
| battery | batería | 14 |
| USB flash drive | memoria USB | 14 |
| headphones | auriculares | 14 |
| speaker | altavoz | 14 |
| webcam | cámara web | 14 |
| microphone | micrófono | 14 |
| internet | internet | 14 |
| Wi-Fi | wifi | 14 |
| network | red | 14 |
| website | sitio web | 14 |
| web page | página web | 14 |
| browser | navegador | 14 |
| link / hyperlink | enlace / hipervínculo | 14 |
| search engine | motor de búsqueda | 14 |
| to surf the web | navegar por internet | 14 |
| download | descargar | 14 |
| upload | subir | 14 |
| online | en línea | 14 |
| offline | fuera de línea | 14 |
| cloud | nube | 14 |
| email | correo electrónico | 14 |

(32 entradas)

## Página 15 — CASA Y HOGAR (bloque 1)

| Inglés | Español | Página |
|---|---|---|
| house | casa | 15 |
| apartment / flat | departamento / piso | 15 |
| building | edificio | 15 |
| floor | piso (nivel) | 15 |
| roof | techo | 15 |
| wall | pared | 15 |
| door | puerta | 15 |
| window | ventana | 15 |
| balcony | balcón | 15 |
| garden | jardín | 15 |
| yard | patio | 15 |
| garage | garaje | 15 |
| gate | portón / verja | 15 |
| stairs | escaleras | 15 |
| elevator / lift | ascensor | 15 |
| hallway / corridor | pasillo | 15 |
| entrance | entrada | 15 |
| chimney | chimenea | 15 |
| living room | sala de estar | 15 |
| bedroom | dormitorio / habitación | 15 |
| bathroom | baño | 15 |
| kitchen | cocina | 15 |
| dining room | comedor | 15 |
| laundry room | cuarto de lavado | 15 |
| guest room | habitación de invitados | 15 |
| office / study | oficina / estudio | 15 |
| attic | ático | 15 |
| basement | sótano | 15 |
| closet / wardrobe | armario / ropero | 15 |
| pantry | despensa | 15 |

(30 entradas)

## Página 16 — CASA Y HOGAR (bloque 2)

Nota: esta página tiene una fila de rótulo de columna "Inglés / Español" al inicio (no es una
entrada de vocabulario, se omite de la tabla). Esta es una de las páginas señaladas por la Fase 0
como afectada por marca de agua, y aquí SÍ se confirma corrupción real de texto (ver detalle en
"Review flags" al final del documento).

| Inglés | Español | Página |
|---|---|---|
| furniture | muebles | 16 |
| bed | cama | 16 |
| mattress | colchón | 16 |
| pillow | almohada | 16 |
| blanket | manta | 16 |
| sheet | sábana | 16 |
| sofa / couch | sofá | 16 |
| armchair | sillón | 16 |
| chair | silla | 16 |
| table | mesa | 16 |
| coffee table | mesa de centro | 16 |
| nightstand | mesita de noche | 16 |
| wardrobe / closet | armario / clóset | 16 |
| shelf / bookshelf | estante / librero | 16 |
| dresser | tocador / cómoda | 16 |
| desk | escritorio | 16 |
| mirror | espejo | 16 |
| drawer | cajón | 16 |
| stove / cooker | estufa / cocina | 16 |
| oven | horno | 16 |
| microwave | microondas | 16 |
| fridge / refrigerator | refrigerador / [REVIEW REQUIRED: la traducción se corta abruptamente en "refrigerador /"; el texto extraído no contiene la palabra que continúa tras la barra. Posible interferencia de la marca de agua de la página (página señalada por Fase 0 como afectada). No se ha inventado una continuación.] | 16 |
| freezer | congelador | 16 |
| sink | fregadero / [REVIEW REQUIRED: igual que la fila anterior, la traducción se corta en "fregadero /"; el fragmento de texto extraído inmediatamente después es ilegible ("l l t"), probablemente corrompido por la marca de agua. No se ha inventado una continuación.] | 16 |
| dishwasher | lavavajillas | 16 |
| toaster | tostadora | 16 |
| kettle | hervidor | 16 |
| blender | licuadora | 16 |
| pot | olla | 16 |
| pan | sartén | 16 |
| plate | plato | 16 |
| bowl | bol / tazón | 16 |
| glass | vaso | 16 |
| mug | taza | 16 |
| cup | taza | 16 |
| fork | tenedor | 16 |
| knife | cuchillo | 16 |
| spoon | cuchara | 16 |
| napkin / serviette | servilleta | 16 |
| cutting board | tabla de cortar | 16 |

(40 entradas)

## Página 17 — TIEMPO

| Inglés | Español | Página |
|---|---|---|
| Time | Tiempo | 17 |
| Hour | Hora | 17 |
| Minute | Minuto | 17 |
| Second | Segundo | 17 |
| Day | Día | 17 |
| Week | Semana | 17 |
| Month | Mes | 17 |
| Year | Año | 17 |
| Morning | Mañana | 17 |
| Afternoon | Tarde | 17 |
| Evening | Noche (al anochecer) | 17 |
| Night | Noche | 17 |
| Midnight | Medianoche | 17 |
| Noon | Mediodía | 17 |
| Sunrise | Amanecer | 17 |
| Sunset | Atardecer | 17 |
| Today | Hoy | 17 |
| Yesterday | Ayer | 17 |
| Tomorrow | Mañana | 17 |
| Calendar | Calendario | 17 |
| Watch | Reloj (de muñeca) | 17 |
| Clock | Reloj (de pared) | 17 |
| Schedule | Horario | 17 |
| Early | Temprano | 17 |
| Late | Tarde | 17 |
| Soon | Pronto | 17 |
| Now | Ahora | 17 |
| Always | Siempre | 17 |
| Sometimes | A veces | 17 |
| Never | Nunca | 17 |
| Before | Antes | 17 |
| After | Después | 17 |

(32 entradas)

## Página 18 — CLIMA

| Inglés | Español | Página |
|---|---|---|
| Weather | Clima | 18 |
| Temperature | Temperatura | 18 |
| Forecast | Pronóstico | 18 |
| Sunny | Soleado | 18 |
| Cloudy | Nublado | 18 |
| Overcast | Cubierto (nublado) | 18 |
| Rain | Lluvia | 18 |
| It's raining | Está lloviendo | 18 |
| Snow | Nieve | 18 |
| It's snowing | Está nevando | 18 |
| Wind | Viento | 18 |
| Windy | Ventoso | 18 |
| Storm | Tormenta | 18 |
| Thunder | Trueno | 18 |
| Lightning | Relámpago | 18 |
| Fog | Niebla | 18 |
| Foggy | Con niebla | 18 |
| Hail | Granizo | 18 |
| Humid | Húmedo | 18 |
| Dry | Seco | 18 |
| Hot | Caluroso | 18 |
| Warm | Cálido | 18 |
| Cool | Fresco | 18 |
| Cold | Frío | 18 |
| Freezing | Helado | 18 |
| Degrees | Grados | 18 |
| Clear | Despejado | 18 |
| Drizzle | Llovizna | 18 |
| Climate | Clima (general) | 18 |
| Heatwave | Ola de calor | 18 |
| Frost | Escarcha | 18 |
| Breeze | Brisa | 18 |
| Shower | Chubasco | 18 |

(33 entradas)

## Página 19 — SENTIMIENTOS

Nota: entre "Hurt" y "Guilty" aparece en el texto extraído un fragmento ilegible/garbled
`( i l t )` que no corresponde a ninguna entrada de vocabulario reconocible. No es uno de los
casos señalados por Fase 0 (esa lista solo mencionaba p. 4, 6, 16, 37), pero se documenta aquí
como anomalía adicional encontrada durante esta extracción — ver "Review flags".

| Inglés | Español | Página |
|---|---|---|
| Happy | Feliz | 19 |
| Sad | Triste | 19 |
| Angry | Enojado / Furioso | 19 |
| Excited | Emocionado | 19 |
| Nervous | Nervioso | 19 |
| Scared / Afraid | Asustado | 19 |
| Calm | Tranquilo | 19 |
| Tired | Cansado | 19 |
| Sleepy | Somnoliento | 19 |
| Bored | Aburrido | 19 |
| Confused | Confundido | 19 |
| Frustrated | Frustrado | 19 |
| Surprised | Sorprendido | 19 |
| Embarrassed | Avergonzado | 19 |
| Lonely | Solo / Solitario | 19 |
| Shy | Tímido | 19 |
| Proud | Orgulloso | 19 |
| Grateful | Agradecido | 19 |
| Hopeful | Esperanzado | 19 |
| Anxious | Ansioso | 19 |
| In love | Enamorado | 19 |
| Jealous | Celoso | 19 |
| Worried | Preocupado | 19 |
| Relieved | Aliviado | 19 |
| Hurt | Herido | 19 |
| Guilty | Culpable | 19 |
| Ashamed | Avergonzado (culpa) | 19 |
| Envious | Envidioso | 19 |
| Moody | De humor cambiante | 19 |
| Curious | Curioso | 19 |
| Confident | Seguro de sí mismo | 19 |
| Content | Satisfecho | 19 |
| Peaceful | En paz | 19 |
| Overwhelmed | Abrumado | 19 |
| Stressed | Estresado | 19 |
| Amazed | Asombrado | 19 |
| Shocked | Impactado | 19 |
| Nostalgic | Nostálgico | 19 |
| Inspired | Inspirado | 19 |

(39 entradas; no incluye el fragmento ilegible `( i l t )` mencionado arriba, que no es una entrada)

## Página 20 — DEPORTES

| Inglés | Español | Página |
|---|---|---|
| Sport | Deporte | 20 |
| Team | Equipo | 20 |
| Player | Jugador | 20 |
| Match / Game | Partido / Juego | 20 |
| Score | Puntuación / Marcador | 20 |
| Goal | Gol | 20 |
| Coach | Entrenador | 20 |
| Referee | Árbitro | 20 |
| Stadium | Estadio | 20 |
| Ball | Pelota / Balón | 20 |
| Win | Ganar | 20 |
| Lose | Perder | 20 |
| Draw / Tie | Empate | 20 |
| Championship | Campeonato | 20 |
| League | Liga | 20 |
| Practice / Training | Entrenamiento | 20 |
| Competition | Competencia | 20 |
| Race | Carrera | 20 |
| Athlete | Atleta | 20 |
| Medal | Medalla | 20 |
| Trophy | Trofeo | 20 |
| Olympic Games | Juegos Olímpicos | 20 |
| Soccer / Football | Fútbol | 20 |
| Basketball | Baloncesto | 20 |
| Tennis | Tenis | 20 |
| Baseball | Béisbol | 20 |
| Volleyball | Voleibol | 20 |
| Swimming | Natación | 20 |
| Running | Correr / Atletismo | 20 |
| Cycling | Ciclismo | 20 |
| Golf | Golf | 20 |
| Skiing | Esquí | 20 |
| Surfing | Surf | 20 |
| Ice skating | Patinaje sobre hielo | 20 |
| Martial arts | Artes marciales | 20 |
| Boxing | Boxeo | 20 |
| Climbing | Escalada | 20 |
| Horse riding | Equitación | 20 |
| Gymnastics | Gimnasia | 20 |
| Table tennis | Tenis de mesa | 20 |
| Badminton | Bádminton | 20 |
| Wrestling | Lucha libre | 20 |
| Yoga | Yoga | 20 |

(43 entradas)

## Página 21 — OCIO

Nota: dentro de esta página aparece una fila de rótulo de columna "Inglés / Español" (no es
entrada de vocabulario, se omite de la tabla).

| Inglés | Español | Página |
|---|---|---|
| Leisure | Ocio | 21 |
| Hobby | Pasatiempo | 21 |
| Entertainment | Entretenimiento | 21 |
| Movie / Film | Película | 21 |
| Cinema | Cine | 21 |
| Series / TV show | Serie / Programa TV | 21 |
| Music | Música | 21 |
| Song | Canción | 21 |
| Concert | Concierto | 21 |
| Dance | Bailar | 21 |
| Sing | Cantar | 21 |
| Read | Leer | 21 |
| Painting | Pintura | 21 |
| Drawing | Dibujo | 21 |
| Photography | Fotografía | 21 |
| Video games | Videojuegos | 21 |
| Board games | Juegos de mesa | 21 |
| Puzzle | Rompecabezas | 21 |
| Gardening | Jardinería | 21 |
| Cooking | Cocinar | 21 |
| Baking | Repostería | 21 |
| Knitting | Tejer | 21 |
| Sewing | Coser | 21 |
| Crafting | Manualidades | 21 |
| Hiking | Senderismo | 21 |
| Camping | Acampar | 21 |
| Fishing | Pescar | 21 |
| Traveling | Viajar | 21 |
| Going out | Salir (socialmente) | 21 |
| Shopping | Ir de compras | 21 |
| Watching TV | Ver la televisión | 21 |
| Playing an instrument | Tocar un instrumento | 21 |
| Piano | Piano | 21 |
| Guitar | Guitarra | 21 |
| Drums | Batería | 21 |
| Relaxing | Relajarse | 21 |
| Collecting | Coleccionar | 21 |
| Chess | Ajedrez | 21 |
| Journaling | Escribir un diario | 21 |
| Volunteering | Voluntariado | 21 |
| Socializing | Socializar | 21 |
| Meditation | Meditación | 21 |

(42 entradas)

## Página 22 — CUERPO

| Inglés | Español | Página |
|---|---|---|
| Body | Cuerpo | 22 |
| Head | Cabeza | 22 |
| Face | Cara | 22 |
| Eye | Ojo | 22 |
| Ear | Oreja | 22 |
| Nose | Nariz | 22 |
| Mouth | Boca | 22 |
| Teeth | Dientes | 22 |
| Tongue | Lengua | 22 |
| Neck | Cuello | 22 |
| Shoulder | Hombro | 22 |
| Arm | Brazo | 22 |
| Elbow | Codo | 22 |
| Hand | Mano | 22 |
| Finger | Dedo | 22 |
| Chest | Pecho | 22 |
| Back | Espalda | 22 |
| Stomach | Estómago | 22 |
| Leg | Pierna | 22 |
| Knee | Rodilla | 22 |
| Foot | Pie | 22 |
| Toe | Dedo del pie | 22 |
| Skin | Piel | 22 |
| Hair | Cabello / Pelo | 22 |
| Brain | Cerebro | 22 |
| Heart | Corazón | 22 |
| Lungs | Pulmones | 22 |
| Liver | Hígado | 22 |
| Bones | Huesos | 22 |
| Muscles | Músculos | 22 |
| Blood | Sangre | 22 |
| Nerve | Nervio | 22 |
| Nail | Uña | 22 |
| Spine | Columna vertebral | 22 |
| Waist | Cintura | 22 |
| Hip | Cadera | 22 |
| Ankle | Tobillo | 22 |
| Wrist | Muñeca | 22 |
| Throat | Garganta | 22 |
| Palm | Palma | 22 |
| Heel | Talón | 22 |
| Eyelid | Párpado | 22 |
| Eyebrow | Ceja | 22 |
| Eyelash | Pestaña | 22 |

(44 entradas)

## Página 23 — RUTINA Y VIDA DIARIA

| Inglés | Español | Página |
|---|---|---|
| routine | rutina | 23 |
| schedule | horario | 23 |
| task | tarea | 23 |
| to wake up | despertarse | 23 |
| to get up | levantarse | 23 |
| to get dressed | vestirse | 23 |
| to have breakfast | desayunar | 23 |
| appointment | cita | 23 |
| to run errands | hacer recados | 23 |
| to clean | limpiar | 23 |
| chores | tareas domésticas | 23 |
| laundry | lavandería/colada | 23 |
| to cook | cocinar | 23 |
| to go grocery shopping | hacer la compra | 23 |
| meeting | reunión | 23 |
| lunch break | pausa para comer | 23 |
| to rest | descansar | 23 |
| to study | estudiar | 23 |
| habit | hábito | 23 |
| daily routine | rutina diaria | 23 |
| to go to bed | irse a dormir | 23 |
| to tidy up | ordenar | 23 |
| to commute | desplazarse al trabajo | 23 |

(23 entradas)

## Página 24 — COMPRAS Y CONSUMO

| Inglés | Español | Página |
|---|---|---|
| size | talla | 24 |
| fitting room | probador | 24 |
| receipt | recibo | 24 |
| refund | reembolso | 24 |
| discount | descuento | 24 |
| sale | rebajas | 24 |
| brand | marca | 24 |
| price tag | etiqueta del precio | 24 |
| shopping cart | carrito | 24 |
| aisle | pasillo | 24 |
| cashier | cajero/a | 24 |
| customer | cliente | 24 |
| to try on | probarse | 24 |
| to return | devolver | 24 |
| warranty | garantía | 24 |
| delivery | entrega | 24 |
| shipping | envío | 24 |
| online shopping | compras online | 24 |
| product review | reseña | 24 |
| seller | vendedor | 24 |
| stock | inventario | 24 |
| bargain | ganga | 24 |
| checkout | caja (pagar) | 24 |

(23 entradas)

## Página 25 — TRANSPORTE Y MOVILIDAD

| Inglés | Español | Página |
|---|---|---|
| ticket | billete | 25 |
| platform | andén | 25 |
| timetable | horario | 25 |
| traffic jam | atasco | 25 |
| driver's license | carnet de conducir | 25 |
| seatbelt | cinturón de seguridad | 25 |
| lane | carril | 25 |
| fuel | combustible | 25 |
| subway/metro | metro | 25 |
| bus stop | parada de autobús | 25 |
| car rental | alquiler de coches | 25 |
| route | ruta | 25 |
| highway/motorway | autopista | 25 |
| speed limit | límite de velocidad | 25 |
| roundabout | rotonda | 25 |
| parking lot | aparcamiento | 25 |
| to commute | desplazarse | 25 |
| helmet | casco | 25 |
| luggage | equipaje | 25 |
| departure | salida | 25 |
| arrival | llegada | 25 |
| delay | retraso | 25 |
| taxi rank | parada de taxis | 25 |

(23 entradas)

## Página 26 — SALUD EMOCIONAL Y BIENESTAR

| Inglés | Español | Página |
|---|---|---|
| mood | estado de ánimo | 26 |
| stress | estrés | 26 |
| motivation | motivación | 26 |
| mental health | salud mental | 26 |
| anxiety | ansiedad | 26 |
| depression | depresión | 26 |
| confidence | confianza | 26 |
| self-esteem | autoestima | 26 |
| to relax | relajarse | 26 |
| to breathe | respirar | 26 |
| therapy | terapia | 26 |
| counselor | consejero | 26 |
| to meditate | meditar | 26 |
| mindfulness | atención plena | 26 |
| burnout | agotamiento | 26 |
| to express feelings | expresar sentimientos | 26 |
| relationship | relación | 26 |
| empathy | empatía | 26 |
| resilience | resiliencia | 26 |
| support | apoyo | 26 |

(20 entradas)

## Página 27 — CULTURA Y SOCIEDAD

| Inglés | Español | Página |
|---|---|---|
| tradition | tradición | 27 |
| custom | costumbre | 27 |
| festival | festival | 27 |
| heritage | patrimonio | 27 |
| media | medios de comunicación | 27 |
| news | noticias | 27 |
| documentary | documental | 27 |
| literature | literatura | 27 |
| novel | novela | 27 |
| actor | actor/actriz | 27 |
| theatre | teatro | 27 |
| audience | público | 27 |
| culture | cultura | 27 |
| myth | mito | 27 |
| belief | creencia | 27 |
| museum | museo | 27 |
| exhibition | exposición | 27 |
| to celebrate | celebrar | 27 |
| community | comunidad | 27 |
| society | sociedad | 27 |

(20 entradas)

## Página 28 — MEDIO AMBIENTE

| Inglés | Español | Página |
|---|---|---|
| pollution | contaminación | 28 |
| recycling | reciclaje | 28 |
| climate change | cambio climático | 28 |
| global warming | calentamiento global | 28 |
| renewable energy | energía renovable | 28 |
| solar panels | paneles solares | 28 |
| drought | sequía | 28 |
| flood | inundación | 28 |
| waste | residuos | 28 |
| deforestation | deforestación | 28 |
| wildlife | vida salvaje | 28 |
| ecosystem | ecosistema | 28 |
| carbon footprint | huella de carbono | 28 |
| greenhouse gases | gases de efecto invernadero | 28 |
| compost | compost | 28 |
| biodiversity | biodiversidad | 28 |
| to protect | proteger | 28 |
| to recycle | reciclar | 28 |
| to reuse | reutilizar | 28 |
| to reduce | reducir | 28 |

(20 entradas)

## Página 29 — CIENCIA Y ESPACIO

| Inglés | Español | Página |
|---|---|---|
| experiment | experimento | 29 |
| discovery | descubrimiento | 29 |
| researcher | investigador | 29 |
| lab | laboratorio | 29 |
| microscope | microscopio | 29 |
| theory | teoría | 29 |
| data | datos | 29 |
| evidence | evidencia | 29 |
| planet | planeta | 29 |
| galaxy | galaxia | 29 |
| universe | universo | 29 |
| gravity | gravedad | 29 |
| telescope | telescopio | 29 |
| astronaut | astronauta | 29 |
| spacecraft | nave espacial | 29 |
| orbit | órbita | 29 |
| atom | átomo | 29 |
| molecule | molécula | 29 |
| invention | invento | 29 |
| innovation | innovación | 29 |

(20 entradas)

## Página 30 — POLÍTICA Y CIUDADANÍA

| Inglés | Español | Página |
|---|---|---|
| government | gobierno | 30 |
| prime minister | primer ministro | 30 |
| president | presidente | 30 |
| law | ley | 30 |
| rights | derechos | 30 |
| freedom | libertad | 30 |
| citizen | ciudadano | 30 |
| election | elección | 30 |
| candidate | candidato | 30 |
| parliament | parlamento | 30 |
| minister | ministro | 30 |
| vote | voto | 30 |
| democracy | democracia | 30 |
| debate | debate | 30 |
| campaign | campaña | 30 |
| constitution | constitución | 30 |
| justice | justicia | 30 |
| court | tribunal | 30 |
| public services | servicios públicos | 30 |
| taxes | impuestos | 30 |

(20 entradas)

## Página 31 — ECONOMÍA Y FINANZAS

| Inglés | Español | Página |
|---|---|---|
| savings | ahorros | 31 |
| expenses | gastos | 31 |
| income | ingresos | 31 |
| budget | presupuesto | 31 |
| tax | impuesto | 31 |
| bill | factura | 31 |
| investment | inversión | 31 |
| loan | préstamo | 31 |
| mortgage | hipoteca | 31 |
| interest rate | tipo de interés | 31 |
| salary | salario | 31 |
| debt | deuda | 31 |
| credit card | tarjeta de crédito | 31 |
| bank account | cuenta bancaria | 31 |
| withdrawal | retirada de dinero | 31 |
| deposit | depósito | 31 |
| receipt | recibo | 31 |
| financial advisor | asesor financiero | 31 |
| economy | economía | 31 |
| cost of living | costo de vida | 31 |

(20 entradas)

## Página 32 — RELACIONES HUMANAS

| Inglés | Español | Página |
|---|---|---|
| friendship | amistad | 32 |
| partner | pareja | 32 |
| relative | pariente | 32 |
| colleague | compañero | 32 |
| neighbour | vecino | 32 |
| trust | confianza | 32 |
| support | apoyo | 32 |
| honesty | honestidad | 32 |
| argument | discusión | 32 |
| agreement | acuerdo | 32 |
| to apologize | disculparse | 32 |
| to get along | llevarse bien | 32 |
| boundaries | límites | 32 |
| respect | respeto | 32 |
| to forgive | perdonar | 32 |
| conflict | conflicto | 32 |
| connection | conexión | 32 |
| breakup | ruptura | 32 |
| communication | comunicación | 32 |
| affection | afecto | 32 |

(20 entradas)

## Página 33 — ARTE Y CREATIVIDAD

| Inglés | Español | Página |
|---|---|---|
| painting | pintura | 33 |
| sculpture | escultura | 33 |
| exhibition | exposición | 33 |
| gallery | galería | 33 |
| drawing | dibujo | 33 |
| sketch | boceto | 33 |
| masterpiece | obra maestra | 33 |
| creativity | creatividad | 33 |
| photographer | fotógrafo | 33 |
| design | diseño | 33 |
| architecture | arquitectura | 33 |
| stage | escenario | 33 |
| audience | audiencia | 33 |
| actor | actor | 33 |
| actress | actriz | 33 |
| performance | actuación | 33 |
| palette | paleta | 33 |
| canvas | lienzo | 33 |
| brush | pincel | 33 |
| composition | composición | 33 |

(20 entradas)

## Página 34 — INTERNET

| Inglés | Español | Página |
|---|---|---|
| cybersecurity | ciberseguridad | 34 |
| password | contraseña | 34 |
| username | nombre de usuario | 34 |
| social media | redes sociales | 34 |
| post | publicación | 34 |
| follower | seguidor | 34 |
| algorithm | algoritmo | 34 |
| artificial intelligence | inteligencia artificial | 34 |
| chatbot | chatbot | 34 |
| upload | subir | 34 |
| download | descargar | 34 |
| privacy | privacidad | 34 |
| account | cuenta | 34 |
| email | correo electrónico | 34 |
| spam | correo basura | 34 |
| malware | malware | 34 |
| website | sitio web | 34 |
| browser | navegador | 34 |
| link | enlace | 34 |
| screen time | tiempo de pantalla | 34 |

(20 entradas)

## Página 35 — EMERGENCIAS

| Inglés | Español | Página |
|---|---|---|
| emergency | emergencia | 35 |
| ambulance | ambulancia | 35 |
| accident | accidente | 35 |
| injury | lesión | 35 |
| rescue | rescate | 35 |
| fire | fuego | 35 |
| smoke | humo | 35 |
| fire extinguisher | extintor | 35 |
| police | policía | 35 |
| danger | peligro | 35 |
| warning | advertencia | 35 |
| evacuation | evacuación | 35 |
| first aid | primeros auxilios | 35 |
| heartbeat | latido | 35 |
| paramedic | paramédico | 35 |
| wound | herida | 35 |
| bruise | moretón | 35 |
| collapse | desmayo | 35 |
| emergency exit | salida de emergencia | 35 |
| siren | sirena | 35 |

(20 entradas)

## Página 36 — NATURALEZA

| Inglés | Español | Página |
|---|---|---|
| hiking | senderismo | 36 |
| camping | acampada | 36 |
| trail | sendero | 36 |
| path | camino | 36 |
| compass | brújula | 36 |
| map | mapa | 36 |
| forest | bosque | 36 |
| mountain | montaña | 36 |
| valley | valle | 36 |
| river | río | 36 |
| lake | lago | 36 |
| waterfall | cascada | 36 |
| cliff | acantilado | 36 |
| cave | cueva | 36 |
| wildlife | fauna | 36 |
| plant | planta | 36 |
| tree | árbol | 36 |
| grass | hierba | 36 |
| rock | roca | 36 |
| landscape | paisaje | 36 |
| nature reserve | reserva natural | 36 |
| viewpoint | mirador | 36 |
| tent | tienda de campaña | 36 |
| sleeping bag | saco de dormir | 36 |
| campfire | fogata | 36 |
| flashlight | linterna | 36 |
| binoculars | prismáticos | 36 |
| to hike | hacer senderismo | 36 |
| to climb | escalar | 36 |
| to explore | explorar | 36 |
| to observe | observar | 36 |

(31 entradas)

## Página 37 — SERVICIOS PÚBLICOS

| Inglés | Español | Página |
|---|---|---|
| town hall | ayuntamiento | 37 |
| electricity | electricidad | 37 |
| gas supply | suministro de gas | 37 |
| health service | servicio sanitario | 37 |
| public transport | transporte público | 37 |
| permit | permiso | 37 |
| application | solicitud | 37 |
| water bill | factura del agua | 37 |
| garbage collection | recogida de basura | 37 |
| customer service | atención al cliente | 37 |
| social services | servicios sociales | 37 |
| library | biblioteca pública | 37 |
| emergency services | servicios de emergencia | 37 |
| tax office | oficina de impuestos | 37 |
| public worker | funcionario | 37 |
| sewage system | alcantarillado | 37 |
| street lighting | alumbrado público | 37 |
| maintenance | mantenimiento | 37 |
| public park | parque público | 37 |
| civil registry | registro civil | 37 |

(20 entradas)

## Página 38 — COMPARAR IMÁGENES (expresiones y verbos útiles)

Nota: la página organiza el contenido en dos sub-bloques con sus propios rótulos de categoría
("Expresiones útiles" y "Verbos útiles" en el original) — esos rótulos no son entradas de
vocabulario y se omiten de la tabla, quedan reflejados en el título de esta sección.

| Inglés | Español | Página |
|---|---|---|
| In the first image | En la primera imagen | 38 |
| In the second image | En la segunda imagen | 38 |
| Both images show | Ambas imágenes muestran | 38 |
| In both pictures | En ambas fotos | 38 |
| In contrast | En contraste | 38 |
| However | Sin embargo | 38 |
| On the one hand / On the other hand | Por un lado / Por otro lado | 38 |
| While | Mientras que | 38 |
| Unlike | A diferencia de | 38 |
| Similar to | Similar a | 38 |
| Different from | Diferente de | 38 |
| Show | Mostrar | 38 |
| Depict | Representar | 38 |
| Compare | Comparar | 38 |
| Contrast | Contrastar | 38 |
| Look like | Parecer | 38 |
| Focus on | Centrarse en | 38 |
| Represent | Representar | 38 |
| Appear | Aparecer | 38 |
| Seem | Parecer | 38 |

(20 entradas; nótese que "Depict" y "Represent" comparten la misma traducción "Representar", y
que "Look like" y "Seem" comparten "Parecer" — así aparece en el documento fuente, no es un
error de esta transcripción)

## Página 39 — COMPARAR IMÁGENES (adjetivos comparativos y ubicaciones)

Nota: la página organiza el contenido en dos sub-bloques con sus propios rótulos de categoría
("Adjetivos comparativos" y "Ubicaciones en la imagen" en el original) — esos rótulos no son
entradas de vocabulario y se omiten de la tabla, quedan reflejados en el título de esta sección.

| Inglés | Español | Página |
|---|---|---|
| Bigger | Más grande | 39 |
| Smaller | Más pequeño | 39 |
| Brighter | Más brillante | 39 |
| Darker | Más oscuro | 39 |
| More modern | Más moderno | 39 |
| Older | Más antiguo | 39 |
| More crowded | Más concurrido | 39 |
| Quieter | Más tranquilo | 39 |
| Cleaner | Más limpio | 39 |
| More colorful | Más colorido | 39 |
| More natural | Más natural | 39 |
| In the background | En el fondo | 39 |
| In the foreground | En primer plano | 39 |
| In the top right corner | En la esquina superior derecha | 39 |
| In the bottom left corner | En la esquina inferior izquierda | 39 |
| In the middle | En el centro | 39 |
| On the left / On the right | A la izquierda / A la derecha | 39 |

(17 entradas)

---

## Recuento total por página

| Página | Tema | Entradas |
|---|---|---|
| 4 | SALUD (básico) | 30 |
| 5 | SALUD (ampliado) | 40 |
| 6 | SALUD (adicional) | 28 |
| 7 | VIAJES Y VACACIONES | 42 |
| 8 | COMIDAS (1) | 32 |
| 9 | COMIDAS (2) | 34 |
| 10 | COCINA | 20 |
| 11 | MATERIAL ESCOLAR | 19 |
| 12 | TRABAJO (1) | 26 |
| 13 | TRABAJO (2) | 26 |
| 14 | TECNOLOGÍA | 32 |
| 15 | CASA Y HOGAR (1) | 30 |
| 16 | CASA Y HOGAR (2) | 40 |
| 17 | TIEMPO | 32 |
| 18 | CLIMA | 33 |
| 19 | SENTIMIENTOS | 39 |
| 20 | DEPORTES | 43 |
| 21 | OCIO | 42 |
| 22 | CUERPO | 44 |
| 23 | RUTINA Y VIDA DIARIA | 23 |
| 24 | COMPRAS Y CONSUMO | 23 |
| 25 | TRANSPORTE Y MOVILIDAD | 23 |
| 26 | SALUD EMOCIONAL Y BIENESTAR | 20 |
| 27 | CULTURA Y SOCIEDAD | 20 |
| 28 | MEDIO AMBIENTE | 20 |
| 29 | CIENCIA Y ESPACIO | 20 |
| 30 | POLÍTICA Y CIUDADANÍA | 20 |
| 31 | ECONOMÍA Y FINANZAS | 20 |
| 32 | RELACIONES HUMANAS | 20 |
| 33 | ARTE Y CREATIVIDAD | 20 |
| 34 | INTERNET | 20 |
| 35 | EMERGENCIAS | 20 |
| 36 | NATURALEZA | 31 |
| 37 | SERVICIOS PÚBLICOS | 20 |
| 38 | COMPARAR IMÁGENES (1) | 20 |
| 39 | COMPARAR IMÁGENES (2) | 17 |
| **TOTAL** | | **989** |

---

## Review flags

Total de casos marcados `[REVIEW REQUIRED]` o anomalías documentadas: **3**

1. **Página 16, entrada "fridge / refrigerator"**: la traducción extraída es "refrigerador /" y
   se corta ahí — falta la palabra que debería continuar tras la barra "/". El texto no está
   disponible en la capa de texto del PDF en ese punto; no se ha inventado ninguna continuación.
   Posible causa: interferencia de la marca de agua de la página (esta página fue señalada por la
   Fase 0 como afectada por este problema).

2. **Página 16, entrada "sink"**: la traducción extraída es "fregadero /" y el fragmento de texto
   inmediatamente posterior es ilegible ("l l t"), sin poder determinarse la palabra completa de
   la traducción. Misma causa probable que el caso anterior (marca de agua).

3. **Página 19 (SENTIMIENTOS), entre "Hurt/Herido" y "Guilty/Culpable"**: aparece en el texto
   extraído un fragmento garbled `( i l t )` que no es una entrada de vocabulario reconocible ni
   se corresponde con ningún término esperado en esa posición. Se documenta como anomalía de
   extracción, no se ha traducido ni se ha asignado a ninguna entrada — simplemente se omite de
   la tabla y se deja constancia aquí. Esta página no estaba en la lista de páginas con problemas
   de marca de agua señaladas por la Fase 0 (4, 6, 16, 37), por lo que se reporta como hallazgo
   adicional de esta extracción completa.

Todas las demás páginas señaladas por la Fase 0 como "con columnas descuadradas por marca de
agua" (4, 6, 37) resultaron, tras verificación cruzada entre los modos `-raw`, `-table` y
`-layout` de `pdftotext`, tener su contenido íntegramente recuperable sin ambigüedad — el
desorden reportado era un artefacto de la disposición visual de columnas y saltos de línea
internos de celda, no una pérdida real de texto.
