package com.certistep.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/** Fila "5 / 10 / 15 / 30 / 60 MIN · FULL TEST" del Home (regla 48). */
@Composable
fun QuickSessionRow(
    durations: List<Int>,
    onSelectDuration: (Int) -> Unit,
    onFullMock: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        durations.forEach { minutes ->
            Button(onClick = { onSelectDuration(minutes) }) {
                Text("$minutes min")
            }
        }
        Button(onClick = onFullMock) {
            Text("Full Test")
        }
    }
}
