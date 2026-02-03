package com.taskwise.data.local.seed

import com.taskwise.data.local.entity.CategoryEntity
import com.taskwise.domain.model.Category

object DefaultCategories {
    private val defaults = listOf(
        Category(id = 1, name = "Working", color = 0xFF2196F3, sortOrder = 1),
        Category(id = 2, name = "Learning", color = 0xFF9C27B0, sortOrder = 2),
        Category(id = 3, name = "Health", color = 0xFF4CAF50, sortOrder = 3),
        Category(id = 4, name = "Entertaining", color = 0xFFFF9800, sortOrder = 4),
        Category(id = 5, name = "Others", color = 0xFF607D8B, sortOrder = 5)
    )

    fun domain(): List<Category> = defaults

    fun entities(): List<CategoryEntity> = defaults.map { category ->
        CategoryEntity(
            id = category.id,
            name = category.name,
            color = category.color,
            sortOrder = category.sortOrder,
            isArchived = category.isArchived
        )
    }
}
