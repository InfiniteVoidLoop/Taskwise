package com.taskwise.domain.usecase

import com.taskwise.domain.repository.TaskRepository
import javax.inject.Inject

class ToggleTaskCompletionUseCase @Inject constructor(private val repository: TaskRepository) {
    suspend operator fun invoke(id: Long, completed: Boolean) =
        repository.toggleTaskCompletion(id, completed)
}