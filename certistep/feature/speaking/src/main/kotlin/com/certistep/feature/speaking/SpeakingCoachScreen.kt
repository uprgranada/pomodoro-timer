@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.speaking

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import com.certistep.core.database.entity.SpeakingRecordingEntity
import com.certistep.core.ui.components.AssetImage

@Composable
fun SpeakingCoachRoute(viewModel: SpeakingCoachViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsState()
    val recordings by viewModel.recordings.collectAsState()
    val context = LocalContext.current
    var permissionDenied by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) viewModel.start() else permissionDenied = true
    }

    SpeakingCoachScreen(
        state = state,
        recordings = recordings,
        permissionDenied = permissionDenied,
        onStart = {
            val hasPermission = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED
            if (hasPermission) viewModel.start() else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        },
        onRecordAgain = viewModel::recordAgain,
        onPlay = viewModel::play,
        onStopPlayback = viewModel::stopPlayback,
        onRate = viewModel::rate
    )
}

@Composable
fun SpeakingCoachScreen(
    state: SpeakingCoachUiState,
    recordings: List<SpeakingRecordingEntity>,
    permissionDenied: Boolean,
    onStart: () -> Unit,
    onRecordAgain: () -> Unit,
    onPlay: (SpeakingRecordingEntity) -> Unit,
    onStopPlayback: () -> Unit,
    onRate: (Long, Int) -> Unit
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Speaking Coach") }) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            state.question?.imageRef?.let { imageRef ->
                item {
                    AssetImage(assetPath = imageRef, contentDescription = "Imagen del ejercicio de Speaking")
                }
            }

            item {
                Text(text = state.question?.promptText ?: "", style = MaterialTheme.typography.titleMedium)
            }

            if (permissionDenied) {
                item {
                    Text(
                        text = "Necesitamos permiso de micrófono para grabar tu respuesta.",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            when (state.phase) {
                CoachPhase.IDLE -> item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        state.question?.prepSeconds?.takeIf { it > 0 }?.let {
                            Text("Preparación: $it s", style = MaterialTheme.typography.bodySmall)
                        }
                        Text("Grabación: ${state.question?.recordSeconds ?: 0} s", style = MaterialTheme.typography.bodySmall)
                        Button(onClick = onStart, modifier = Modifier.fillMaxWidth()) { Text("EMPEZAR") }
                    }
                }
                CoachPhase.PREPARING -> item {
                    Text(text = "Prepárate: ${state.secondsLeft}s", style = MaterialTheme.typography.headlineMedium)
                    LinearProgressIndicator(
                        progress = { if (state.totalSeconds == 0) 0f else state.secondsLeft / state.totalSeconds.toFloat() },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                CoachPhase.RECORDING -> item {
                    Text(text = "🔴 Grabando: ${state.secondsLeft}s", style = MaterialTheme.typography.headlineMedium)
                    LinearProgressIndicator(
                        progress = { if (state.totalSeconds == 0) 0f else state.secondsLeft / state.totalSeconds.toFloat() },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                CoachPhase.REVIEW -> item {
                    Button(onClick = onRecordAgain, modifier = Modifier.fillMaxWidth()) { Text("GRABAR DE NUEVO") }
                }
            }

            item {
                Text(text = "Historial de grabaciones", style = MaterialTheme.typography.titleMedium)
            }
            items(recordings) { recording ->
                RecordingRow(
                    recording = recording,
                    isPlaying = state.playingRecordingId == recording.id,
                    onPlay = { onPlay(recording) },
                    onStop = onStopPlayback,
                    onRate = { rating -> onRate(recording.id, rating) }
                )
            }
        }
    }
}

@Composable
private fun RecordingRow(
    recording: SpeakingRecordingEntity,
    isPlaying: Boolean,
    onPlay: () -> Unit,
    onStop: () -> Unit,
    onRate: (Int) -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = if (isPlaying) onStop else onPlay) {
                    Text(if (isPlaying) "⏸ Pausar" else "▶ Reproducir")
                }
                Text(text = "${recording.durationSeconds}s", style = MaterialTheme.typography.bodyMedium)
            }
            Text(text = "Entrenamiento (autoevaluación, no es puntuación oficial APTIS):", style = MaterialTheme.typography.bodySmall)
            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                (1..5).forEach { rating ->
                    val selected = recording.selfRating == rating
                    OutlinedButton(onClick = { onRate(rating) }) {
                        Text(if (selected) "★$rating" else "$rating")
                    }
                }
            }
        }
    }
}
