package com.taskwise.domain.usecase

import com.taskwise.domain.repository.TaskRepository
import javax.inject.Inject

class ArchiveCategoryUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: Long, archived: Boolean = true) =
        repository.archiveCategory(id, archived)
}
