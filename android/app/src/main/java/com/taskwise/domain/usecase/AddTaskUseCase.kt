package com.taskwise.domain.usecase

import com.taskwise.domain.model.Task
import com.taskwise.domain.repository.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(private val repository: TaskRepository) {
    suspend operator fun invoke(task: Task): Long = repository.addTask(task)
}