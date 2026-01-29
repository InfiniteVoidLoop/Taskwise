package com.taskwise.domain.usecase;

import com.taskwise.domain.repository.TaskRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class ToggleTaskCompletionUseCase_Factory implements Factory<ToggleTaskCompletionUseCase> {
  private final Provider<TaskRepository> repositoryProvider;

  public ToggleTaskCompletionUseCase_Factory(Provider<TaskRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ToggleTaskCompletionUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ToggleTaskCompletionUseCase_Factory create(
      Provider<TaskRepository> repositoryProvider) {
    return new ToggleTaskCompletionUseCase_Factory(repositoryProvider);
  }

  public static ToggleTaskCompletionUseCase newInstance(TaskRepository repository) {
    return new ToggleTaskCompletionUseCase(repository);
  }
}
