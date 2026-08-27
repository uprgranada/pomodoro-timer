@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)

package com.certistep.app.navigation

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

private data class ProfileEntry(val label: String, val route: String?, val description: String)

private val profileEntries = listOf(
    ProfileEntry("Achievements", "achievements", "XP, nivel y logros"),
    ProfileEntry("Recursos externos", "external_resources", "Enlaces citados en el Workbook + simulaciones de examen"),
    ProfileEntry("Favorites", null, "Próximamente"),
    ProfileEntry("Settings", null, "Próximamente")
)

@Composable
fun ProfileHubScreen(onNavigate: (String) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Profile") }) }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
            items(profileEntries) { entry ->
                Text(
                    text = if (entry.route != null) entry.label else "${entry.label} (próximamente)",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = entry.route != null) { entry.route?.let(onNavigate) }
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                )
                Text(
                    text = entry.description,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}
