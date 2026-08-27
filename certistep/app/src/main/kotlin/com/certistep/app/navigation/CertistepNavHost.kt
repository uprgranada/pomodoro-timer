package com.certistep.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.certistep.core.model.SkillType
import com.certistep.feature.achievements.AchievementsRoute
import com.certistep.feature.games.FlashBattleRoute
import com.certistep.feature.games.GamesListRoute
import com.certistep.feature.grammar.GrammarDetailRoute
import com.certistep.feature.grammar.GrammarListRoute
import com.certistep.feature.grammar.GrammarPracticeListRoute
import com.certistep.feature.grammar.GrammarQuizRoute
import com.certistep.feature.home.HomeRoute
import com.certistep.feature.listening.ListeningListRoute
import com.certistep.feature.listening.ListeningPlayerRoute
import com.certistep.feature.mistakes.MistakesRoute
import com.certistep.feature.mockexam.MockExamRoute
import com.certistep.feature.reading.ReadingListRoute
import com.certistep.feature.reading.ReadingModeScreen
import com.certistep.feature.reading.ReadingPlayerRoute
import com.certistep.feature.speaking.SpeakingCoachRoute
import com.certistep.feature.speaking.SpeakingListRoute
import com.certistep.feature.speaking.SpeakingPromptListRoute
import com.certistep.feature.statistics.StatisticsRoute
import com.certistep.feature.studyplan.StudyPlanRoute
import com.certistep.feature.vocabulary.FlashcardsRoute
import com.certistep.feature.vocabulary.VocabularyListRoute
import com.certistep.feature.writing.WritingEditorRoute
import com.certistep.feature.writing.WritingHistoryRoute
import com.certistep.feature.writing.WritingListRoute
import com.certistep.feature.writing.WritingPromptListRoute
import com.certistep.feature.writing.WritingResourcesRoute

private sealed class BottomDestination(val route: String, val label: String) {
    data object Home : BottomDestination("home", "Home")
    data object Practice : BottomDestination("practice_hub", "Practice")
    data object Games : BottomDestination("games_list", "Games")
    data object Progress : BottomDestination("progress_hub", "Progress")
    data object Profile : BottomDestination("profile_hub", "Profile")
}

private val bottomDestinations = listOf(
    BottomDestination.Home,
    BottomDestination.Practice,
    BottomDestination.Games,
    BottomDestination.Progress,
    BottomDestination.Profile
)

