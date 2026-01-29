package com.taskwise.presentation.ui.screens.home;

import com.taskwise.domain.usecase.DeleteTaskUseCase;
import com.taskwise.domain.usecase.GetTasksUseCase;
import com.taskwise.domain.usecase.ToggleTaskCompletionUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<GetTasksUseCase> getTasksUseCaseProvider;

  private final Provider<DeleteTaskUseCase> deleteTaskUseCaseProvider;

  private final Provider<ToggleTaskCompletionUseCase> toggleTaskCompletionUseCaseProvider;

  public HomeViewModel_Factory(Provider<GetTasksUseCase> getTasksUseCaseProvider,
      Provider<DeleteTaskUseCase> deleteTaskUseCaseProvider,
      Provider<ToggleTaskCompletionUseCase> toggleTaskCompletionUseCaseProvider) {
    this.getTasksUseCaseProvider = getTasksUseCaseProvider;
    this.deleteTaskUseCaseProvider = deleteTaskUseCaseProvider;
    this.toggleTaskCompletionUseCaseProvider = toggleTaskCompletionUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getTasksUseCaseProvider.get(), deleteTaskUseCaseProvider.get(), toggleTaskCompletionUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<GetTasksUseCase> getTasksUseCaseProvider,
      Provider<DeleteTaskUseCase> deleteTaskUseCaseProvider,
      Provider<ToggleTaskCompletionUseCase> toggleTaskCompletionUseCaseProvider) {
    return new HomeViewModel_Factory(getTasksUseCaseProvider, deleteTaskUseCaseProvider, toggleTaskCompletionUseCaseProvider);
  }

  public static HomeViewModel newInstance(GetTasksUseCase getTasksUseCase,
      DeleteTaskUseCase deleteTaskUseCase,
      ToggleTaskCompletionUseCase toggleTaskCompletionUseCase) {
    return new HomeViewModel(getTasksUseCase, deleteTaskUseCase, toggleTaskCompletionUseCase);
  }
}
