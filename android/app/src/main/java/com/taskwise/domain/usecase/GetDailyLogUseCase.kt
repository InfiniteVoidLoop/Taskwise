package com.taskwise.domain.usecase

import com.taskwise.domain.model.DailyLog
import com.taskwise.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetDailyLogUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(dateMillis: Long): Flow<DailyLog> = repository.getDailyLog(dateMillis)
}
