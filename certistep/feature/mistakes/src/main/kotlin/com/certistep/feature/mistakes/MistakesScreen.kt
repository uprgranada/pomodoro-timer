@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.mistakes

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.dao.MistakeDao
import com.certistep.core.database.entity.MistakeEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import java.text.DateFormat
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class MistakesViewModel @Inject constructor(
    mistakeDao: MistakeDao
) : ViewModel() {
    val mistakes: StateFlow<List<MistakeEntity>> = mistakeDao.observeAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@Composable
fun MistakesRoute(viewModel: MistakesViewModel = hiltViewModel()) {
    val mistakes by viewModel.mistakes.collectAsState()
    MistakesScreen(mistakes = mistakes)
}

@Composable
fun MistakesScreen(mistakes: List<MistakeEntity>) {
    Scaffold(topBar = { TopAppBar(title = { Text("My Mistakes") }) }) { padding ->
        if (mistakes.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Todavía no tienes errores registrados — ¡sigue así!")
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = androidx.compose.foundation.layout.PaddingValues(vertical = 12.dp)
        ) {
            items(mistakes) { mistake -> MistakeCard(mistake) }
        }
    }
}

@Composable
private fun MistakeCard(mistake: MistakeEntity) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(text = mistake.promptText, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = "Tu respuesta: ${mistake.userAnswer}" +
                    (mistake.correctAnswer?.let { " · Correcta: $it" } ?: ""),
                style = MaterialTheme.typography.bodyMedium
            )
            mistake.explanation?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
            Text(
                text = "${mistake.category.name} · ${DateFormat.getDateInstance().format(Date(mistake.date))}",
                style = MaterialTheme.typography.labelLarge
            )
        }
    }
}
