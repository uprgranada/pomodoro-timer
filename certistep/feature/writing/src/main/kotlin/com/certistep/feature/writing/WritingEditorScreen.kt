@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.writing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class WritingEditorViewModel @Inject constructor(
    private val repository: WritingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val questionId: Long = checkNotNull(savedStateHandle["questionId"])
    private val startedAt = System.currentTimeMillis()
    private var currentAttemptId: Long? = null

    private val _question = MutableStateFlow<QuestionEntity?>(null)
    val question: StateFlow<QuestionEntity?> = _question.asStateFlow()

    private val _text = MutableStateFlow("")
    val text: StateFlow<String> = _text.asStateFlow()

    private val _saveStatus = MutableStateFlow("")
    val saveStatus: StateFlow<String> = _saveStatus.asStateFlow()

    val wordCount: StateFlow<Int> = _text
        .map { value -> value.trim().split(Regex("\\s+")).count { word -> word.isNotBlank() } }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 0)

    init {
        viewModelScope.launch {
            _question.value = repository.getQuestion(questionId)
            val draft = repository.getLatestDraft(questionId)
            if (draft != null) {
                currentAttemptId = draft.id
                _text.value = draft.text
            }
        }

        _text.drop(1).debounce(1_000).onEach { save() }.launchIn(viewModelScope)
    }

    fun onTextChanged(value: String) {
        _text.value = value
    }

    fun saveNow() {
        viewModelScope.launch { save() }
    }

    private suspend fun save() {
        val id = repository.saveAttempt(currentAttemptId, questionId, _text.value, startedAt)
        currentAttemptId = id
        _saveStatus.value = "Guardado"
    }
}

@Composable
fun WritingEditorRoute(
    onOpenResources: () -> Unit,
    viewModel: WritingEditorViewModel = hiltViewModel()
) {
    val question by viewModel.question.collectAsState()
    val text by viewModel.text.collectAsState()
    val wordCount by viewModel.wordCount.collectAsState()
    val saveStatus by viewModel.saveStatus.collectAsState()

    WritingEditorScreen(
        question = question,
        text = text,
        wordCount = wordCount,
        saveStatus = saveStatus,
        onTextChanged = viewModel::onTextChanged,
        onSaveNow = viewModel::saveNow,
        onOpenResources = onOpenResources
    )
}

@Composable
fun WritingEditorScreen(
    question: QuestionEntity?,
    text: String,
    wordCount: Int,
    saveStatus: String,
    onTextChanged: (String) -> Unit,
    onSaveNow: () -> Unit,
    onOpenResources: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Writing") },
                actions = { TextButton(onClick = onOpenResources) { Text("Recursos") } }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            question?.let {
                Text(text = it.promptText, style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "Objetivo: ${it.minWords ?: 0}-${it.maxWords ?: "?"} palabras",
                    style = MaterialTheme.typography.bodySmall
                )
            }

            OutlinedTextField(
                value = text,
                onValueChange = onTextChanged,
                modifier = Modifier.fillMaxWidth().height(240.dp)
            )

            Text(text = "$wordCount palabras · $saveStatus", style = MaterialTheme.typography.bodySmall)

            TextButton(onClick = onSaveNow) { Text("GUARDAR AHORA") }
        }
    }
}
