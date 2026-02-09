package com.taskwise.domain.model

data class Category(
    val id: Long,
    val name: String,
    val color: Long,
    val sortOrder: Int = 0,
    val isArchived: Boolean = false
)
