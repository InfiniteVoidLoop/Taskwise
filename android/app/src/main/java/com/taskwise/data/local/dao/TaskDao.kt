package com.taskwise.data.local.dao

import androidx.room.*
import androidx.room.Transaction
import com.taskwise.data.local.entity.TaskEntity
import com.taskwise.data.local.entity.TaskWithCategory
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    // Queries
    @Transaction
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<TaskWithCategory>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE parentId IS NULL ORDER BY sortOrder ASC, createdAt DESC")
    fun getRootTasks(): Flow<List<TaskWithCategory>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE parentId = :parentId ORDER BY sortOrder ASC, createdAt DESC")
    fun getChildTasks(parentId: Long): Flow<List<TaskWithCategory>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Long): TaskWithCategory?

    @Transaction
    @Query("SELECT * FROM tasks WHERE categoryId = :categoryId ORDER BY createdAt DESC")
    fun getTasksByCategory(categoryId: Long): Flow<List<TaskWithCategory>>

    @Transaction
    @Query("SELECT * FROM tasks WHERE isCompleted = :completed ORDER BY createdAt DESC")
    fun getTasksByCompletion(completed: Boolean): Flow<List<TaskWithCategory>>

    @Query("SELECT COUNT(*) FROM tasks")
    fun getTotalTaskCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE isCompleted = 1")
    fun getCompletedTaskCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM tasks WHERE categoryId = :categoryId AND isCompleted = 1")
    fun getCompletedTaskCountByCategory(categoryId: Long): Flow<Int>

    @Transaction
    @Query(
        """
        SELECT * FROM tasks
        WHERE createdAt >= :startOfDay AND createdAt < :endOfDay
        ORDER BY createdAt DESC
        """
    )
    fun getTasksCreatedForDate(startOfDay: Long, endOfDay: Long): Flow<List<TaskWithCategory>>

    @Transaction
    @Query(
        """
        SELECT * FROM tasks
        WHERE completedAt >= :startOfDay AND completedAt < :endOfDay
        ORDER BY completedAt DESC
        """
    )
    fun getTasksCompletedForDate(startOfDay: Long, endOfDay: Long): Flow<List<TaskWithCategory>>

    @Transaction
    @Query(
        """
        SELECT * FROM tasks
        WHERE dueDate >= :startOfDay AND dueDate < :endOfDay
        ORDER BY createdAt DESC
        """
    )
    fun getTasksForDueDate(startOfDay: Long, endOfDay: Long): Flow<List<TaskWithCategory>>

    // CRUD Operations
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Update
    suspend fun updateTask(task: TaskEntity)

    @Query("UPDATE tasks SET isCompleted = :completed, completedAt = :completedAt WHERE id = :id")
    suspend fun updateTaskCompletion(id: Long, completed: Boolean, completedAt: Long?)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: Long)

    @Query("DELETE FROM tasks WHERE isCompleted = 1")
    suspend fun deleteAllCompletedTasks()
}
