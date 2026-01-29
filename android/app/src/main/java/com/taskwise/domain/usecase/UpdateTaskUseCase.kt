package com.taskwise.domain.usecase

import com.taskwise.domain.model.Task
import com.taskwise.domain.repository.TaskRepository

class UpdateTaskUseCase(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task) = repository.updateTask(task)
}