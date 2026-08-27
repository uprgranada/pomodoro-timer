@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.vocabulary

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.certistep.core.database.entity.VocabularyItemEntity
import com.certistep.core.model.ReviewRating
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FlashcardsUiState(
    val items: List<VocabularyItemEntity> = emptyList(),
    val currentIndex: Int = 0,
    val finished: Boolean = false
) {
    val currentItem: VocabularyItemEntity? get() = items.getOrNull(currentIndex)
}

@HiltViewModel
class FlashcardsViewModel @Inject constructor(
    private val repository: VocabularyRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val categoryId: Long? = savedStateHandle.get<Long>("categoryId")?.takeIf { it > 0 }

    private val _uiState = MutableStateFlow(FlashcardsUiState())
    val uiState: StateFlow<FlashcardsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val items = if (categoryId != null) {
                repository.observeItemsByCategory(categoryId).first()
            } else {
                repository.observeAllItems().first()
            }
            _uiState.value = FlashcardsUiState(items = items.shuffled())
        }
    }

    fun rate(rating: ReviewRating) {
        val state = _uiState.value
        val item = state.currentItem ?: return
        viewModelScope.launch { repository.rateItem(item.id, rating) }

        val nextIndex = state.currentIndex + 1
        _uiState.value = if (nextIndex >= state.items.size) {
            state.copy(finished = true)
        } else {
            state.copy(currentIndex = nextIndex)
        }
    }
}

@Composable
fun FlashcardsRoute(
    onFinish: () -> Unit,
    viewModel: FlashcardsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    FlashcardsScreen(state = state, onRate = viewModel::rate, onFinish = onFinish)
}

@Composable
fun FlashcardsScreen(
    state: FlashcardsUiState,
    onRate: (ReviewRating) -> Unit,
    onFinish: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Flashcards") }) }) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (state.items.isEmpty()) {
                Text("No hay palabras disponibles en esta categoría todavía.")
                return@Scaffold
            }

            if (state.finished) {
                Text(text = "¡Repaso completado!", style = MaterialTheme.typography.titleLarge)
                Button(onClick = onFinish) { Text("CONTINUE") }
                return@Scaffold
            }

            val item = state.currentItem ?: return@Scaffold
            var flipped by remember(item.id) { mutableStateOf(false) }

            Text(
                text = "${state.currentIndex + 1} / ${state.items.size}",
                style = MaterialTheme.typography.bodyMedium
            )

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clickable { flipped = !flipped },
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (!flipped) {
                        Text(text = item.englishTerm, style = MaterialTheme.typography.headlineMedium)
                    } else {
                        Text(text = item.spanishTranslation, style = MaterialTheme.typography.headlineMedium)
                        item.example?.let {
                            Text(
                                text = it,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 8.dp, start = 16.dp, end = 16.dp)
                            )
                        }
                    }
                }
            }

            Text(
                text = "Toca la tarjeta para ver la traducción",
                style = MaterialTheme.typography.bodySmall
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { onRate(ReviewRating.HARD) }) { Text("❌ Difícil") }
                Button(onClick = { onRate(ReviewRating.NORMAL) }) { Text("🤔 Normal") }
                Button(onClick = { onRate(ReviewRating.EASY) }) { Text("✅ Fácil") }
            }
        }
    }
}
