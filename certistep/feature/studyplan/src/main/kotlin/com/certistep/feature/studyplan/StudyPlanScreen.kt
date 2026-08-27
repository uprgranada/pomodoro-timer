@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class, kotlinx.coroutines.ExperimentalCoroutinesApi::class)

package com.certistep.feature.studyplan

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import com.certistep.core.database.entity.StudyDayEntity
import com.certistep.core.database.entity.StudyPlanEntity
import com.certistep.core.model.CefrLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import javax.inject.Inject

data class StudyPlanUiState(val plan: StudyPlanEntity? = null, val days: List<StudyDayEntity> = emptyList())

@HiltViewModel
class StudyPlanViewModel @Inject constructor(
    private val repository: StudyPlanRepository
) : ViewModel() {

    val uiState: StateFlow<StudyPlanUiState> = repository.observePlan()
        .flatMapLatest { plan ->
            if (plan == null) flowOf(StudyPlanUiState()) else repository.observeDays(plan.id).let { daysFlow ->
                combine(flowOf(plan), daysFlow) { p, d -> StudyPlanUiState(p, d) }
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StudyPlanUiState())

    fun createPlan(currentLevel: CefrLevel, targetLevel: CefrLevel, daysUntilExam: Int, dailyMinutes: Int) {
        viewModelScope.launch {
            val today = LocalDate.now().toEpochDay()
            repository.createPlan(currentLevel, targetLevel, today, today + daysUntilExam, dailyMinutes)
        }
    }

    fun toggleDay(day: StudyDayEntity) {
        viewModelScope.launch { repository.toggleCompleted(day) }
    }

    fun resetPlan() {
        viewModelScope.launch { repository.resetPlan() }
    }
}

@Composable
fun StudyPlanRoute(viewModel: StudyPlanViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()
    if (state.plan == null) {
        StudyPlanSetupScreen(onCreatePlan = viewModel::createPlan)
    } else {
        StudyPlanCalendarScreen(
            plan = state.plan!!,
            days = state.days,
            onToggleDay = viewModel::toggleDay,
            onResetPlan = viewModel::resetPlan
        )
    }
}

@Composable
private fun StudyPlanCalendarScreen(
    plan: StudyPlanEntity,
    days: List<StudyDayEntity>,
    onToggleDay: (StudyDayEntity) -> Unit,
    onResetPlan: () -> Unit
) {
    val today = LocalDate.now().toEpochDay()
    val completedCount = days.count { it.completed }
    val percent = if (days.isEmpty()) 0 else (completedCount * 100) / days.size

    Scaffold(topBar = { TopAppBar(title = { Text("Study Plan") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            item {
                Text(
                    text = "${plan.currentLevel.name} → ${plan.targetLevel.name} · $percent% completado",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(vertical = 12.dp)
                )
                Button(onClick = onResetPlan, modifier = Modifier.fillMaxWidth()) { Text("REHACER PLAN") }
            }
            items(days) { day ->
                val epochStatus = when {
                    day.completed -> "🟢"
                    day.epochDay < today -> "🔴"
                    day.epochDay == today -> "🔵"
                    else -> "⭕"
                }
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onToggleDay(day) }
                ) {
                    Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(text = epochStatus, style = MaterialTheme.typography.titleMedium)
                        Column {
                            val date = LocalDate.ofEpochDay(day.epochDay).format(DateTimeFormatter.ofPattern("dd/MM"))
                            Text(text = "$date · ${day.phase}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = day.plannedActivities, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
