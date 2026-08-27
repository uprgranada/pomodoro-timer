@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.grammar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.certistep.core.database.entity.GrammarTopicEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GrammarDetailViewModel @Inject constructor(
    private val repository: GrammarRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val topicId: Long = checkNotNull(savedStateHandle["topicId"])

    private val _topic = MutableStateFlow<GrammarTopicEntity?>(null)
    val topic: StateFlow<GrammarTopicEntity?> = _topic.asStateFlow()

    init {
        viewModelScope.launch { _topic.value = repository.getTopic(topicId) }
    }
}

@Composable
fun GrammarDetailRoute(
    onBack: () -> Unit,
    onPractice: () -> Unit,
    viewModel: GrammarDetailViewModel = hiltViewModel()
) {
    val topic by viewModel.topic.collectAsState()
    GrammarDetailScreen(topic = topic, onBack = onBack, onPractice = onPractice)
}

@Composable
fun GrammarDetailScreen(
    topic: GrammarTopicEntity?,
    onBack: () -> Unit,
    onPractice: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(topic?.name ?: "") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        if (topic == null) return@Scaffold

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (topic.reviewRequired) {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Text(
                        text = "Contenido pendiente de revisión" + (topic.reviewNote?.let { ": $it" } ?: ""),
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Section(title = "Uso", body = topic.usage)

            topic.structureAffirmative?.let { Section(title = "Afirmativa", body = it) }
            topic.structureNegative?.let { Section(title = "Negativa", body = it) }
            topic.structureInterrogative?.let { Section(title = "Interrogativa", body = it) }

            if (topic.examples.isNotEmpty()) {
                Section(title = "Ejemplos", body = topic.examples.joinToString("\n") { "• $it" })
            }

            if (topic.keywords.isNotEmpty()) {
                Section(title = "Palabras clave", body = topic.keywords.joinToString(", "))
            }

            topic.commonErrors?.let { Section(title = "Errores comunes", body = it) }

            Text(
                text = "Fuente: ${topic.sourceDocument} — ${topic.sourceSection} (pág. ${topic.sourcePage})",
                style = MaterialTheme.typography.bodySmall
            )

            Button(onClick = onPractice) {
                Text("PRACTICAR")
            }
        }
    }
}

@Composable
private fun Section(title: String, body: String) {
    Column {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(text = body, style = MaterialTheme.typography.bodyLarge)
    }
}
