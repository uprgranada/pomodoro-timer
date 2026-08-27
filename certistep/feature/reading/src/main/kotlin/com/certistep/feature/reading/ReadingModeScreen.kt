@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.reading

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.certistep.core.model.PracticeMode

@Composable
fun ReadingModeScreen(onModeSelected: (PracticeMode) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Elige el modo") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ModeOption(
                title = "PRACTICE",
                description = "Sin presión de tiempo, ideal para aprender.",
                onClick = { onModeSelected(PracticeMode.PRACTICE) }
            )
            ModeOption(
                title = "TIMED",
                description = "Con un cronómetro visible, a título informativo.",
                onClick = { onModeSelected(PracticeMode.TIMED) }
            )
            ModeOption(
                title = "EXAM MODE",
                description = "Simulación: el ejercicio se cierra al agotarse el tiempo.",
                onClick = { onModeSelected(PracticeMode.EXAM) }
            )
        }
    }
}

@Composable
private fun ModeOption(title: String, description: String, onClick: () -> Unit) {
    Column {
        Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) { Text(title) }
        Text(text = description, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 4.dp))
    }
}
