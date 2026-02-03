package com.taskwise.domain.usecase

import com.taskwise.domain.model.Category
import com.taskwise.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(includeArchived: Boolean = false): Flow<List<Category>> {
        return if (includeArchived) repository.getAllCategories() else repository.getActiveCategories()
    }
}
