@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.feature.games

import androidx.compose.foundation.clickable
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class GameEntry(val id: String, val title: String, val description: String, val available: Boolean)

private val games = listOf(
    GameEntry("flash_battle", "Flash Battle", "Elige la traducción correcta antes de que se acabe el tiempo", available = true),
    GameEntry("match", "Match", "Relaciona English ↔ Spanish", available = false),
    GameEntry("missing_word", "Missing Word", "Completa la frase", available = false),
    GameEntry("true_false", "True or False", "¿Verdadero o falso?", available = false),
    GameEntry("word_race", "Word Race", "Responde tantas preguntas como puedas en 60 segundos", available = false),
    GameEntry("memory", "Memory", "Parejas English/Spanish", available = false),
    GameEntry("spelling", "Spelling", "Escucha la palabra y escríbela", available = false)
)

@Composable
fun GamesListRoute(onGameClick: (String) -> Unit) {
    GamesListScreen(onGameClick = onGameClick)
}

@Composable
fun GamesListScreen(onGameClick: (String) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Games") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(games) { game ->
                Text(
                    text = if (game.available) game.title else "${game.title} (próximamente)",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = game.available) { onGameClick(game.id) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
                Text(
                    text = game.description,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}
