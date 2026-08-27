@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.writing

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

@HiltViewModel
class WritingPromptListViewModel @Inject constructor(
    private val repository: WritingRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val exerciseId: Long = checkNotNull(savedStateHandle["exerciseId"])

    private val _questions = MutableStateFlow<List<QuestionEntity>>(emptyList())
    val questions: StateFlow<List<QuestionEntity>> = _questions.asStateFlow()

    init {
        viewModelScope.launch { _questions.value = repository.getQuestions(exerciseId) }
    }
}

@Composable
fun WritingPromptListRoute(
    onPromptClick: (Long) -> Unit,
    viewModel: WritingPromptListViewModel = hiltViewModel()
) {
    val questions by viewModel.questions.collectAsState()
    WritingPromptListScreen(questions = questions, onPromptClick = onPromptClick)
}

@Composable
fun WritingPromptListScreen(
    questions: List<QuestionEntity>,
    onPromptClick: (Long) -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Elige una pregunta") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(questions) { question ->
                Text(
                    text = question.promptText,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPromptClick(question.id) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
                Text(
                    text = "Objetivo: ${question.minWords ?: 0}-${question.maxWords ?: "?"} palabras",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}
