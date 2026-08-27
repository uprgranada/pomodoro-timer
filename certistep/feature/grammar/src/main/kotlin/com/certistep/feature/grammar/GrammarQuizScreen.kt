@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.grammar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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

data class GrammarQuizUiState(
    val questions: List<QuestionEntity> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: String? = null,
    val isAnswered: Boolean = false,
    val wasCorrect: Boolean = false,
    val correctCount: Int = 0,
    val finished: Boolean = false
) {
    val currentQuestion: QuestionEntity? get() = questions.getOrNull(currentIndex)
}

@HiltViewModel
class GrammarQuizViewModel @Inject constructor(
    private val repository: GrammarRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val exerciseId: Long = checkNotNull(savedStateHandle["exerciseId"])

    private val _uiState = MutableStateFlow(GrammarQuizUiState())
    val uiState: StateFlow<GrammarQuizUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val questions = repository.getQuestions(exerciseId)
            _uiState.value = GrammarQuizUiState(questions = questions)
        }
    }

    fun selectOption(option: String) {
        if (_uiState.value.isAnswered) return
        _uiState.value = _uiState.value.copy(selectedOption = option)
    }

    fun checkAnswer() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        val selected = state.selectedOption ?: return
        viewModelScope.launch {
            val isCorrect = repository.submitAnswer(question, selected, level = null)
            _uiState.value = state.copy(
                isAnswered = true,
                wasCorrect = isCorrect,
                correctCount = state.correctCount + if (isCorrect) 1 else 0
            )
        }
    }

    fun next() {
        val state = _uiState.value
        val nextIndex = state.currentIndex + 1
        if (nextIndex >= state.questions.size) {
            _uiState.value = state.copy(finished = true)
            viewModelScope.launch { repository.recordCompletion(exerciseId, state.correctCount, state.questions.size) }
        } else {
            _uiState.value = state.copy(
                currentIndex = nextIndex,
                selectedOption = null,
                isAnswered = false,
                wasCorrect = false
            )
        }
    }
}

@Composable
fun GrammarQuizRoute(
    onFinish: () -> Unit,
    viewModel: GrammarQuizViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    GrammarQuizScreen(
        state = state,
        onSelectOption = viewModel::selectOption,
        onCheck = viewModel::checkAnswer,
        onNext = viewModel::next,
        onFinish = onFinish
    )
}

@Composable
fun GrammarQuizScreen(
    state: GrammarQuizUiState,
    onSelectOption: (String) -> Unit,
    onCheck: () -> Unit,
    onNext: () -> Unit,
    onFinish: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Grammar Quiz") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (state.finished) {
                Text(
                    text = "Resultado: ${state.correctCount} / ${state.questions.size} correctas",
                    style = MaterialTheme.typography.titleLarge
                )
                Button(onClick = onFinish) { Text("CONTINUE") }
                return@Scaffold
            }

            val question = state.currentQuestion ?: return@Scaffold

            Text(
                text = "Pregunta ${state.currentIndex + 1} / ${state.questions.size}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(text = question.promptText, style = MaterialTheme.typography.titleMedium)

            question.options.forEach { option ->
                val isSelected = option == state.selectedOption
                val isCorrectOption = state.isAnswered && option.equals(question.correctAnswer, ignoreCase = true)
                OutlinedButton(
                    onClick = { onSelectOption(option) },
                    enabled = !state.isAnswered,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (isSelected && !state.isAnswered) "▸ $option" else option,
                        color = when {
                            isCorrectOption -> MaterialTheme.colorScheme.primary
                            state.isAnswered && isSelected && !state.wasCorrect -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }

            if (state.isAnswered) {
                Text(
                    text = if (state.wasCorrect) "¡Correcto!" else "Incorrecto. Respuesta correcta: ${question.correctAnswer}",
                    color = if (state.wasCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
                question.explanation?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text("SIGUIENTE") }
            } else {
                Button(
                    onClick = onCheck,
                    enabled = state.selectedOption != null,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("COMPROBAR") }
            }
        }
    }
}
