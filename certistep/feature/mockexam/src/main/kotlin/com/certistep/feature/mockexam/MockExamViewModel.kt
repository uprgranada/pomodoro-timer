package com.certistep.feature.mockexam

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.ExamSimulationEntity
import com.certistep.core.database.entity.QuestionEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class ExamSpeakingPhase { IDLE, PREPARING, RECORDING, DONE }

data class MockExamUiState(
    val steps: List<MockExamStep> = emptyList(),
    val currentIndex: Int = 0,
    val simulationId: Long? = null,
    val loading: Boolean = true,
    val finished: Boolean = false,
    val result: ExamSimulationEntity? = null,
    val selectedOption: String? = null,
    val isAnswered: Boolean = false,
    val wasCorrect: Boolean = false,
    val userOrder: List<QuestionEntity> = emptyList(),
    val writingText: String = "",
    val speakingPhase: ExamSpeakingPhase = ExamSpeakingPhase.IDLE,
    val speakingSecondsLeft: Int = 0,
    val speakingTotalSeconds: Int = 0
) {
    val currentStep: MockExamStep? get() = steps.getOrNull(currentIndex)
    val remainingOrderSentences: List<QuestionEntity>
        get() = (currentStep as? MockExamStep.Order)?.questions?.filterNot { it in userOrder } ?: emptyList()
}

@HiltViewModel
class MockExamViewModel @Inject constructor(
    private val repository: MockExamRepository,
    private val recorderManager: MockExamAudioRecorder
) : ViewModel() {

    private val _uiState = MutableStateFlow(MockExamUiState())
    val uiState: StateFlow<MockExamUiState> = _uiState.asStateFlow()

    private var currentRecordingPath: String? = null

    init {
        viewModelScope.launch {
            val steps = repository.buildSteps()
            _uiState.value = MockExamUiState(steps = steps, loading = false)
        }
    }

    fun startExam() {
        viewModelScope.launch {
            val simulationId = repository.startSimulation()
            _uiState.value = _uiState.value.copy(simulationId = simulationId)
            prepareCurrentStep()
        }
    }

    private fun prepareCurrentStep() {
        val step = _uiState.value.currentStep
        if (step is MockExamStep.Speaking) {
            val prep = step.question.prepSeconds ?: 0
            if (prep > 0) {
                _uiState.value = _uiState.value.copy(speakingPhase = ExamSpeakingPhase.PREPARING, speakingSecondsLeft = prep, speakingTotalSeconds = prep)
                runCountdown(prep) { beginSpeakingRecording() }
            } else {
                beginSpeakingRecording()
            }
        }
    }

    private fun beginSpeakingRecording() {
        val step = _uiState.value.currentStep as? MockExamStep.Speaking ?: return
        val recordSeconds = step.question.recordSeconds ?: 30
        currentRecordingPath = recorderManager.start("mockexam-q${step.question.id}").absolutePath
        _uiState.value = _uiState.value.copy(speakingPhase = ExamSpeakingPhase.RECORDING, speakingSecondsLeft = recordSeconds, speakingTotalSeconds = recordSeconds)
        runCountdown(recordSeconds) { finishSpeakingRecording() }
    }

    private fun finishSpeakingRecording() {
        recorderManager.stop()
        val simulationId = _uiState.value.simulationId ?: return
        val step = _uiState.value.currentStep as? MockExamStep.Speaking ?: return
        val duration = _uiState.value.speakingTotalSeconds
        val path = currentRecordingPath ?: return
        viewModelScope.launch {
            repository.saveSpeakingRecording(simulationId, step.question.id, path, duration)
            _uiState.value = _uiState.value.copy(speakingPhase = ExamSpeakingPhase.DONE)
        }
    }

    private fun runCountdown(seconds: Int, onDone: () -> Unit) {
        viewModelScope.launch {
            var remaining = seconds
            while (remaining > 0) {
                delay(1_000)
                remaining--
                _uiState.value = _uiState.value.copy(speakingSecondsLeft = remaining)
            }
            onDone()
        }
    }

    fun selectOption(option: String) {
        if (_uiState.value.isAnswered) return
        _uiState.value = _uiState.value.copy(selectedOption = option)
    }

    fun checkClosedAnswer() {
        val state = _uiState.value
        val step = state.currentStep as? MockExamStep.Closed ?: return
        val selected = state.selectedOption ?: return
        val simulationId = state.simulationId ?: return
        viewModelScope.launch {
            val isCorrect = repository.submitClosedAnswer(simulationId, step.skill, step.question, selected)
            _uiState.value = state.copy(isAnswered = true, wasCorrect = isCorrect)
        }
    }

    fun tapOrderSentence(question: QuestionEntity) {
        val state = _uiState.value
        if (question in state.userOrder) return
        _uiState.value = state.copy(userOrder = state.userOrder + question)
    }

    fun onWritingTextChanged(text: String) {
        _uiState.value = _uiState.value.copy(writingText = text)
    }

    fun advance() {
        val state = _uiState.value
        val simulationId = state.simulationId ?: return
        val step = state.currentStep

        viewModelScope.launch {
            when (step) {
                is MockExamStep.Order -> {
                    if (state.userOrder.size == step.questions.size) {
                        repository.submitOrderAnswer(simulationId, step.skill, step.questions, state.userOrder.map { it.id })
                    }
                }
                is MockExamStep.Writing -> repository.saveWritingAttempt(simulationId, step.question.id, state.writingText)
                else -> Unit
            }

            val nextIndex = state.currentIndex + 1
            if (nextIndex >= state.steps.size) {
                val result = repository.finishSimulation(simulationId)
                _uiState.value = state.copy(finished = true, result = result)
            } else {
                _uiState.value = MockExamUiState(
                    steps = state.steps,
                    currentIndex = nextIndex,
                    simulationId = simulationId,
                    loading = false
                )
                prepareCurrentStep()
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        recorderManager.stop()
    }
}
