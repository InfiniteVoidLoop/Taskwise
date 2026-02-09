package com.taskwise.domain.model

data class TaskTreeNode(
    val task: Task,
    val children: List<TaskTreeNode> = emptyList()
)
