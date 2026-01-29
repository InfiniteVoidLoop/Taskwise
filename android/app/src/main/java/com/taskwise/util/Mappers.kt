package com.taskwise.util

import com.taskwise.data.local.entity.TaskEntity
import com.taskwise.domain.model.Task
import com.taskwise.domain.model.Category

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        description = description,
        createdAt = createdAt,
        category = Category.fromKey(category),
        isCompleted = isCompleted,
        dueDate = dueDate
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        description = description,
        createdAt = createdAt,
        category = category.key,
        isCompleted = isCompleted,
        dueDate = dueDate
    )
}