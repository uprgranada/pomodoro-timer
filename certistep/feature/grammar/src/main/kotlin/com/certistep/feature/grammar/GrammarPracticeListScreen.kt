@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.grammar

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.ExerciseEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class GrammarPracticeListViewModel @Inject constructor(
    repository: GrammarRepository
) : ViewModel() {
    val exercises: StateFlow<List<ExerciseEntity>> = repository.observePracticableExercises()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@Composable
fun GrammarPracticeListRoute(
    onExerciseClick: (Long) -> Unit,
    viewModel: GrammarPracticeListViewModel = hiltViewModel()
) {
    val exercises by viewModel.exercises.collectAsState()
    GrammarPracticeListScreen(exercises = exercises, onExerciseClick = onExerciseClick)
}

@Composable
fun GrammarPracticeListScreen(
    exercises: List<ExerciseEntity>,
    onExerciseClick: (Long) -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Practicar Grammar") }) }) { padding ->
        if (exercises.isEmpty()) {
            Text(
                text = "Todavía no hay ejercicios de Grammar con respuesta verificable disponibles.",
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            )
            return@Scaffold
        }
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(exercises) { exercise ->
                Text(
                    text = "${exercise.title} (${exercise.questionCount} preguntas)",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onExerciseClick(exercise.id) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
                HorizontalDivider()
            }
        }
    }
}
