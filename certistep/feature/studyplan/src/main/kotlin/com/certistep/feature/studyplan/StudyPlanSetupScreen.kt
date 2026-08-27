@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.studyplan

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.certistep.core.model.CefrLevel

@Composable
fun StudyPlanSetupScreen(onCreatePlan: (CefrLevel, CefrLevel, Int, Int) -> Unit) {
    var currentLevel by remember { mutableStateOf(CefrLevel.A2) }
    var targetLevel by remember { mutableStateOf(CefrLevel.B1) }
    var daysUntilExamText by remember { mutableStateOf("24") }
    var dailyMinutes by remember { mutableIntStateOf(30) }

    Scaffold(topBar = { TopAppBar(title = { Text("Study Plan") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Nivel actual", style = MaterialTheme.typography.titleMedium)
            LevelRow(selected = currentLevel, onSelect = { currentLevel = it })

            Text("Nivel objetivo", style = MaterialTheme.typography.titleMedium)
            LevelRow(selected = targetLevel, onSelect = { targetLevel = it })

            OutlinedTextField(
                value = daysUntilExamText,
                onValueChange = { daysUntilExamText = it.filter { c -> c.isDigit() } },
                label = { Text("Días hasta el examen") },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Minutos disponibles al día: $dailyMinutes", style = MaterialTheme.typography.bodyMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(15, 30, 45, 60, 90).forEach { minutes ->
                    FilterChip(
                        selected = dailyMinutes == minutes,
                        onClick = { dailyMinutes = minutes },
                        label = { Text("$minutes") }
                    )
                }
            }

            Button(
                onClick = {
                    val days = daysUntilExamText.toIntOrNull() ?: 24
                    onCreatePlan(currentLevel, targetLevel, days.coerceAtLeast(1), dailyMinutes)
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("GENERAR PLAN") }
        }
    }
}

@Composable
private fun LevelRow(selected: CefrLevel, onSelect: (CefrLevel) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CefrLevel.entries.forEach { level ->
            FilterChip(selected = selected == level, onClick = { onSelect(level) }, label = { Text(level.name) })
        }
    }
}
