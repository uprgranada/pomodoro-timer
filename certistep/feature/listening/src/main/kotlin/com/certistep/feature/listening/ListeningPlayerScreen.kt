@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.listening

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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.QuestionEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ListeningPlayerUiState(
    val tracks: List<Pair<String?, List<QuestionEntity>>> = emptyList(),
    val playingTrack: String? = null,
    val markedPracticed: Boolean = false
)

@HiltViewModel
class ListeningPlayerViewModel @Inject constructor(
    private val repository: ListeningRepository,
    private val player: ListeningAudioPlayer,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val exerciseId: Long = checkNotNull(savedStateHandle["exerciseId"])

    private val _uiState = MutableStateFlow(ListeningPlayerUiState())
    val uiState: StateFlow<ListeningPlayerUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val questions = repository.getQuestions(exerciseId)
            val tracks = questions
                .groupBy({ it.audioRef }, { it })
                .toList()
            _uiState.value = ListeningPlayerUiState(tracks = tracks)
        }
    }

    fun playTrack(assetPath: String) {
        _uiState.value = _uiState.value.copy(playingTrack = assetPath)
        player.play(assetPath) {
            _uiState.value = _uiState.value.copy(playingTrack = null)
        }
    }

    fun stopPlayback() {
        player.stop()
        _uiState.value = _uiState.value.copy(playingTrack = null)
    }

    fun markPracticed() {
        viewModelScope.launch {
            repository.markPracticed()
            _uiState.value = _uiState.value.copy(markedPracticed = true)
        }
    }

    override fun onCleared() {
        super.onCleared()
        player.stop()
    }
}

@Composable
fun ListeningPlayerRoute(
    onFinish: () -> Unit,
    viewModel: ListeningPlayerViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    ListeningPlayerScreen(
        state = state,
        onPlay = viewModel::playTrack,
        onStop = viewModel::stopPlayback,
        onMarkPracticed = viewModel::markPracticed,
        onFinish = onFinish
    )
}

@Composable
fun ListeningPlayerScreen(
    state: ListeningPlayerUiState,
    onPlay: (String) -> Unit,
    onStop: () -> Unit,
    onMarkPracticed: () -> Unit,
    onFinish: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Listening") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(state.tracks) { (audioRef, questions) ->
                TrackCard(
                    audioRef = audioRef,
                    questions = questions,
                    isPlaying = audioRef != null && state.playingTrack == audioRef,
                    onPlay = { audioRef?.let(onPlay) },
                    onStop = onStop
                )
            }

            item {
                if (state.markedPracticed) {
                    Text("¡Registrado! Sigue así.", style = MaterialTheme.typography.bodyMedium)
                } else {
                    Button(onClick = onMarkPracticed, modifier = Modifier.fillMaxWidth()) {
                        Text("MARCAR COMO PRACTICADO")
                    }
                }
                Button(onClick = onFinish, modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                    Text("CONTINUE")
                }
            }
        }
    }
}

@Composable
private fun TrackCard(
    audioRef: String?,
    questions: List<QuestionEntity>,
    isPlaying: Boolean,
    onPlay: () -> Unit,
    onStop: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (audioRef != null) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = if (isPlaying) onStop else onPlay) {
                        Text(if (isPlaying) "⏸ Pausar" else "▶ Reproducir")
                    }
                }
            } else {
                Text(
                    text = "Audio no disponible para esta pregunta (hueco en el material fuente).",
                    style = MaterialTheme.typography.bodySmall
                )
            }
            questions.forEach { question ->
                Column {
                    Text(text = question.promptText, style = MaterialTheme.typography.bodyLarge)
                    question.options.forEach { option ->
                        Text(text = option, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
