package com.taskwise.presentation.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object AddTask : Screen("add_task?date={date}") {
        fun createRoute(date: Long? = null): String =
            if (date != null) "add_task?date=$date" else "add_task"
    }
    data object EditTask : Screen("edit_task/{taskId}") {
        fun createRoute(taskId: Long) = "edit_task/$taskId"
    }
    data object Calendar : Screen("calendar")
    data object Progress : Screen("progress")
    data object Settings : Screen("settings")
}