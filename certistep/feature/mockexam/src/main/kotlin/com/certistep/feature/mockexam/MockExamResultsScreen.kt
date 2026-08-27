@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.mockexam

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
import com.certistep.core.database.entity.ExamSimulationEntity

@Composable
fun MockExamResultsScreen(result: ExamSimulationEntity?, onFinish: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Resultados") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Training score — no es la puntuación oficial de British Council",
                style = MaterialTheme.typography.titleMedium
            )

            if (result == null) {
                Text("No se pudo calcular el resultado.")
            } else {
                ResultRow("Core", result.coreCorrect, result.coreTotal)
                ResultRow("Reading", result.readingCorrect, result.readingTotal)
                Text("Writing: ${result.writingCompleted} respuestas completadas")
                Text("Speaking: ${result.speakingCompleted} respuestas grabadas")

                Text("Áreas a mejorar", style = MaterialTheme.typography.titleMedium)
                val weakAreas = buildList {
                    if (result.coreTotal > 0 && result.coreCorrect * 100 / result.coreTotal < 70) add("Core (Grammar & Vocabulary)")
                    if (result.readingTotal > 0 && result.readingCorrect * 100 / result.readingTotal < 70) add("Reading")
                    if (result.writingCompleted == 0) add("Writing")
                    if (result.speakingCompleted == 0) add("Speaking")
                }
                if (weakAreas.isEmpty()) {
                    Text("¡Buen resultado general en todas las áreas practicadas!")
                } else {
                    weakAreas.forEach { Text("• $it") }
                }
            }

            Button(onClick = onFinish, modifier = Modifier.fillMaxWidth()) { Text("CONTINUE") }
        }
    }
}

@Composable
private fun ResultRow(label: String, correct: Int, total: Int) {
    val percent = if (total == 0) 0 else (correct * 100) / total
    Text(text = "$label: $correct / $total ($percent%)", style = MaterialTheme.typography.bodyLarge)
}
