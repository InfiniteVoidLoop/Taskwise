package com.taskwise.domain.repository

import com.taskwise.domain.model.Task
import com.taskwise.domain.model.Category
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    fun getTasksByCategory(category: Category): Flow<List<Task>>
    fun getTasksForDate(dateMillis: Long): Flow<List<Task>>
    fun getTasksByDueDate(dateMillis: Long): Flow<List<Task>>
    fun getTasksByCompletion(completed: Boolean): Flow<List<Task>>
    fun getTotalTaskCount(): Flow<Int>
    fun getCompletedTaskCount(): Flow<Int>
    fun getCompletedTaskCountByCategory(category: Category): Flow<Int>
    suspend fun getTaskById(id: Long): Task?
    suspend fun addTask(task: Task): Long
    suspend fun updateTask(task: Task)
    suspend fun toggleTaskCompletion(id: Long, completed: Boolean)
    suspend fun deleteTask(id: Long)
    suspend fun deleteAllCompletedTasks()
}