@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.app.navigation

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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.dao.LexicalResourceDao
import com.certistep.core.database.entity.ExternalResourceEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ExternalResourcesViewModel @Inject constructor(dao: LexicalResourceDao) : ViewModel() {
    val resources: StateFlow<List<ExternalResourceEntity>> = dao.observeExternalResources()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}

@Composable
fun ExternalResourcesRoute(viewModel: ExternalResourcesViewModel = hiltViewModel()) {
    val resources by viewModel.resources.collectAsState()
    ExternalResourcesScreen(resourcesByCategory = resources.groupBy { it.category })
}

@Composable
fun ExternalResourcesScreen(resourcesByCategory: Map<String, List<ExternalResourceEntity>>) {
    val uriHandler = LocalUriHandler.current
    Scaffold(topBar = { TopAppBar(title = { Text("Recursos externos") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            item {
                Text(
                    text = "Enlaces citados en el Workbook (p.84-87) y simulaciones de examen adicionales. " +
                        "No son contenido descargable ni reproducible dentro de la app — se abren en el navegador.",
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
            resourcesByCategory.forEach { (category, items) ->
                item {
                    Text(
                        text = category,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
                items(items) { resource ->
                    Text(
                        text = resource.label,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { uriHandler.openUri(resource.url) }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}
