@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.writing

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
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
import com.certistep.core.database.entity.WritingAttemptEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.text.DateFormat
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class WritingHistoryViewModel @Inject constructor(repository: WritingRepository) : ViewModel() {
    val attempts: StateFlow<List<WritingAttemptEntity>> = repository.observeHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@Composable
fun WritingHistoryRoute(viewModel: WritingHistoryViewModel = hiltViewModel()) {
    val attempts by viewModel.attempts.collectAsState()
    WritingHistoryScreen(attempts = attempts)
}

@Composable
fun WritingHistoryScreen(attempts: List<WritingAttemptEntity>) {
    Scaffold(topBar = { TopAppBar(title = { Text("Historial de Writing") }) }) { padding ->
        if (attempts.isEmpty()) {
            Text(
                text = "Todavía no has guardado ninguna respuesta de Writing.",
                modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
            )
            return@Scaffold
        }
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 12.dp)
        ) {
            items(attempts) { attempt ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = attempt.text, style = MaterialTheme.typography.bodyMedium, maxLines = 3)
                        Text(
                            text = "${attempt.wordCount} palabras · ${DateFormat.getDateTimeInstance().format(Date(attempt.savedAt))}",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
