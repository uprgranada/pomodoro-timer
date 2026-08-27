package com.certistep.core.ui.theme

import androidx.compose.ui.graphics.Color

// Paleta de marca CERTISTEP (aportada por el usuario en CERTISTEP_brand_assets/brand_colors.json
// y CertiStepColors.kt, 2026-08-26). Ver docs/brand/ para los assets originales.
val CertiStepNavy = Color(0xFF0D1B2A)
val CertiStepBlue = Color(0xFF1565FF)
val CertiStepTeal = Color(0xFF00C2B2)
val CertiStepGreen = Color(0xFF22C55E)
val CertiStepYellow = Color(0xFFFFC107)
val CertiStepOrange = Color(0xFFFF6D00)
val CertiStepLight = Color(0xFFF1F5F9)

/** Colores por skill (regla 5: 5 tarjetas de progreso), tal como define el kit de marca. */
val SpeakingColor = CertiStepBlue
val ListeningColor = CertiStepTeal
val ReadingColor = CertiStepGreen
val WritingColor = Color(0xFFFF9800)
val CoreColor = Color(0xFF8B5CF6)

/** Colores por nivel CEFR (regla 6/50), tal como define el kit de marca. */
val LevelA1 = CertiStepBlue
val LevelA2 = CertiStepTeal
val LevelB1 = CertiStepGreen
val LevelB2 = CertiStepYellow
val LevelC1 = CertiStepOrange

val CertistepError = Color(0xFFB3261E)
val CertistepSuccess = CertiStepGreen
