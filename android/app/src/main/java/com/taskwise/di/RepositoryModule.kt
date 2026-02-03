package com.taskwise.di

import com.taskwise.data.local.dao.CategoryDao
import com.taskwise.data.local.dao.TaskDao
import com.taskwise.data.local.repository.TaskRepositoryImpl
import com.taskwise.domain.repository.TaskRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideTaskRepository(taskDao: TaskDao, categoryDao: CategoryDao): TaskRepository {
        return TaskRepositoryImpl(taskDao, categoryDao)
    }
}
