package com.taskwise.presentation.ui.screens.daily

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.taskwise.domain.model.Task
import com.taskwise.domain.usecase.GetDailyLogUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject
import kotlinx.coroutines.ExperimentalCoroutinesApi

@HiltViewModel
@OptIn(ExperimentalCoroutinesApi::class)
class DailyLogViewModel @Inject constructor(
    private val getDailyLogUseCase: GetDailyLogUseCase
) : ViewModel() {

    private val selectedDate = MutableStateFlow(startOfDay(System.currentTimeMillis()))
    private val _state = MutableStateFlow(DailyLogUiState(dateMillis = selectedDate.value))
    val state: StateFlow<DailyLogUiState> = _state.asStateFlow()

    init {
        observeDailyLog()
    }

    private fun observeDailyLog() {
        viewModelScope.launch {
            selectedDate.flatMapLatest { date ->
                _state.update { it.copy(isLoading = true, dateMillis = date) }
                getDailyLogUseCase(date)
            }.collect { log ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        createdTasks = log.createdTasks,
                        completedTasks = log.completedTasks,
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

data class DailyLogUiState(
    val dateMillis: Long,
    val createdTasks: List<Task> = emptyList(),
    val completedTasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
