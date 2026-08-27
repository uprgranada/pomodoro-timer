@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.app.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class PracticeEntry(val label: String, val route: String?, val description: String)

private val practiceEntries = listOf(
    PracticeEntry("Grammar", "grammar_list", "Los ~30 temas de gramática por nivel, con microejercicios"),
    PracticeEntry("Vocabulary", "vocabulary_list", "Flashcards con repetición espaciada por categoría"),
    PracticeEntry("Speaking", "speaking_list", "Speaking Coach: preparación, grabación, reproducción y autoevaluación"),
    PracticeEntry("Listening", "listening_list", "Estructura lista — sin banco de audio propio todavía (ver ANALYSIS.md)"),
    PracticeEntry("Reading", "reading_list", "5 partes, modos Practice/Timed/Exam"),
    PracticeEntry("Writing", "writing_list", "Editor con contador de palabras, autoguardado e historial"),
    PracticeEntry("Full Mock Exam", "mock_exam", "Simulacro completo con todo el contenido real disponible")
)

@Composable
fun PracticeHubScreen(onNavigate: (String) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Practice") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(practiceEntries) { entry ->
                Text(
                    text = entry.label,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = entry.route != null) { entry.route?.let(onNavigate) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
                Text(
                    text = entry.description,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}
