package com.taskwise.presentation.ui.screens.home;

import com.taskwise.domain.usecase.DeleteTaskUseCase;
import com.taskwise.domain.usecase.GetTaskTreeUseCase;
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
  private final Provider<GetTaskTreeUseCase> getTaskTreeUseCaseProvider;

  private final Provider<DeleteTaskUseCase> deleteTaskUseCaseProvider;

  private final Provider<ToggleTaskCompletionUseCase> toggleTaskCompletionUseCaseProvider;

  public HomeViewModel_Factory(Provider<GetTaskTreeUseCase> getTaskTreeUseCaseProvider,
      Provider<DeleteTaskUseCase> deleteTaskUseCaseProvider,
      Provider<ToggleTaskCompletionUseCase> toggleTaskCompletionUseCaseProvider) {
    this.getTaskTreeUseCaseProvider = getTaskTreeUseCaseProvider;
    this.deleteTaskUseCaseProvider = deleteTaskUseCaseProvider;
    this.toggleTaskCompletionUseCaseProvider = toggleTaskCompletionUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(getTaskTreeUseCaseProvider.get(), deleteTaskUseCaseProvider.get(), toggleTaskCompletionUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<GetTaskTreeUseCase> getTaskTreeUseCaseProvider,
      Provider<DeleteTaskUseCase> deleteTaskUseCaseProvider,
      Provider<ToggleTaskCompletionUseCase> toggleTaskCompletionUseCaseProvider) {
    return new HomeViewModel_Factory(getTaskTreeUseCaseProvider, deleteTaskUseCaseProvider, toggleTaskCompletionUseCaseProvider);
  }

  public static HomeViewModel newInstance(GetTaskTreeUseCase getTaskTreeUseCase,
      DeleteTaskUseCase deleteTaskUseCase,
      ToggleTaskCompletionUseCase toggleTaskCompletionUseCase) {
    return new HomeViewModel(getTaskTreeUseCase, deleteTaskUseCase, toggleTaskCompletionUseCase);
  }
}