@Composable
fun CertistepNavHost() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            val backStackEntry by navController.currentBackStackEntryAsState()
            val currentDestination = backStackEntry?.destination

            NavigationBar {
                bottomDestinations.forEach { destination ->
                    val selected = currentDestination?.hierarchy?.any { it.route == destination.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(iconFor(destination), contentDescription = destination.label) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = BottomDestination.Home.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(BottomDestination.Home.route) {
                HomeRoute(
                    onQuickSession = { navController.navigate(BottomDestination.Practice.route) },
                    onFullMock = { navController.navigate("mock_exam") },
                    onContinueTraining = { navController.navigate(BottomDestination.Practice.route) },
                    onReviewMistakes = { navController.navigate("mistakes") },
                    onSkillClick = { skill ->
                        if (skill == SkillType.CORE) {
                            navController.navigate("grammar_list")
                        } else {
                            navController.navigate(BottomDestination.Practice.route)
                        }
                    }
                )
            }

            composable(BottomDestination.Practice.route) {
                PracticeHubScreen(onNavigate = { route -> navController.navigate(route) })
            }

            composable("grammar_list") {
                GrammarListRoute(onTopicClick = { topicId -> navController.navigate("grammar_detail/$topicId") })
            }
            composable(
                "grammar_detail/{topicId}",
                arguments = listOf(navArgument("topicId") { type = NavType.LongType })
            ) {
                GrammarDetailRoute(
                    onBack = { navController.popBackStack() },
                    onPractice = { navController.navigate("grammar_practice_list") }
                )
            }
            composable("grammar_practice_list") {
                GrammarPracticeListRoute(onExerciseClick = { exerciseId -> navController.navigate("grammar_quiz/$exerciseId") })
            }
            composable(
                "grammar_quiz/{exerciseId}",
                arguments = listOf(navArgument("exerciseId") { type = NavType.LongType })
            ) {
                GrammarQuizRoute(onFinish = { navController.popBackStack("grammar_list", inclusive = false) })
            }

            composable("vocabulary_list") {
                VocabularyListRoute(onCategoryClick = { categoryId -> navController.navigate("flashcards/$categoryId") })
            }
            composable(
                "flashcards/{categoryId}",
                arguments = listOf(navArgument("categoryId") { type = NavType.LongType })
            ) {
                FlashcardsRoute(onFinish = { navController.popBackStack() })
            }

            composable("games_list") {
                GamesListRoute(onGameClick = { gameId ->
                    if (gameId == "flash_battle") navController.navigate("flash_battle")
                })
            }
            composable("flash_battle") {
                FlashBattleRoute(onFinish = { navController.popBackStack() })
            }

            composable("mistakes") {
                MistakesRoute()
            }

            composable("reading_list") {
                ReadingListRoute(onExerciseClick = { exerciseId -> navController.navigate("reading_mode/$exerciseId") })
            }
            composable(
                "reading_mode/{exerciseId}",
                arguments = listOf(navArgument("exerciseId") { type = NavType.LongType })
            ) { backStackEntry ->
                val exerciseId = backStackEntry.arguments?.getLong("exerciseId")
                ReadingModeScreen(onModeSelected = { mode ->
                    navController.navigate("reading_player/$exerciseId/${mode.name}")
                })
            }
            composable(
                "reading_player/{exerciseId}/{mode}",
                arguments = listOf(
                    navArgument("exerciseId") { type = NavType.LongType },
                    navArgument("mode") { type = NavType.StringType }
                )
            ) {
                ReadingPlayerRoute(onFinish = { navController.popBackStack("reading_list", inclusive = false) })
            }

            composable("writing_list") {
                WritingListRoute(
                    onExerciseClick = { exerciseId -> navController.navigate("writing_prompt_list/$exerciseId") },
                    onHistoryClick = { navController.navigate("writing_history") }
                )
            }
            composable(
                "writing_prompt_list/{exerciseId}",
                arguments = listOf(navArgument("exerciseId") { type = NavType.LongType })
            ) {
                WritingPromptListRoute(onPromptClick = { questionId -> navController.navigate("writing_editor/$questionId") })
            }
            composable(
                "writing_editor/{questionId}",
                arguments = listOf(navArgument("questionId") { type = NavType.LongType })
            ) {
                WritingEditorRoute(onOpenResources = { navController.navigate("writing_resources") })
            }
            composable("writing_resources") {
                WritingResourcesRoute()
            }
            composable("writing_history") {
                WritingHistoryRoute()
            }

            composable("speaking_list") {
                SpeakingListRoute(onExerciseClick = { exerciseId -> navController.navigate("speaking_prompt_list/$exerciseId") })
            }
            composable(
                "speaking_prompt_list/{exerciseId}",
                arguments = listOf(navArgument("exerciseId") { type = NavType.LongType })
            ) {
                SpeakingPromptListRoute(onPromptClick = { questionId -> navController.navigate("speaking_coach/$questionId") })
            }
            composable(
                "speaking_coach/{questionId}",
                arguments = listOf(navArgument("questionId") { type = NavType.LongType })
            ) {
                SpeakingCoachRoute()
            }

            composable("listening_list") {
                ListeningListRoute(onExerciseClick = { exerciseId -> navController.navigate("listening_player/$exerciseId") })
            }
            composable(
                "listening_player/{exerciseId}",
                arguments = listOf(navArgument("exerciseId") { type = NavType.LongType })
            ) {
                ListeningPlayerRoute(onFinish = { navController.popBackStack() })
            }

            composable("mock_exam") {
                MockExamRoute(onFinish = { navController.popBackStack() })
            }

            composable(BottomDestination.Progress.route) {
                ProgressHubScreen(onNavigate = { route -> navController.navigate(route) })
            }
            composable("statistics") {
                StatisticsRoute()
            }
            composable("study_plan") {
                StudyPlanRoute()
            }

            composable(BottomDestination.Profile.route) {
                ProfileHubScreen(onNavigate = { route -> navController.navigate(route) })
            }
            composable("achievements") {
                AchievementsRoute()
            }
            composable("external_resources") {
                ExternalResourcesRoute()
            }
        }
    }
}

private fun iconFor(destination: BottomDestination) = when (destination) {
    BottomDestination.Home -> Icons.Filled.Home
    BottomDestination.Practice -> Icons.AutoMirrored.Filled.TrendingUp
    BottomDestination.Games -> Icons.Filled.SportsEsports
    BottomDestination.Progress -> Icons.Filled.EmojiEvents
    BottomDestination.Profile -> Icons.Filled.Person
}
