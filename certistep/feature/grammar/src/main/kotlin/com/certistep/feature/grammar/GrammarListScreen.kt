@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.grammar

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.GrammarTopicEntity
import com.certistep.core.model.ContentLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class GrammarListViewModel @Inject constructor(
    repository: GrammarRepository
) : ViewModel() {
    val topicsByLevel: StateFlow<Map<ContentLevel, List<GrammarTopicEntity>>> =
        repository.observeTopicsByLevel()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())
}

private val levelOrder = listOf(ContentLevel.A1, ContentLevel.A2, ContentLevel.B1, ContentLevel.B2C, ContentLevel.EXTRA, ContentLevel.UNSPECIFIED)
private val levelLabels = mapOf(
    ContentLevel.A1 to "A1",
    ContentLevel.A2 to "A2",
    ContentLevel.B1 to "B1",
    ContentLevel.B2C to "B2 / C",
    ContentLevel.EXTRA to "Extras",
    ContentLevel.UNSPECIFIED to "Otros"
)

@Composable
fun GrammarListRoute(
    onTopicClick: (Long) -> Unit,
    viewModel: GrammarListViewModel = hiltViewModel()
) {
    val topicsByLevel by viewModel.topicsByLevel.collectAsState()
    GrammarListScreen(topicsByLevel = topicsByLevel, onTopicClick = onTopicClick)
}

@Composable
fun GrammarListScreen(
    topicsByLevel: Map<ContentLevel, List<GrammarTopicEntity>>,
    onTopicClick: (Long) -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Grammar") }) }) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            levelOrder.forEach { level ->
                val topics = topicsByLevel[level].orEmpty()
                if (topics.isNotEmpty()) {
                    item {
                        Text(
                            text = levelLabels[level] ?: level.name,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                        )
                    }
                    items(topics) { topic ->
                        Text(
                            text = topic.name,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onTopicClick(topic.id) }
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
