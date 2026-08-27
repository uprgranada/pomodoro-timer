@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.mockexam

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.certistep.core.database.entity.QuestionEntity

@Composable
fun MockExamRunnerScreen(
    state: MockExamUiState,
    onSelectOption: (String) -> Unit,
    onCheckClosedAnswer: () -> Unit,
    onTapOrderSentence: (QuestionEntity) -> Unit,
    onWritingTextChanged: (String) -> Unit,
    onAdvance: () -> Unit
) {
    val step = state.currentStep

    Scaffold(topBar = { TopAppBar(title = { Text("Simulacro — ${state.currentIndex + 1}/${state.steps.size}") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LinearProgressIndicator(
                progress = { if (state.steps.isEmpty()) 0f else (state.currentIndex + 1) / state.steps.size.toFloat() },
                modifier = Modifier.fillMaxWidth()
            )
            Text(text = step?.skill?.name ?: "", style = MaterialTheme.typography.labelLarge)

            when (step) {
                is MockExamStep.Closed -> ClosedStepContent(step, state, onSelectOption, onCheckClosedAnswer, onAdvance)
                is MockExamStep.Order -> OrderStepContent(step, state, onTapOrderSentence, onAdvance)
                is MockExamStep.Writing -> WritingStepContent(step, state, onWritingTextChanged, onAdvance)
                is MockExamStep.Speaking -> SpeakingStepContent(step, state, onAdvance)
                null -> Unit
            }
        }
    }
}

@Composable
private fun ClosedStepContent(
    step: MockExamStep.Closed,
    state: MockExamUiState,
    onSelectOption: (String) -> Unit,
    onCheck: () -> Unit,
    onAdvance: () -> Unit
) {
    val question = step.question
    Text(text = question.promptText, style = MaterialTheme.typography.titleMedium)
    question.options.forEach { option ->
        OutlinedButton(
            onClick = { onSelectOption(option) },
            enabled = !state.isAnswered,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (option == state.selectedOption && !state.isAnswered) "▸ $option" else option)
        }
    }
    if (state.isAnswered) {
        Text(if (state.wasCorrect) "¡Correcto!" else "Incorrecto. Correcta: ${question.correctAnswer}")
        Button(onClick = onAdvance, modifier = Modifier.fillMaxWidth()) { Text("SIGUIENTE") }
    } else {
        Button(onClick = onCheck, enabled = state.selectedOption != null, modifier = Modifier.fillMaxWidth()) { Text("COMPROBAR") }
    }
}

@Composable
private fun OrderStepContent(
    step: MockExamStep.Order,
    state: MockExamUiState,
    onTapSentence: (QuestionEntity) -> Unit,
    onAdvance: () -> Unit
) {
    Text("Toca las frases en el orden correcto:", style = MaterialTheme.typography.bodyMedium)
    state.userOrder.forEachIndexed { index, q -> Text("${index + 1}. ${q.promptText}") }
    state.remainingOrderSentences.forEach { q ->
        OutlinedButton(onClick = { onTapSentence(q) }, modifier = Modifier.fillMaxWidth()) { Text(q.promptText) }
    }
    Button(onClick = onAdvance, enabled = state.userOrder.size == step.questions.size, modifier = Modifier.fillMaxWidth()) {
        Text("COMPROBAR Y SIGUIENTE")
    }
}

@Composable
private fun WritingStepContent(
    step: MockExamStep.Writing,
    state: MockExamUiState,
    onTextChanged: (String) -> Unit,
    onAdvance: () -> Unit
) {
    val question = step.question
    Text(text = question.promptText, style = MaterialTheme.typography.titleMedium)
    Text(text = "Objetivo: ${question.minWords ?: 0}-${question.maxWords ?: "?"} palabras", style = MaterialTheme.typography.bodySmall)
    OutlinedTextField(
        value = state.writingText,
        onValueChange = onTextChanged,
        modifier = Modifier.fillMaxWidth().height(180.dp)
    )
    val wordCount = state.writingText.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    Text(text = "$wordCount palabras", style = MaterialTheme.typography.bodySmall)
    Button(onClick = onAdvance, modifier = Modifier.fillMaxWidth()) { Text("SIGUIENTE") }
}

@Composable
private fun SpeakingStepContent(
    step: MockExamStep.Speaking,
    state: MockExamUiState,
    onAdvance: () -> Unit
) {
    Text(text = step.question.promptText, style = MaterialTheme.typography.titleMedium)
    when (state.speakingPhase) {
        ExamSpeakingPhase.IDLE -> Text("Preparando…")
        ExamSpeakingPhase.PREPARING -> Text("Prepárate: ${state.speakingSecondsLeft}s", style = MaterialTheme.typography.headlineMedium)
        ExamSpeakingPhase.RECORDING -> Text("🔴 Grabando: ${state.speakingSecondsLeft}s", style = MaterialTheme.typography.headlineMedium)
        ExamSpeakingPhase.DONE -> {
            Text("Grabación guardada.")
            Button(onClick = onAdvance, modifier = Modifier.fillMaxWidth()) { Text("SIGUIENTE") }
        }
    }
}
