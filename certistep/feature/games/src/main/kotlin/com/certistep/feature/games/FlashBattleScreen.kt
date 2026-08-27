@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.games

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import com.certistep.core.database.StudyActivityRecorder
import com.certistep.core.database.dao.VocabularyDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val SECONDS_PER_QUESTION = 10
private const val TOTAL_QUESTIONS = 10

data class FlashBattleRound(val prompt: String, val options: List<String>, val correctAnswer: String)

data class FlashBattleUiState(
    val round: FlashBattleRound? = null,
    val questionNumber: Int = 0,
    val secondsLeft: Int = SECONDS_PER_QUESTION,
    val score: Int = 0,
    val finished: Boolean = false,
    val feedback: String? = null
)

@HiltViewModel
class FlashBattleViewModel @Inject constructor(
    private val vocabularyDao: VocabularyDao,
    private val studyActivityRecorder: StudyActivityRecorder
) : ViewModel() {

    private val _uiState = MutableStateFlow(FlashBattleUiState())
    val uiState: StateFlow<FlashBattleUiState> = _uiState.asStateFlow()

    private var rounds: List<FlashBattleRound> = emptyList()
    private var timerJob: Job? = null

    init {
        viewModelScope.launch {
            val items = vocabularyDao.observeAllItems().first().shuffled()
            if (items.size >= 4) {
                rounds = items.take(TOTAL_QUESTIONS).map { correct ->
                    val distractors = items.filter { it.id != correct.id }.shuffled().take(3).map { it.spanishTranslation }
                    FlashBattleRound(
                        prompt = correct.englishTerm,
                        options = (distractors + correct.spanishTranslation).shuffled(),
                        correctAnswer = correct.spanishTranslation
                    )
                }
                startRound(0)
            }
        }
    }

    private fun startRound(index: Int) {
        timerJob?.cancel()
        if (index >= rounds.size) {
            _uiState.value = _uiState.value.copy(finished = true, round = null)
            return
        }
        _uiState.value = FlashBattleUiState(
            round = rounds[index],
            questionNumber = index + 1,
            secondsLeft = SECONDS_PER_QUESTION,
            score = _uiState.value.score
        )
        timerJob = viewModelScope.launch {
            while (_uiState.value.secondsLeft > 0 && _uiState.value.feedback == null) {
                delay(1_000)
                _uiState.value = _uiState.value.copy(secondsLeft = _uiState.value.secondsLeft - 1)
            }
            if (_uiState.value.feedback == null) {
                _uiState.value = _uiState.value.copy(feedback = "¡Se acabó el tiempo!")
                delay(800)
                startRound(index + 1)
            }
        }
    }

    fun answer(option: String) {
        val state = _uiState.value
        val round = state.round ?: return
        if (state.feedback != null) return

        val isCorrect = option == round.correctAnswer
        _uiState.value = state.copy(
            feedback = if (isCorrect) "¡Correcto!" else "Incorrecto",
            score = state.score + if (isCorrect) 1 else 0
        )
        val currentIndex = state.questionNumber - 1
        viewModelScope.launch {
            studyActivityRecorder.recordToday()
            delay(600)
            startRound(currentIndex + 1)
        }
    }
}

@Composable
fun FlashBattleRoute(
    onFinish: () -> Unit,
    viewModel: FlashBattleViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    FlashBattleScreen(state = state, onAnswer = viewModel::answer, onFinish = onFinish)
}

@Composable
fun FlashBattleScreen(
    state: FlashBattleUiState,
    onAnswer: (String) -> Unit,
    onFinish: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Flash Battle") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (state.finished) {
                Text(text = "¡Juego terminado! Puntuación: ${state.score} / $TOTAL_QUESTIONS", style = MaterialTheme.typography.titleLarge)
                Button(onClick = onFinish) { Text("CONTINUE") }
                return@Scaffold
            }

            val round = state.round
            if (round == null) {
                Text("Necesitas al menos 4 palabras de vocabulario cargadas para jugar.")
                return@Scaffold
            }

            Text(text = "Pregunta ${state.questionNumber} / $TOTAL_QUESTIONS · Puntos: ${state.score}", style = MaterialTheme.typography.bodyMedium)
            LinearProgressIndicator(
                progress = { state.secondsLeft / SECONDS_PER_QUESTION.toFloat() },
                modifier = Modifier.fillMaxWidth()
            )
            Text(text = round.prompt, style = MaterialTheme.typography.headlineMedium)

            round.options.forEach { option ->
                Button(
                    onClick = { onAnswer(option) },
                    enabled = state.feedback == null,
                    modifier = Modifier.fillMaxWidth()
                ) { Text(option) }
            }

            state.feedback?.let {
                Text(text = it, style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}
