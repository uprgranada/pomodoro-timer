@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.writing

import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.dao.LexicalResourceDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class ConnectorUi(
    val phrase: String,
    val spanish: String?,
    val formalEquivalent: String?,
    val example: String?
)

data class WritingResourcesUiState(
    val connectors: List<ConnectorUi> = emptyList(),
    val phrasalVerbs: List<Pair<String, String>> = emptyList(),
    val idioms: List<Pair<String, String>> = emptyList()
)

@HiltViewModel
class WritingResourcesViewModel @Inject constructor(
    dao: LexicalResourceDao
) : ViewModel() {
    val state = combine(
        dao.observeConnectors(),
        dao.observePhrasalVerbs(),
        dao.observeIdioms()
    ) { connectors, phrasalVerbs, idioms ->
        WritingResourcesUiState(
            connectors = connectors.map { ConnectorUi(it.phrase, it.spanish, it.formalEquivalent, it.example) },
            phrasalVerbs = phrasalVerbs.map { it.verb to it.meaning },
            idioms = idioms.map { it.phrase to it.meaning }
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), WritingResourcesUiState())
}

@Composable
fun WritingResourcesRoute(viewModel: WritingResourcesViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsState()
    WritingResourcesScreen(
        connectors = state.connectors,
        phrasalVerbs = state.phrasalVerbs,
        idioms = state.idioms
    )
}

@Composable
private fun WritingResourcesScreen(
    connectors: List<ConnectorUi>,
    phrasalVerbs: List<Pair<String, String>>,
    idioms: List<Pair<String, String>>
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Connectors · Phrasal Verbs · Idioms") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            item { SectionTitle("Connectors") }
            items(connectors) { connector -> ConnectorRow(connector) }

            item { SectionTitle("Phrasal Verbs") }
            items(phrasalVerbs) { (verb, meaning) -> ResourceRow(verb, meaning) }

            item { SectionTitle("Idioms") }
            items(idioms) { (phrase, meaning) -> ResourceRow(phrase, meaning) }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(text = title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(vertical = 12.dp))
}

@Composable
private fun ResourceRow(term: String, meaning: String) {
    Text(text = "$term — $meaning", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 4.dp))
    HorizontalDivider()
}

@Composable
private fun ConnectorRow(connector: ConnectorUi) {
    Text(
        text = "${connector.phrase} — ${connector.spanish ?: ""}",
        style = MaterialTheme.typography.bodyMedium,
        modifier = Modifier.padding(top = 4.dp)
    )
    connector.formalEquivalent?.let {
        Text(text = "Más formal: $it", style = MaterialTheme.typography.bodySmall)
    }
    connector.example?.let {
        Text(text = "Ejemplo: $it", style = MaterialTheme.typography.bodySmall)
    }
    HorizontalDivider(modifier = Modifier.padding(top = 4.dp))
}
