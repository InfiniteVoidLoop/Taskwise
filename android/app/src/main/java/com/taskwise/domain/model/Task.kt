package com.taskwise.domain.model

data class Task(
    val id: Long,
    val title: String,
    val description: String,
    val createdAt: Long,
    val updatedAt: Long,
    val category: Category,
    val isCompleted: Boolean,
    val completedAt: Long? = null,
    val dueDate: Long? = null,
    val parentId: Long? = null,
    val sortOrder: Int = 0
)
