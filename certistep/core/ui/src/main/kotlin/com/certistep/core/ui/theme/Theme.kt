package com.certistep.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Esquema de color derivado del kit de marca (Navy/Blue/Teal/Light). Sin `dynamicColor`
// deliberadamente: la marca define una paleta propia que no debe diluirse con Material You.
private val LightColors = lightColorScheme(
    primary = CertiStepBlue,
    onPrimary = Color.White,
    secondary = CertiStepTeal,
    tertiary = CertiStepOrange,
    background = CertiStepLight,
    surface = Color.White,
    onBackground = CertiStepNavy,
    onSurface = CertiStepNavy,
    error = CertistepError
)

private val DarkColors = darkColorScheme(
    primary = CertiStepBlue,
    secondary = CertiStepTeal,
    tertiary = CertiStepOrange,
    background = CertiStepNavy,
    surface = Color(0xFF16283D),
    error = CertistepError
)

@Composable
fun CertistepTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CertistepTypography,
        content = content
    )
}
