package com.taskwise.presentation.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.domain.model.Task
import com.taskwise.domain.model.TaskTreeNode
import com.taskwise.domain.usecase.DeleteTaskUseCase
import com.taskwise.domain.usecase.GetTaskTreeUseCase
import com.taskwise.domain.usecase.ToggleTaskCompletionUseCase
import com.taskwise.presentation.ui.components.tree.TaskTreeItemUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTaskTreeUseCase: GetTaskTreeUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val toggleTaskCompletionUseCase: ToggleTaskCompletionUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeUiState())
    val state: StateFlow<HomeUiState> = _state.asStateFlow()
    private val expandedTaskIds = MutableStateFlow<Set<Long>>(emptySet())
    private val selectedTaskId = MutableStateFlow<Long?>(null)
    private var latestTaskMap: Map<Long, Task> = emptyMap()

    init {
        observeTaskTree()
    }

    private fun observeTaskTree() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            combine(getTaskTreeUseCase(), expandedTaskIds, selectedTaskId) { tree, expanded, selectedId ->
                val taskList = flattenTasks(tree)
                val taskMap = taskList.associateBy { it.id }
                latestTaskMap = taskMap

                val safeSelectedId = ensureValidSelection(tree, taskMap, selectedId)
                val selectedTask = safeSelectedId?.let { taskMap[it] }
                val breadcrumb = if (safeSelectedId != null) {
                    buildBreadcrumb(safeSelectedId, taskMap)
                } else {
                    emptyList()
                }
                val dueDates = buildDueDateSummary(taskList)

                val items = flattenTree(tree, expanded)

                HomeUiState(
                    treeItems = items,
                    selectedTaskId = safeSelectedId,
                    selectedTask = selectedTask,
                    breadcrumb = breadcrumb,
                    dueDates = dueDates,
                    isLoading = false,
                    error = null
                )
            }.collect { updated ->
                _state.update { it.copy(
                    treeItems = updated.treeItems,
                    selectedTaskId = updated.selectedTaskId,
                    selectedTask = updated.selectedTask,
                    breadcrumb = updated.breadcrumb,
                    dueDates = updated.dueDates,
                    isLoading = updated.isLoading,
                    error = updated.error
                ) }
            }
        }
    }

    fun toggleTaskCompletion(taskId: Long, completed: Boolean) {
        viewModelScope.launch {
            try {
                toggleTaskCompletionUseCase(taskId, completed)
            } catch (e: Exception) {
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    fun deleteTask(taskId: Long) {
        viewModelScope.launch {
            try {
                deleteTaskUseCase(taskId)
            } catch (e: Exception) {
                _state.update { it.copy(error = e.message) }
            }
        }
    }

    fun clearError() {
        _state.update { it.copy(error = null) }
    }

    fun toggleExpanded(taskId: Long) {
        expandedTaskIds.update { current ->
            if (current.contains(taskId)) current - taskId else current + taskId
        }
    }

    fun selectTask(taskId: Long) {
        selectedTaskId.value = taskId
        expandParents(taskId)
    }

    private fun expandParents(taskId: Long) {
        val parents = mutableSetOf<Long>()
        var currentId: Long? = latestTaskMap[taskId]?.parentId
        while (currentId != null) {
            parents.add(currentId)
            currentId = latestTaskMap[currentId]?.parentId
        }
        if (parents.isNotEmpty()) {
            expandedTaskIds.update { it + parents }
        }
    }

    private fun ensureValidSelection(
        tree: List<TaskTreeNode>,
        taskMap: Map<Long, Task>,
        selectedId: Long?
    ): Long? {
        if (selectedId != null && taskMap.containsKey(selectedId)) return selectedId
        val fallback = tree.firstOrNull()?.task?.id
        if (selectedId != fallback) {
            selectedTaskId.value = fallback
        }
        return fallback
    }

    private fun buildBreadcrumb(selectedId: Long, taskMap: Map<Long, Task>): List<Task> {
        val path = mutableListOf<Task>()
        val visited = mutableSetOf<Long>()
        var currentId: Long? = selectedId
        while (currentId != null) {
            val task = taskMap[currentId] ?: break
            if (!visited.add(task.id)) break
            path.add(task)
            currentId = task.parentId
        }
        return path.reversed()
    }

    private fun flattenTree(tree: List<TaskTreeNode>, expanded: Set<Long>): List<TaskTreeItemUi> {
        val items = mutableListOf<TaskTreeItemUi>()

        fun traverse(nodes: List<TaskTreeNode>, depth: Int) {
            nodes.forEach { node ->
                val hasChildren = node.children.isNotEmpty()
                val isExpanded = expanded.contains(node.task.id)
                items.add(
                    TaskTreeItemUi(
                        task = node.task,
                        depth = depth,
                        isExpanded = isExpanded,
                        hasChildren = hasChildren
                    )
                )
                if (hasChildren && isExpanded) {
                    traverse(node.children, depth + 1)
                }
            }
        }

        traverse(tree, 0)
        return items
    }

    private fun flattenTasks(tree: List<TaskTreeNode>): List<Task> {
        val tasks = mutableListOf<Task>()

        fun traverse(nodes: List<TaskTreeNode>) {
            nodes.forEach { node ->
                tasks.add(node.task)
                traverse(node.children)
            }
        }

        traverse(tree)
        return tasks
    }

    private fun buildDueDateSummary(tasks: List<Task>): Map<LocalDate, Int> {
        if (tasks.isEmpty()) return emptyMap()
        val zone = ZoneId.systemDefault()
        return tasks.mapNotNull { task ->
            task.dueDate?.let { Instant.ofEpochMilli(it).atZone(zone).toLocalDate() }
        }.groupingBy { it }.eachCount()
    }
}

data class HomeUiState(
    val treeItems: List<TaskTreeItemUi> = emptyList(),
    val selectedTaskId: Long? = null,
    val selectedTask: Task? = null,
    val breadcrumb: List<Task> = emptyList(),
    val dueDates: Map<LocalDate, Int> = emptyMap(),
    val isLoading: Boolean = false,
    val error: String? = null
)
