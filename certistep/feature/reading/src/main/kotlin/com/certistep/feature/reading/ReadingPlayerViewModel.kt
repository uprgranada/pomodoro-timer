package com.certistep.feature.reading

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.ExerciseType
import com.certistep.core.model.PracticeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val TIMED_MODE_SECONDS = 300 // 5 min de entrenamiento, NO el tiempo oficial del examen (regla 24).

data class ReadingPlayerUiState(
    val exerciseType: ExerciseType? = null,
    val mode: PracticeMode = PracticeMode.PRACTICE,
    val secondsLeft: Int? = null,
    // Flujo pregunta a pregunta (MULTIPLE_CHOICE / FILL_BLANK / MATCHING)
    val questions: List<QuestionEntity> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: String? = null,
    val isAnswered: Boolean = false,
    val wasCorrect: Boolean = false,
    val correctCount: Int = 0,
    // Flujo de ordenar frases (ORDER_WORDS)
    val shuffledSentences: List<QuestionEntity> = emptyList(),
    val userOrder: List<QuestionEntity> = emptyList(),
    val orderChecked: Boolean = false,
    val orderCorrect: Boolean = false,
    val finished: Boolean = false
) {
    val currentQuestion: QuestionEntity? get() = questions.getOrNull(currentIndex)
    val remainingSentences: List<QuestionEntity> get() = shuffledSentences.filterNot { it in userOrder }
}

@HiltViewModel
class ReadingPlayerViewModel @Inject constructor(
    private val repository: ReadingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val exerciseId: Long = checkNotNull(savedStateHandle["exerciseId"])
    private val mode: PracticeMode = PracticeMode.valueOf(checkNotNull(savedStateHandle["mode"]))

    private val _uiState = MutableStateFlow(ReadingPlayerUiState(mode = mode))
    val uiState: StateFlow<ReadingPlayerUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val exercise = repository.getExercise(exerciseId)
            val questions = repository.getQuestions(exerciseId)
            _uiState.value = ReadingPlayerUiState(
                exerciseType = exercise?.exerciseType,
                mode = mode,
                secondsLeft = if (mode == PracticeMode.PRACTICE) null else TIMED_MODE_SECONDS,
                questions = questions,
                shuffledSentences = questions.shuffled()
            )
            if (mode != PracticeMode.PRACTICE) startTimer()
        }
    }

    private fun startTimer() {
        viewModelScope.launch {
            while (true) {
                val secondsLeft = _uiState.value.secondsLeft ?: return@launch
                if (secondsLeft <= 0 || _uiState.value.finished) {
                    if (secondsLeft <= 0 && _uiState.value.mode == PracticeMode.EXAM) {
                        _uiState.value = _uiState.value.copy(finished = true)
                    }
                    return@launch
                }
                delay(1_000)
                _uiState.value = _uiState.value.copy(secondsLeft = secondsLeft - 1)
            }
        }
    }

    // --- Flujo pregunta a pregunta ---

    fun selectOption(option: String) {
        if (_uiState.value.isAnswered) return
        _uiState.value = _uiState.value.copy(selectedOption = option)
    }

    fun checkAnswer() {
        val state = _uiState.value
        val question = state.currentQuestion ?: return
        val selected = state.selectedOption ?: return
        viewModelScope.launch {
            val isCorrect = repository.submitAnswer(question, selected)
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
            _uiState.value = state.copy(currentIndex = nextIndex, selectedOption = null, isAnswered = false, wasCorrect = false)
        }
    }

    // --- Flujo de ordenar frases ---

    fun tapSentence(question: QuestionEntity) {
        val state = _uiState.value
        if (state.orderChecked || question in state.userOrder) return
        _uiState.value = state.copy(userOrder = state.userOrder + question)
    }

    fun undoLastTap() {
        val state = _uiState.value
        if (state.orderChecked || state.userOrder.isEmpty()) return
        _uiState.value = state.copy(userOrder = state.userOrder.dropLast(1))
    }

    fun checkOrder() {
        val state = _uiState.value
        if (state.userOrder.size != state.questions.size) return
        viewModelScope.launch {
            val isCorrect = repository.submitOrderAttempt(state.questions, state.userOrder.map { it.id })
            _uiState.value = state.copy(orderChecked = true, orderCorrect = isCorrect, finished = true)
        }
    }
}
