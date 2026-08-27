@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.reading

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.certistep.core.database.entity.QuestionEntity
import com.certistep.core.model.ExerciseType

@Composable
fun ReadingPlayerRoute(
    onFinish: () -> Unit,
    viewModel: ReadingPlayerViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    ReadingPlayerScreen(
        state = state,
        onSelectOption = viewModel::selectOption,
        onCheck = viewModel::checkAnswer,
        onNext = viewModel::next,
        onTapSentence = viewModel::tapSentence,
        onUndoTap = viewModel::undoLastTap,
        onCheckOrder = viewModel::checkOrder,
        onFinish = onFinish
    )
}

@Composable
fun ReadingPlayerScreen(
    state: ReadingPlayerUiState,
    onSelectOption: (String) -> Unit,
    onCheck: () -> Unit,
    onNext: () -> Unit,
    onTapSentence: (QuestionEntity) -> Unit,
    onUndoTap: () -> Unit,
    onCheckOrder: () -> Unit,
    onFinish: () -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Reading") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            state.secondsLeft?.let { seconds ->
                Text(
                    text = "Tiempo de entrenamiento: ${seconds / 60}:${(seconds % 60).toString().padStart(2, '0')}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            if (state.finished) {
                val summary = if (state.exerciseType == ExerciseType.ORDER_WORDS) {
                    if (state.orderCorrect) "¡Orden correcto!" else "Orden incorrecto."
                } else {
                    "Resultado: ${state.correctCount} / ${state.questions.size} correctas"
                }
                Text(text = summary, style = MaterialTheme.typography.titleLarge)
                Button(onClick = onFinish) { Text("CONTINUE") }
                return@Scaffold
            }

            when (state.exerciseType) {
                ExerciseType.ORDER_WORDS -> OrderSentencesContent(state, onTapSentence, onUndoTap, onCheckOrder)
                else -> SingleQuestionContent(state, onSelectOption, onCheck, onNext)
            }
        }
    }
}

@Composable
private fun SingleQuestionContent(
    state: ReadingPlayerUiState,
    onSelectOption: (String) -> Unit,
    onCheck: () -> Unit,
    onNext: () -> Unit
) {
    val question = state.currentQuestion ?: return

    Text(text = "Pregunta ${state.currentIndex + 1} / ${state.questions.size}", style = MaterialTheme.typography.bodyMedium)
    Text(text = question.promptText, style = MaterialTheme.typography.titleMedium)

    question.options.forEach { option ->
        val isCorrectOption = state.isAnswered && option.equals(question.correctAnswer, ignoreCase = true)
        val isSelectedWrong = state.isAnswered && option == state.selectedOption && !state.wasCorrect
        OutlinedButton(
            onClick = { onSelectOption(option) },
            enabled = !state.isAnswered,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (option == state.selectedOption && !state.isAnswered) "▸ $option" else option,
                color = when {
                    isCorrectOption -> MaterialTheme.colorScheme.primary
                    isSelectedWrong -> MaterialTheme.colorScheme.error
                    else -> MaterialTheme.colorScheme.onSurface
                }
            )
        }
    }

    if (state.isAnswered) {
        Text(
            text = if (state.wasCorrect) "¡Correcto!" else "Incorrecto. Respuesta correcta: ${question.correctAnswer}",
            color = if (state.wasCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
        question.explanation?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
        Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text("SIGUIENTE") }
    } else {
        Button(onClick = onCheck, enabled = state.selectedOption != null, modifier = Modifier.fillMaxWidth()) {
            Text("COMPROBAR")
        }
    }
}

@Composable
private fun OrderSentencesContent(
    state: ReadingPlayerUiState,
    onTapSentence: (QuestionEntity) -> Unit,
    onUndoTap: () -> Unit,
    onCheckOrder: () -> Unit
) {
    Text(text = "Toca las frases en el orden en el que crees que deberían aparecer:", style = MaterialTheme.typography.bodyMedium)

    if (state.userOrder.isNotEmpty()) {
        Text(text = "Tu orden:", style = MaterialTheme.typography.titleMedium)
        state.userOrder.forEachIndexed { index, question ->
            Text(text = "${index + 1}. ${question.promptText}", style = MaterialTheme.typography.bodyMedium)
        }
        TextButton(onClick = onUndoTap) { Text("Deshacer última") }
    }

    Text(text = "Frases disponibles:", style = MaterialTheme.typography.titleMedium)
    state.remainingSentences.forEach { question ->
        OutlinedButton(onClick = { onTapSentence(question) }, modifier = Modifier.fillMaxWidth()) {
            Text(question.promptText)
        }
    }

    Button(
        onClick = onCheckOrder,
        enabled = state.userOrder.size == state.questions.size,
        modifier = Modifier.fillMaxWidth()
    ) { Text("COMPROBAR ORDEN") }
}
