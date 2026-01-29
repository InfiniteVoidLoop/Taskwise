package com.taskwise.domain.model

data class Task(
    val id: Long,
    val title: String,
    val description: String,
    val createdAt: Long,
    val category: Category,
    val isCompleted: Boolean,
    val dueDate: Long? = null
)