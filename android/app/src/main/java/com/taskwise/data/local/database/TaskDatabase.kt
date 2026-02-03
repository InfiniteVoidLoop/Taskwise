package com.taskwise.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.taskwise.data.local.dao.CategoryDao
import com.taskwise.data.local.dao.TaskDao
import com.taskwise.data.local.entity.CategoryEntity
import com.taskwise.data.local.entity.TaskEntity

@Database(
    entities = [TaskEntity::class, CategoryEntity::class],
    version = 3,
    exportSchema = false
)
abstract class TaskDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun categoryDao(): CategoryDao
}
