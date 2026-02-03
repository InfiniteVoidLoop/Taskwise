package com.taskwise.presentation.ui.navigation

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object AddTask : Screen("add_task?date={date}&parentId={parentId}") {
        fun createRoute(date: Long? = null, parentId: Long? = null): String {
            val dateParam = date?.let { "date=$it" }
            val parentParam = parentId?.let { "parentId=$it" }
            val params = listOfNotNull(dateParam, parentParam).joinToString("&")
            return if (params.isBlank()) "add_task" else "add_task?$params"
        }
    }
    data object EditTask : Screen("edit_task/{taskId}") {
        fun createRoute(taskId: Long) = "edit_task/$taskId"
    }
    data object DailyLog : Screen("daily_log?date={date}") {
        fun createRoute(date: Long? = null): String =
            if (date != null) "daily_log?date=$date" else "daily_log"
    }
    data object TasksByDate : Screen("tasks_by_date?date={date}") {
        fun createRoute(date: Long? = null): String =
            if (date != null) "tasks_by_date?date=$date" else "tasks_by_date"
    }
    data object Categories : Screen("categories")
    data object Calendar : Screen("calendar")
    data object Progress : Screen("progress")
    data object Settings : Screen("settings")
}
