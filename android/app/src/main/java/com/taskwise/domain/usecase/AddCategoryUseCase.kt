package com.taskwise.domain.usecase

import com.taskwise.domain.model.Category
import com.taskwise.domain.repository.TaskRepository
import javax.inject.Inject

class AddCategoryUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(category: Category): Long = repository.addCategory(category)
}
