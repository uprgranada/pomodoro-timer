@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.achievements

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.ui.R
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

private val badgeIcons = mapOf(
    "streak_7_days" to R.drawable.brand_badge_7_days,
    "vocab_100" to R.drawable.brand_badge_100_vocabulary,
    "perfect_quiz" to R.drawable.brand_badge_perfect_quiz,
    "five_simulations" to R.drawable.brand_badge_5_simulations,
    "core_master" to R.drawable.brand_badge_core_master
)

@HiltViewModel
class AchievementsViewModel @Inject constructor(repository: AchievementsRepository) : ViewModel() {
    val uiState: StateFlow<AchievementsUiState> = repository.observeState()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), AchievementsUiState())
}

@Composable
fun AchievementsRoute(viewModel: AchievementsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()
    AchievementsScreen(state = state)
}

@Composable
fun AchievementsScreen(state: AchievementsUiState) {
    Scaffold(topBar = { TopAppBar(title = { Text("Logros") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "Nivel ${state.level.number} — ${state.level.name}", style = MaterialTheme.typography.titleLarge)
                    Text(text = "${state.totalXp} XP", style = MaterialTheme.typography.bodyMedium)
                    LinearProgressIndicator(
                        progress = { state.level.progressPercent(state.totalXp) / 100f },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            items(state.achievements) { achievement -> AchievementRow(achievement) }
        }
    }
}

@Composable
private fun AchievementRow(achievement: AchievementUi) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(12.dp).alpha(if (achievement.unlocked) 1f else 0.4f),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            badgeIcons[achievement.code]?.let {
                Image(painter = painterResource(it), contentDescription = achievement.title, modifier = Modifier.size(48.dp))
            }
            Column {
                Text(text = achievement.title, style = MaterialTheme.typography.titleMedium)
                Text(text = achievement.description, style = MaterialTheme.typography.bodySmall)
                Text(text = if (achievement.unlocked) "Desbloqueado" else "Bloqueado", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}
