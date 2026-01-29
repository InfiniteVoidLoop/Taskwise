package com.taskwise.data.local.repository

import com.taskwise.data.local.dao.TaskDao
import com.taskwise.domain.model.Category
import com.taskwise.domain.model.Task
import com.taskwise.domain.repository.TaskRepository
import com.taskwise.util.toDomain
import com.taskwise.util.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.*

class TaskRepositoryImpl(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> =
        taskDao.getAllTasks().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getTasksByCategory(category: Category): Flow<List<Task>> =
        taskDao.getTasksByCategory(category.key).map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getTasksForDate(dateMillis: Long): Flow<List<Task>> {
        val (startOfDay, endOfDay) = getDayRange(dateMillis)
        return taskDao.getTasksForDate(startOfDay, endOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getTasksByDueDate(dateMillis: Long): Flow<List<Task>> {
        val (startOfDay, endOfDay) = getDayRange(dateMillis)
        return taskDao.getTasksForDueDate(startOfDay, endOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getTasksByCompletion(completed: Boolean): Flow<List<Task>> =
        taskDao.getTasksByCompletion(completed).map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getTotalTaskCount(): Flow<Int> =
        taskDao.getTotalTaskCount()

    override fun getCompletedTaskCount(): Flow<Int> =
        taskDao.getCompletedTaskCount()

    override fun getCompletedTaskCountByCategory(category: Category): Flow<Int> =
        taskDao.getCompletedTaskCountByCategory(category.key)

    override suspend fun getTaskById(id: Long): Task? =
        taskDao.getTaskById(id)?.toDomain()

    override suspend fun addTask(task: Task): Long =
        taskDao.insertTask(task.toEntity())

    override suspend fun updateTask(task: Task) =
        taskDao.updateTask(task.toEntity())

    override suspend fun toggleTaskCompletion(id: Long, completed: Boolean) =
        taskDao.updateTaskCompletion(id, completed)

    override suspend fun deleteTask(id: Long) =
        taskDao.deleteTaskById(id)

    override suspend fun deleteAllCompletedTasks() =
        taskDao.deleteAllCompletedTasks()

    private fun getDayRange(dateMillis: Long): Pair<Long, Long> {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = dateMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val startOfDay = calendar.timeInMillis
        calendar.add(Calendar.DAY_OF_MONTH, 1)
        val endOfDay = calendar.timeInMillis
        return startOfDay to endOfDay
    }
}