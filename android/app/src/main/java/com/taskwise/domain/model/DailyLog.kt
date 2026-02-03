package com.taskwise.domain.model

data class DailyLog(
    val dateMillis: Long,
    val createdTasks: List<Task>,
    val completedTasks: List<Task>
)
