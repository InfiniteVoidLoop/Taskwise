package com.taskwise.di;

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

  public RepositoryModule_ProvideTaskRepositoryFactory(Provider<TaskDao> taskDaoProvider) {
    this.taskDaoProvider = taskDaoProvider;
  }

  @Override
  public TaskRepository get() {
    return provideTaskRepository(taskDaoProvider.get());
  }

  public static RepositoryModule_ProvideTaskRepositoryFactory create(
      Provider<TaskDao> taskDaoProvider) {
    return new RepositoryModule_ProvideTaskRepositoryFactory(taskDaoProvider);
  }

  public static TaskRepository provideTaskRepository(TaskDao taskDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideTaskRepository(taskDao));
  }
}
