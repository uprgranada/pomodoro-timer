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

private data class ProgressEntry(val label: String, val route: String, val description: String)

private val progressEntries = listOf(
    ProgressEntry("My Mistakes", "mistakes", "Repasa las preguntas que has fallado"),
    ProgressEntry("Statistics", "statistics", "Racha, aciertos, dominio por skill y errores por categoría"),
    ProgressEntry("Study Plan", "study_plan", "Calendario de estudio basado en la Complete APTIS Guide")
)

@Composable
fun ProgressHubScreen(onNavigate: (String) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Progress") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(progressEntries) { entry ->
                Text(
                    text = entry.label,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigate(entry.route) }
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
