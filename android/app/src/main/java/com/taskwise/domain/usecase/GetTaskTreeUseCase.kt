package com.taskwise.domain.usecase

import com.taskwise.domain.model.Task
import com.taskwise.domain.model.TaskTreeNode
import com.taskwise.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetTaskTreeUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(): Flow<List<TaskTreeNode>> = repository.getAllTasks().map { tasks ->
        buildTree(tasks)
    }

    private fun buildTree(tasks: List<Task>): List<TaskTreeNode> {
        if (tasks.isEmpty()) return emptyList()
        val sortedTasks = tasks.sortedWith(
            compareBy<Task> { it.sortOrder }.thenByDescending { it.createdAt }
        )
        val byParent = sortedTasks.groupBy { it.parentId }

        fun buildChildren(parentId: Long?): List<TaskTreeNode> {
            return byParent[parentId].orEmpty().map { task ->
                TaskTreeNode(
                    task = task,
                    children = buildChildren(task.id)
                )
            }
        }

        return buildChildren(null)
    }
}
