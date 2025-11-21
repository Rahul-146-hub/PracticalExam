package com.example.practicalexam.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.practicalexam.ui.screen.*
import com.example.practicalexam.ui.viewmodel.ConferenceViewModel

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Dashboard : Screen("dashboard")
    object Speakers : Screen("speakers")
    object Schedule : Screen("schedule")
    object Reviews : Screen("reviews")
    data class SpeakerDetail(val id: String = "{id}") : Screen("speaker_detail/{id}") {
        fun createRoute(id: String) = "speaker_detail/$id"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ConferenceViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onNavigateToDashboard = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                viewModel = viewModel,
                onNavigateToSpeakers = {
                    navController.navigate(Screen.Speakers.route)
                },
                onNavigateToSchedule = {
                    navController.navigate(Screen.Schedule.route)
                },
                onNavigateToReviews = {
                    navController.navigate(Screen.Reviews.route)
                },
                onNavigateToSpeakerDetail = { speakerId ->
                    navController.navigate(Screen.SpeakerDetail("").createRoute(speakerId))
                }
            )
        }
        
        composable(Screen.Speakers.route) {
            SpeakersScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onSpeakerClick = { speakerId ->
                    navController.navigate(Screen.SpeakerDetail("").createRoute(speakerId))
                }
            )
        }
        
        composable(Screen.Schedule.route) {
            ScheduleScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onSpeakerClick = { speakerId ->
                    navController.navigate(Screen.SpeakerDetail("").createRoute(speakerId))
                }
            )
        }
        
        composable(Screen.Reviews.route) {
            ReviewsScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(Screen.SpeakerDetail("").route) { backStackEntry ->
            val speakerId = backStackEntry.arguments?.getString("id") ?: ""
            SpeakerDetailScreen(
                speakerId = speakerId,
                viewModel = viewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

