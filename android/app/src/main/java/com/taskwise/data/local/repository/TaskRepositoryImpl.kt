package com.taskwise.data.local.repository

import com.taskwise.data.local.dao.CategoryDao
import com.taskwise.data.local.dao.TaskDao
import com.taskwise.domain.model.Category
import com.taskwise.domain.model.DailyLog
import com.taskwise.domain.model.Task
import com.taskwise.domain.repository.TaskRepository
import com.taskwise.util.toDomain
import com.taskwise.util.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.util.*

class TaskRepositoryImpl(
    private val taskDao: TaskDao,
    private val categoryDao: CategoryDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> =
        taskDao.getAllTasks().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getRootTasks(): Flow<List<Task>> =
        taskDao.getRootTasks().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getChildTasks(parentId: Long): Flow<List<Task>> =
        taskDao.getChildTasks(parentId).map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getTasksByCategory(categoryId: Long): Flow<List<Task>> =
        taskDao.getTasksByCategory(categoryId).map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getTasksCreatedForDate(dateMillis: Long): Flow<List<Task>> {
        val (startOfDay, endOfDay) = getDayRange(dateMillis)
        return taskDao.getTasksCreatedForDate(startOfDay, endOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getTasksCompletedForDate(dateMillis: Long): Flow<List<Task>> {
        val (startOfDay, endOfDay) = getDayRange(dateMillis)
        return taskDao.getTasksCompletedForDate(startOfDay, endOfDay).map { entities ->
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

    override fun getCompletedTaskCountByCategory(categoryId: Long): Flow<Int> =
        taskDao.getCompletedTaskCountByCategory(categoryId)

    override suspend fun getTaskById(id: Long): Task? =
        taskDao.getTaskById(id)?.toDomain()

    override suspend fun addTask(task: Task): Long =
        taskDao.insertTask(task.toEntity())

    override suspend fun updateTask(task: Task) =
        taskDao.updateTask(task.toEntity())

    override suspend fun toggleTaskCompletion(id: Long, completed: Boolean) =
        taskDao.updateTaskCompletion(id, completed, if (completed) System.currentTimeMillis() else null)

    override suspend fun deleteTask(id: Long) =
        taskDao.deleteTaskById(id)

    override suspend fun deleteAllCompletedTasks() =
        taskDao.deleteAllCompletedTasks()

    override fun getActiveCategories(): Flow<List<Category>> =
        categoryDao.getActiveCategories().map { entities ->
            entities.map { it.toDomain() }
        }

    override fun getAllCategories(): Flow<List<Category>> =
        categoryDao.getAllCategories().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getCategoryById(id: Long): Category? =
        categoryDao.getCategoryById(id)?.toDomain()

    override suspend fun addCategory(category: Category): Long =
        categoryDao.insertCategory(category.toEntity())

    override suspend fun updateCategory(category: Category) =
        categoryDao.updateCategory(category.toEntity())

    override suspend fun archiveCategory(id: Long, archived: Boolean) =
        categoryDao.updateCategoryArchived(id, archived)

    override fun getDailyLog(dateMillis: Long): Flow<DailyLog> {
        val createdFlow = getTasksCreatedForDate(dateMillis)
        val completedFlow = getTasksCompletedForDate(dateMillis)
        return combine(createdFlow, completedFlow) { created, completed ->
            DailyLog(dateMillis = dateMillis, createdTasks = created, completedTasks = completed)
        }
    }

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
