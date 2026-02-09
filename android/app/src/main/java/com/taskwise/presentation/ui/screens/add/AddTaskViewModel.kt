package com.taskwise.presentation.ui.screens.add

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.data.local.seed.DefaultCategories
import com.taskwise.domain.model.Category
import com.taskwise.domain.model.TaskTreeNode
import com.taskwise.domain.usecase.AddTaskUseCase
import com.taskwise.domain.usecase.GetCategoriesUseCase
import com.taskwise.domain.usecase.GetTaskTreeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddTaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getTaskTreeUseCase: GetTaskTreeUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddTaskUiState())
    val uiState: StateFlow<AddTaskUiState> = _uiState.asStateFlow()

    init {
        val initialParentId = savedStateHandle.get<Long>("parentId")?.takeIf { it > 0 }
        if (initialParentId != null) {
            _uiState.value = _uiState.value.copy(parentId = initialParentId)
        }
        observeCategories()
        observeTaskTree()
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
                val task = com.taskwise.domain.model.Task(
                    id = 0, // Will be auto-generated
                    title = _uiState.value.title,
                    description = _uiState.value.description,
                    createdAt = System.currentTimeMillis(),
                    updatedAt = System.currentTimeMillis(),
                    category = _uiState.value.category,
                    isCompleted = false,
                    completedAt = null,
                    dueDate = _uiState.value.dueDate,
                    parentId = _uiState.value.parentId,
                    sortOrder = _uiState.value.sortOrder
                )
                addTaskUseCase(task)
                _uiState.value = _uiState.value.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to save task"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun reset() {
        _uiState.value = AddTaskUiState()
    }

    private fun observeTaskTree() {
        viewModelScope.launch {
            getTaskTreeUseCase().collect { tree ->
                val options = flattenParentOptions(tree)
                val selectedParentId = _uiState.value.parentId
                    ?.takeIf { id -> options.any { it.id == id } }
                _uiState.value = _uiState.value.copy(
                    parentOptions = options,
                    parentId = selectedParentId
                )
            }
        }
    }

    private fun flattenParentOptions(tree: List<TaskTreeNode>): List<ParentOption> {
        val options = mutableListOf<ParentOption>()

        fun traverse(nodes: List<TaskTreeNode>, depth: Int) {
            nodes.forEach { node ->
                options.add(ParentOption(id = node.task.id, title = node.task.title, depth = depth))
                traverse(node.children, depth + 1)
            }
        }

        traverse(tree, 0)
        return options
    }
}

data class AddTaskUiState(
    val title: String = "",
    val description: String = "",
    val category: Category = DefaultCategories.domain().first(),
    val categories: List<Category> = DefaultCategories.domain(),
    val parentId: Long? = null,
    val parentOptions: List<ParentOption> = emptyList(),
    val sortOrder: Int = 0,
    val dueDate: Long? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)

data class ParentOption(
    val id: Long,
    val title: String,
    val depth: Int
)
