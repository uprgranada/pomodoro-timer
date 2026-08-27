package com.certistep.feature.speaking

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.database.entity.SpeakingRecordingEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class CoachPhase { IDLE, PREPARING, RECORDING, REVIEW }

data class SpeakingCoachUiState(
    val question: QuestionEntity? = null,
    val phase: CoachPhase = CoachPhase.IDLE,
    val secondsLeft: Int = 0,
    val totalSeconds: Int = 0,
    val isPlaying: Boolean = false,
    val playingRecordingId: Long? = null
)

@HiltViewModel
class SpeakingCoachViewModel @Inject constructor(
    private val repository: SpeakingRepository,
    private val recorderManager: AudioRecorderManager,
    private val playerManager: AudioPlayerManager,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val questionId: Long = checkNotNull(savedStateHandle["questionId"])

    private val _uiState = MutableStateFlow(SpeakingCoachUiState())
    val uiState: StateFlow<SpeakingCoachUiState> = _uiState.asStateFlow()

    private var currentRecordingPath: String? = null

    val recordings: StateFlow<List<SpeakingRecordingEntity>> = repository.observeRecordings(questionId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(question = repository.getQuestion(questionId))
        }
    }

    /** Llamar solo tras confirmar que RECORD_AUDIO está concedido (la UI gestiona el permiso). */
    fun start() {
        val question = _uiState.value.question ?: return
        val prep = question.prepSeconds ?: 0
        if (prep > 0) {
            _uiState.value = _uiState.value.copy(phase = CoachPhase.PREPARING, secondsLeft = prep, totalSeconds = prep)
            runCountdown(prep) { beginRecording() }
        } else {
            beginRecording()
        }
    }

    private fun beginRecording() {
        val recordSeconds = _uiState.value.question?.recordSeconds ?: 30
        currentRecordingPath = recorderManager.start("q$questionId").absolutePath
        _uiState.value = _uiState.value.copy(phase = CoachPhase.RECORDING, secondsLeft = recordSeconds, totalSeconds = recordSeconds)
        runCountdown(recordSeconds) { finishRecording() }
    }

    private fun finishRecording() {
        recorderManager.stop()
        val recordSeconds = _uiState.value.totalSeconds
        val question = _uiState.value.question ?: return
        val path = currentRecordingPath ?: return
        viewModelScope.launch {
            repository.saveRecording(question.id, path, recordSeconds)
            _uiState.value = _uiState.value.copy(phase = CoachPhase.REVIEW)
        }
    }

    private fun runCountdown(seconds: Int, onDone: () -> Unit) {
        viewModelScope.launch {
            var remaining = seconds
            while (remaining > 0) {
                delay(1_000)
                remaining--
                _uiState.value = _uiState.value.copy(secondsLeft = remaining)
            }
            onDone()
        }
    }

    fun recordAgain() {
        _uiState.value = _uiState.value.copy(phase = CoachPhase.IDLE, secondsLeft = 0)
    }

    fun play(recording: SpeakingRecordingEntity) {
        _uiState.value = _uiState.value.copy(isPlaying = true, playingRecordingId = recording.id)
        playerManager.play(recording.filePath) {
            _uiState.value = _uiState.value.copy(isPlaying = false, playingRecordingId = null)
        }
    }

    fun stopPlayback() {
        playerManager.stop()
        _uiState.value = _uiState.value.copy(isPlaying = false, playingRecordingId = null)
    }

    fun rate(recordingId: Long, rating: Int) {
        viewModelScope.launch { repository.rateRecording(recordingId, rating) }
    }

    override fun onCleared() {
        super.onCleared()
        recorderManager.stop()
        playerManager.stop()
    }
}
