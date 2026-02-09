package com.taskwise.domain.usecase

import com.taskwise.domain.model.Task
import com.taskwise.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksByDueDateUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(dateMillis: Long): Flow<List<Task>> =
        repository.getTasksByDueDate(dateMillis)
}
