package com.taskwise.presentation.ui.screens.date

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.domain.model.Task
import com.taskwise.domain.usecase.GetTasksByDueDateUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class)
class TasksByDateViewModel @Inject constructor(
    private val getTasksByDueDateUseCase: GetTasksByDueDateUseCase
) : ViewModel() {

    private val selectedDate = MutableStateFlow(startOfDay(System.currentTimeMillis()))
    private val _state = MutableStateFlow(TasksByDateUiState(dateMillis = selectedDate.value))
    val state: StateFlow<TasksByDateUiState> = _state.asStateFlow()

    init {
        observeTasks()
    }

    private fun observeTasks() {
        viewModelScope.launch {
            selectedDate.flatMapLatest { date ->
                _state.update { it.copy(isLoading = true, dateMillis = date) }
                getTasksByDueDateUseCase(date)
            }.collect { tasks ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        tasks = tasks,
                        error = null
                    )
                }
            }
        }
    }

    fun goToPreviousDay() {
        selectedDate.value = startOfDay(addDays(selectedDate.value, -1))
    }

    fun goToNextDay() {
        selectedDate.value = startOfDay(addDays(selectedDate.value, 1))
    }

    fun setDate(dateMillis: Long) {
        selectedDate.value = startOfDay(dateMillis)
    }

    private fun startOfDay(timeMillis: Long): Long {
        val calendar = Calendar.getInstance().apply {
            timeInMillis = timeMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return calendar.timeInMillis
    }

    private fun addDays(timeMillis: Long, delta: Int): Long {
        val calendar = Calendar.getInstance().apply { timeInMillis = timeMillis }
        calendar.add(Calendar.DAY_OF_MONTH, delta)
        return calendar.timeInMillis
    }
}

data class TasksByDateUiState(
    val dateMillis: Long,
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
