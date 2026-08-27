@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.mockexam

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.certistep.core.model.SkillType

@Composable
fun MockExamOverviewScreen(
    steps: List<MockExamStep>,
    loading: Boolean,
    onStart: () -> Unit
) {
    val context = LocalContext.current
    var permissionDenied by remember { mutableStateOf(false) }
    val permissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) onStart() else permissionDenied = true
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Full Mock Exam") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Simulacro completo con todo el contenido real disponible. La puntuación es de " +
                    "entrenamiento — no equivale a la puntuación oficial de British Council.",
                style = MaterialTheme.typography.bodyMedium
            )

            if (loading) {
                Text("Preparando el simulacro…")
            } else {
                SkillType.entries.forEach { skill ->
                    val count = steps.count { it.skill == skill }
                    val label = if (count > 0) "$count elementos" else "no disponible todavía"
                    Text(text = "${skill.name}: $label", style = MaterialTheme.typography.bodyLarge)
                }

                if (permissionDenied) {
                    Text(
                        text = "Necesitamos permiso de micrófono para las preguntas de Speaking del simulacro.",
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Button(
                    onClick = {
                        val hasPermission = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                            PackageManager.PERMISSION_GRANTED
                        if (hasPermission) onStart() else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("EMPEZAR SIMULACRO") }
            }
        }
    }
}
