package com.taskwise.di;

import com.taskwise.data.local.dao.CategoryDao;
import com.taskwise.data.local.dao.TaskDao;
import com.taskwise.domain.repository.TaskRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class RepositoryModule_ProvideTaskRepositoryFactory implements Factory<TaskRepository> {
  private final Provider<TaskDao> taskDaoProvider;

  private final Provider<CategoryDao> categoryDaoProvider;

  public RepositoryModule_ProvideTaskRepositoryFactory(Provider<TaskDao> taskDaoProvider,
      Provider<CategoryDao> categoryDaoProvider) {
    this.taskDaoProvider = taskDaoProvider;
    this.categoryDaoProvider = categoryDaoProvider;
  }

  @Override
  public TaskRepository get() {
    return provideTaskRepository(taskDaoProvider.get(), categoryDaoProvider.get());
  }

  public static RepositoryModule_ProvideTaskRepositoryFactory create(
      Provider<TaskDao> taskDaoProvider, Provider<CategoryDao> categoryDaoProvider) {
    return new RepositoryModule_ProvideTaskRepositoryFactory(taskDaoProvider, categoryDaoProvider);
  }

  public static TaskRepository provideTaskRepository(TaskDao taskDao, CategoryDao categoryDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideTaskRepository(taskDao, categoryDao));
  }
}
