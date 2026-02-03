package com.taskwise.presentation.ui.screens.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.domain.model.Category
import com.taskwise.domain.usecase.AddCategoryUseCase
import com.taskwise.domain.usecase.ArchiveCategoryUseCase
import com.taskwise.domain.usecase.GetCategoriesUseCase
import com.taskwise.domain.usecase.UpdateCategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ManageCategoriesViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val addCategoryUseCase: AddCategoryUseCase,
    private val updateCategoryUseCase: UpdateCategoryUseCase,
    private val archiveCategoryUseCase: ArchiveCategoryUseCase
) : ViewModel() {

    private val showArchived = MutableStateFlow(false)
    private val _uiState = MutableStateFlow(ManageCategoriesUiState())
    val uiState: StateFlow<ManageCategoriesUiState> = _uiState.asStateFlow()

    init {
        observeCategories()
    }

    private fun observeCategories() {
        viewModelScope.launch {
            showArchived.flatMapLatest { includeArchived ->
                _uiState.update { it.copy(isLoading = true, showArchived = includeArchived) }
                getCategoriesUseCase(includeArchived)
            }.collect { categories ->
                _uiState.update {
                    it.copy(
                        categories = categories,
                        isLoading = false,
                        error = null
                    )
                }
            }
        }
    }

    fun toggleShowArchived() {
        showArchived.value = !showArchived.value
    }

    fun addCategory(name: String, color: Long) {
        viewModelScope.launch {
            if (name.isBlank()) {
                _uiState.update { it.copy(error = "Category name is required") }
                return@launch
            }
            try {
                addCategoryUseCase(
                    Category(id = 0, name = name.trim(), color = color, sortOrder = 0)
                )
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to add category") }
            }
        }
    }

    fun updateCategory(category: Category) {
        viewModelScope.launch {
            if (category.name.isBlank()) {
                _uiState.update { it.copy(error = "Category name is required") }
                return@launch
            }
            try {
                updateCategoryUseCase(category.copy(name = category.name.trim()))
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to update category") }
            }
        }
    }

    fun setArchived(categoryId: Long, archived: Boolean) {
        viewModelScope.launch {
            try {
                archiveCategoryUseCase(categoryId, archived)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = e.message ?: "Failed to update category") }
            }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}

data class ManageCategoriesUiState(
    val categories: List<Category> = emptyList(),
    val showArchived: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)
