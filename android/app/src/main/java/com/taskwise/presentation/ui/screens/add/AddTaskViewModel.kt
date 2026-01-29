package com.taskwise.presentation.ui.screens.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.domain.model.Category
import com.taskwise.domain.usecase.AddTaskUseCase
import com.taskwise.presentation.viewmodel.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddTaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddTaskUiState())
    val uiState: StateFlow<AddTaskUiState> = _uiState.asStateFlow()

    fun updateTitle(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun updateDescription(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun updateCategory(category: Category) {
        _uiState.value = _uiState.value.copy(category = category)
    }

    fun saveTask() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            try {
                val task = com.taskwise.domain.model.Task(
                    id = 0, // Will be auto-generated
                    title = _uiState.value.title,
                    description = _uiState.value.description,
                    category = _uiState.value.category,
                    createdAt = System.currentTimeMillis(),
                    isCompleted = false,
                    dueDate = null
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
}

data class AddTaskUiState(
    val title: String = "",
    val description: String = "",
    val category: Category = Category.OTHERS,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isSuccess: Boolean = false
)