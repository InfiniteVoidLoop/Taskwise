package com.taskwise.domain.model

import androidx.compose.ui.graphics.Color

enum class Category(val key: String, val displayName: String, val color: Color) {
    WORKING("working", "Working", Color(0xFF2196F3)),
    LEARNING("learning", "Learning", Color(0xFF9C27B0)),
    HEALTH("health", "Health", Color(0xFF4CAF50)),
    ENTERTAINING("entertaining", "Entertaining", Color(0xFFFF9800)),
    OTHERS("others", "Others", Color(0xFF607D8B));

    companion object {
        fun fromKey(key: String): Category {
            return values().find { it.key == key } ?: OTHERS
        }
    }
}