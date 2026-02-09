package com.taskwise.presentation.ui.screens.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.data.local.seed.DefaultCategories
import com.taskwise.domain.model.Category
import com.taskwise.domain.model.Task
import com.taskwise.domain.model.TaskTreeNode
import com.taskwise.domain.usecase.GetCategoriesUseCase
import com.taskwise.domain.usecase.GetTaskByIdUseCase
import com.taskwise.domain.usecase.GetTaskTreeUseCase
import com.taskwise.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditTaskViewModel @Inject constructor(
    private val getTaskByIdUseCase: GetTaskByIdUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getTaskTreeUseCase: GetTaskTreeUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val taskId: Long = savedStateHandle["taskId"] ?: 0L

    private val _uiState = MutableStateFlow(EditTaskUiState())
    val uiState: StateFlow<EditTaskUiState> = _uiState.asStateFlow()

    init {
        loadTask()
        observeCategories()
        observeTaskTree()
    }

    private fun loadTask() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val task = getTaskByIdUseCase(taskId)
            if (task == null) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Task not found"
                )
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    taskId = task.id,
                    title = task.title,
                    description = task.description,
                    category = task.category,
                    createdAt = task.createdAt,
                    isCompleted = task.isCompleted,
                    completedAt = task.completedAt,
                    dueDate = task.dueDate,
                    parentId = task.parentId,
                    sortOrder = task.sortOrder
                )
            }
        }
    }

    fun updateTitle(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun updateDescription(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun updateCategory(category: Category) {
        _uiState.value = _uiState.value.copy(category = category)
    }

    fun updateParentId(parentId: Long?) {
        _uiState.value = _uiState.value.copy(parentId = parentId)
    }

    fun updateDueDate(dueDate: Long?) {
        _uiState.value = _uiState.value.copy(dueDate = dueDate)
    }

    fun saveTask() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val task = Task(
                    id = _uiState.value.taskId,
                    title = _uiState.value.title,
                    description = _uiState.value.description,
                    createdAt = _uiState.value.createdAt,
                    updatedAt = System.currentTimeMillis(),
                    category = _uiState.value.category,
                    isCompleted = _uiState.value.isCompleted,
                    completedAt = _uiState.value.completedAt,
                    dueDate = _uiState.value.dueDate,
                    parentId = _uiState.value.parentId,
                    sortOrder = _uiState.value.sortOrder
                )
                updateTaskUseCase(task)
                _uiState.value = _uiState.value.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to update task"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    private fun observeCategories() {
        viewModelScope.launch {
            getCategoriesUseCase().collect { categories ->
                val updatedCategory = categories.firstOrNull { it.id == _uiState.value.category.id }
                    ?: categories.firstOrNull()
                    ?: _uiState.value.category
                _uiState.value = _uiState.value.copy(
                    categories = categories,
                    category = updatedCategory
                )
            }
        }
    }

    private fun observeTaskTree() {
        viewModelScope.launch {
            getTaskTreeUseCase().collect { tree ->
                val excluded = collectExcludedIds(tree, taskId)
                val options = flattenParentOptions(tree, excluded)
                val selectedParentId = _uiState.value.parentId
                    ?.takeIf { id -> options.any { it.id == id } }
                _uiState.value = _uiState.value.copy(
                    parentOptions = options,
                    parentId = selectedParentId
                )
            }
        }
    }

    private fun collectExcludedIds(tree: List<TaskTreeNode>, rootId: Long): Set<Long> {
        val root = findNode(tree, rootId) ?: return setOf(rootId)
        val excluded = mutableSetOf<Long>()

        fun traverse(node: TaskTreeNode) {
            excluded.add(node.task.id)
            node.children.forEach { traverse(it) }
        }

        traverse(root)
        return excluded
    }

    private fun findNode(nodes: List<TaskTreeNode>, targetId: Long): TaskTreeNode? {
        nodes.forEach { node ->
            if (node.task.id == targetId) return node
            val child = findNode(node.children, targetId)
            if (child != null) return child
        }
        return null
    }

    private fun flattenParentOptions(
        tree: List<TaskTreeNode>,
        excludedIds: Set<Long>
    ): List<ParentOption> {
        val options = mutableListOf<ParentOption>()

        fun traverse(nodes: List<TaskTreeNode>, depth: Int) {
            nodes.forEach { node ->
                if (excludedIds.contains(node.task.id)) return@forEach
                options.add(ParentOption(id = node.task.id, title = node.task.title, depth = depth))
                traverse(node.children, depth + 1)
            }
        }

        traverse(tree, 0)
        return options
    }
}

data class EditTaskUiState(
    val taskId: Long = 0,
    val title: String = "",
    val description: String = "",
    val category: Category = DefaultCategories.domain().first(),
    val categories: List<Category> = DefaultCategories.domain(),
    val createdAt: Long = 0,
    val isCompleted: Boolean = false,
    val completedAt: Long? = null,
    val dueDate: Long? = null,
    val parentId: Long? = null,
    val parentOptions: List<ParentOption> = emptyList(),
    val sortOrder: Int = 0,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

data class ParentOption(
    val id: Long,
    val title: String,
    val depth: Int
)
