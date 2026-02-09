package com.taskwise.domain.repository

import com.taskwise.domain.model.Category
import com.taskwise.domain.model.DailyLog
import com.taskwise.domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    fun getAllTasks(): Flow<List<Task>>
    fun getRootTasks(): Flow<List<Task>>
    fun getChildTasks(parentId: Long): Flow<List<Task>>
    fun getTasksByCategory(categoryId: Long): Flow<List<Task>>
    fun getTasksCreatedForDate(dateMillis: Long): Flow<List<Task>>
    fun getTasksCompletedForDate(dateMillis: Long): Flow<List<Task>>
    fun getTasksByDueDate(dateMillis: Long): Flow<List<Task>>
    fun getTasksByCompletion(completed: Boolean): Flow<List<Task>>
    fun getTotalTaskCount(): Flow<Int>
    fun getCompletedTaskCount(): Flow<Int>
    fun getCompletedTaskCountByCategory(categoryId: Long): Flow<Int>
    suspend fun getTaskById(id: Long): Task?
    suspend fun addTask(task: Task): Long
    suspend fun updateTask(task: Task)
    suspend fun toggleTaskCompletion(id: Long, completed: Boolean)
    suspend fun deleteTask(id: Long)
    suspend fun deleteAllCompletedTasks()

    fun getActiveCategories(): Flow<List<Category>>
    fun getAllCategories(): Flow<List<Category>>
    suspend fun getCategoryById(id: Long): Category?
    suspend fun addCategory(category: Category): Long
    suspend fun updateCategory(category: Category)
    suspend fun archiveCategory(id: Long, archived: Boolean)

    fun getDailyLog(dateMillis: Long): Flow<DailyLog>
}
