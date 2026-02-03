package com.taskwise.util

import com.taskwise.data.local.entity.CategoryEntity
import com.taskwise.data.local.entity.TaskEntity
import com.taskwise.data.local.entity.TaskWithCategory
import com.taskwise.domain.model.Category
import com.taskwise.domain.model.Task

fun TaskWithCategory.toDomain(): Task {
    val safeCategory = category?.toDomain()
        ?: Category(id = 0, name = "Uncategorized", color = 0xFF607D8B, sortOrder = 0)
    return Task(
        id = task.id,
        title = task.title,
        description = task.description,
        createdAt = task.createdAt,
        updatedAt = task.updatedAt,
        category = safeCategory,
        isCompleted = task.isCompleted,
        completedAt = task.completedAt,
        dueDate = task.dueDate,
        parentId = task.parentId,
        sortOrder = task.sortOrder
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        description = description,
        createdAt = createdAt,
        updatedAt = updatedAt,
        categoryId = category.id,
        isCompleted = isCompleted,
        completedAt = completedAt,
        dueDate = dueDate,
        parentId = parentId,
        sortOrder = sortOrder
    )
}

fun CategoryEntity.toDomain(): Category {
    return Category(
        id = id,
        name = name,
        color = color,
        sortOrder = sortOrder,
        isArchived = isArchived
    )
}

fun Category.toEntity(): CategoryEntity {
    return CategoryEntity(
        id = id,
        name = name,
        color = color,
        sortOrder = sortOrder,
        isArchived = isArchived
    )
}
