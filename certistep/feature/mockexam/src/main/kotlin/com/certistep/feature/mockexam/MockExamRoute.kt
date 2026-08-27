package com.certistep.feature.mockexam

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun MockExamRoute(
    onFinish: () -> Unit,
    viewModel: MockExamViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    when {
        state.simulationId == null -> MockExamOverviewScreen(
            steps = state.steps,
            loading = state.loading,
            onStart = viewModel::startExam
        )
        state.finished -> MockExamResultsScreen(result = state.result, onFinish = onFinish)
        else -> MockExamRunnerScreen(
            state = state,
            onSelectOption = viewModel::selectOption,
            onCheckClosedAnswer = viewModel::checkClosedAnswer,
            onTapOrderSentence = viewModel::tapOrderSentence,
            onWritingTextChanged = viewModel::onWritingTextChanged,
            onAdvance = viewModel::advance
        )
    }
}
