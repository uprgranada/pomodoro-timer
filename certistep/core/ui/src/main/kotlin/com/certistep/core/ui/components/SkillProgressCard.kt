package com.certistep.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.certistep.core.model.SkillProgressSummary
import com.certistep.core.ui.theme.brandStyle

/** Tarjeta de progreso por skill del Dashboard (regla 5), con icono y color de marca por skill.
 * Nunca presenta `estimatedLevel` como puntuación oficial APTIS — siempre como
 * "nivel estimado de entrenamiento". */
@Composable
fun SkillProgressCard(
    title: String,
    summary: SkillProgressSummary,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val brand = summary.skill.brandStyle()

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(brand.iconRes),
                    contentDescription = title,
                    modifier = Modifier.size(28.dp)
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                )
                Text(text = "${summary.preparationPercent}%", style = MaterialTheme.typography.titleMedium, color = brand.color)
            }
            LinearProgressIndicator(
                progress = { summary.preparationPercent / 100f },
                color = brand.color,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 8.dp)
            )
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = summary.estimatedLevel?.let { "Nivel estimado de entrenamiento: ${it.name}" }
                        ?: "Aún sin datos suficientes",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${summary.questionsAnswered} preguntas · ${summary.accuracyPercent}% aciertos",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
