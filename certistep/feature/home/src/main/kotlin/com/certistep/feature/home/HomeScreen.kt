package com.certistep.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.certistep.core.model.DashboardSummary
import com.certistep.core.model.SkillType
import com.certistep.core.ui.components.QuickSessionRow
import com.certistep.core.ui.components.SkillProgressCard

private val skillLabels = mapOf(
    SkillType.SPEAKING to "Speaking",
    SkillType.LISTENING to "Listening",
    SkillType.READING to "Reading",
    SkillType.WRITING to "Writing",
    SkillType.CORE to "Core"
)

@Composable
fun HomeRoute(
    onQuickSession: (Int) -> Unit,
    onFullMock: () -> Unit,
    onContinueTraining: () -> Unit,
    onReviewMistakes: () -> Unit,
    onSkillClick: (SkillType) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val dashboard by viewModel.dashboard.collectAsState()
    HomeScreen(
        dashboard = dashboard,
        onQuickSession = onQuickSession,
        onFullMock = onFullMock,
        onContinueTraining = onContinueTraining,
        onReviewMistakes = onReviewMistakes,
        onSkillClick = onSkillClick
    )
}

@Composable
fun HomeScreen(
    dashboard: DashboardSummary?,
    onQuickSession: (Int) -> Unit,
    onFullMock: () -> Unit,
    onContinueTraining: () -> Unit,
    onReviewMistakes: () -> Unit,
    onSkillClick: (SkillType) -> Unit
) {
    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "CERTISTEP", style = MaterialTheme.typography.headlineMedium)
                    Text(
                        text = "Objetivo: ${dashboard?.targetLevel?.name ?: "—"} · Preparación estimada: ${dashboard?.preparationPercent ?: 0}%",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Racha: ${dashboard?.streakDays ?: 0} días · ${dashboard?.questionsAnswered ?: 0} preguntas · ${dashboard?.pendingReviewCount ?: 0} errores pendientes de repasar",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(onClick = onContinueTraining, modifier = Modifier.fillMaxWidth()) {
                        Text("CONTINUE TRAINING")
                    }
                }
            }

            item {
                Text(text = "Sesión rápida", style = MaterialTheme.typography.titleMedium)
                QuickSessionRow(
                    durations = listOf(5, 10, 15, 30, 60),
                    onSelectDuration = onQuickSession,
                    onFullMock = onFullMock
                )
            }

            item {
                OutlinedButton(onClick = onReviewMistakes, modifier = Modifier.fillMaxWidth()) {
                    Text("REVIEW MISTAKES")
                }
            }

            item {
                Text(text = "Progreso por skill", style = MaterialTheme.typography.titleMedium)
            }

            items(dashboard?.skillProgress ?: emptyList()) { summary ->
                SkillProgressCard(
                    title = skillLabels[summary.skill] ?: summary.skill.name,
                    summary = summary,
                    onClick = { onSkillClick(summary.skill) }
                )
            }
        }
    }
}
