@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.listening

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.Alignment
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
class ListeningListViewModel @Inject constructor(repository: ListeningRepository) : ViewModel() {
    val exercises: StateFlow<List<ExerciseEntity>> = repository.observeExercises()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@Composable
fun ListeningListRoute(
    onExerciseClick: (Long) -> Unit,
    viewModel: ListeningListViewModel = hiltViewModel()
) {
    val exercises by viewModel.exercises.collectAsState()
    ListeningListScreen(exercises = exercises, onExerciseClick = onExerciseClick)
}

@Composable
fun ListeningListScreen(exercises: List<ExerciseEntity>, onExerciseClick: (Long) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Listening") }) }) { padding ->
        if (exercises.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Todavía no hay ejercicios de Listening disponibles",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Ninguno de los 4 documentos fuente de APTIS contiene audio real — " +
                        "solo enlaces a una plataforma externa. La estructura de la app ya está " +
                        "lista (modos Entrenamiento/Examen, control de repetición de audio); " +
                        "falta decidir de dónde saldrá el banco de audios reales " +
                        "(ver docs/content-analysis/ANALYSIS.md, sección 14).",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            return@Scaffold
        }

        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            Text(
                text = "Formato Cambridge FCE (no oficial de APTIS) · práctica autoevaluada, sin respuesta correcta.",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(exercises) { exercise ->
                    Text(
                        text = "${exercise.title} (${exercise.questionCount})",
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
}
