package com.taskwise.presentation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.taskwise.presentation.ui.screens.add.AddTaskScreen
import com.taskwise.presentation.ui.screens.categories.ManageCategoriesScreen
import com.taskwise.presentation.ui.screens.date.TasksByDateScreen
import com.taskwise.presentation.ui.screens.daily.DailyLogScreen
import com.taskwise.presentation.ui.screens.edit.EditTaskScreen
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
                onNavigateToAddTask = { parentId ->
                    navController.navigate(Screen.AddTask.createRoute(parentId = parentId))
                },
                onNavigateToEditTask = { taskId ->
                    navController.navigate(Screen.EditTask.createRoute(taskId))
                },
                onNavigateToDailyLog = { dateMillis ->
                    navController.navigate(Screen.DailyLog.createRoute(dateMillis))
                },
                onNavigateToTasksByDate = { dateMillis ->
                    navController.navigate(Screen.TasksByDate.createRoute(dateMillis))
                },
                onNavigateToCategories = { navController.navigate(Screen.Categories.route) }
            )
        }
        composable(
            route = Screen.AddTask.route,
            arguments = listOf(
                navArgument("date") {
                    type = NavType.LongType
                    defaultValue = -1L
                },
                navArgument("parentId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { _ ->
            AddTaskScreen(
                onNavigateBack = { navController.popBackStack() },
                onTaskSaved = { navController.popBackStack() }
            )
        }
        composable(Screen.EditTask.route) {
            EditTaskScreen(
                onNavigateBack = { navController.popBackStack() },
                onTaskSaved = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.DailyLog.route,
            arguments = listOf(
                navArgument("date") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val dateArg = backStackEntry.arguments?.getLong("date") ?: -1L
            DailyLogScreen(
                onNavigateBack = { navController.popBackStack() },
                initialDateMillis = dateArg.takeIf { it != -1L }
            )
        }
        composable(
            route = Screen.TasksByDate.route,
            arguments = listOf(
                navArgument("date") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val dateArg = backStackEntry.arguments?.getLong("date") ?: -1L
            TasksByDateScreen(
                onNavigateBack = { navController.popBackStack() },
                initialDateMillis = dateArg.takeIf { it != -1L }
            )
        }
        composable(Screen.Categories.route) {
            ManageCategoriesScreen(
                onNavigateBack = { navController.popBackStack() }
            )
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
