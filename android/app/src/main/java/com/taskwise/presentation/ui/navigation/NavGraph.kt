package com.taskwise.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.taskwise.presentation.ui.screens.add.AddTaskScreen
import com.taskwise.presentation.ui.screens.home.HomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToAddTask = { navController.navigate(Screen.AddTask.createRoute()) },
                onNavigateToEditTask = { taskId ->
                    navController.navigate(Screen.EditTask.createRoute(taskId))
                },
                onNavigateToCalendar = { navController.navigate(Screen.Calendar.route) },
                onNavigateToProgress = { navController.navigate(Screen.Progress.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.AddTask.route) { _ ->
            AddTaskScreen(
                onNavigateBack = { navController.popBackStack() },
                onTaskSaved = { navController.popBackStack() }
            )
        }
        composable(Screen.EditTask.route) {
            // TODO: AddEditTaskScreen will be implemented later
            androidx.compose.material3.Text("Edit Task Screen - Coming Soon")
        }
        composable(Screen.Calendar.route) {
            // TODO: CalendarScreen will be implemented later
            androidx.compose.material3.Text("Calendar Screen - Coming Soon")
        }
        composable(Screen.Progress.route) {
            // TODO: ProgressScreen will be implemented later
            androidx.compose.material3.Text("Progress Screen - Coming Soon")
        }
        composable(Screen.Settings.route) {
            // TODO: SettingsScreen will be implemented later
            androidx.compose.material3.Text("Settings Screen - Coming Soon")
        }
    }
}