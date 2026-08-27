@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.statistics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.model.SkillType
import com.certistep.core.ui.theme.brandStyle
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class StatisticsViewModel @Inject constructor(repository: StatisticsRepository) : ViewModel() {
    val uiState: StateFlow<StatisticsUiState> = repository.observeState()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatisticsUiState())
}

@Composable
fun StatisticsRoute(viewModel: StatisticsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()
    StatisticsScreen(state)
}

@Composable
fun StatisticsScreen(state: StatisticsUiState) {
    Scaffold(topBar = { TopAppBar(title = { Text("Statistics") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { SummaryCard(state) }
            item { SkillMasterySection(state) }
            item { MistakesByCategorySection(state) }
        }
    }
}

@Composable
private fun SummaryCard(state: StatisticsUiState) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text("Racha: ${state.streakDays} días · XP: ${state.totalXp}", style = MaterialTheme.typography.bodyLarge)
            Text(
                "${state.totalQuestionsAnswered} preguntas · ${state.globalAccuracyPercent}% aciertos globales",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                "Writing: ${state.writingSessions} sesiones (${state.writingWordsTotal} palabras) · Speaking: ${state.speakingRecordings} grabaciones",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun SkillMasterySection(state: StatisticsUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Dominio por skill", style = MaterialTheme.typography.titleMedium)
        SkillType.entries.forEach { skill ->
            val progress = state.skillProgress.find { it.skill == skill && it.topicName == null }
            val brand = skill.brandStyle()
            Column {
                Text("${skill.name} — ${progress?.masteryPercent ?: 0}%", style = MaterialTheme.typography.bodyMedium)
                LinearProgressIndicator(
                    progress = { (progress?.masteryPercent ?: 0) / 100f },
                    color = brand.color,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun MistakesByCategorySection(state: StatisticsUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Errores por categoría", style = MaterialTheme.typography.titleMedium)
        if (state.mistakesByCategory.isEmpty()) {
            Text("Sin errores registrados todavía.", style = MaterialTheme.typography.bodyMedium)
        } else {
            val maxCount = state.mistakesByCategory.values.max()
            state.mistakesByCategory.entries.sortedByDescending { it.value }.forEach { (category, count) ->
                MistakeBarRow(category = category, count = count, maxCount = maxCount)
            }
        }
    }
}

@Composable
private fun MistakeBarRow(category: SkillType, count: Int, maxCount: Int) {
    val brand = category.brandStyle()
    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(text = category.name, style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(end = 4.dp))
        androidx.compose.foundation.Canvas(
            modifier = Modifier
                .height(16.dp)
                .fillMaxWidth(0.6f)
        ) {
            val widthFraction = if (maxCount == 0) 0f else count / maxCount.toFloat()
            drawRect(color = brand.color, size = size.copy(width = size.width * widthFraction))
        }
        Text(text = "$count", style = MaterialTheme.typography.bodySmall)
    }
}
