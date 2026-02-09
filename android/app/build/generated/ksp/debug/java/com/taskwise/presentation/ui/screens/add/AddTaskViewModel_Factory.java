package com.taskwise.presentation.ui.screens.add;

import androidx.lifecycle.SavedStateHandle;
import com.taskwise.domain.usecase.AddTaskUseCase;
import com.taskwise.domain.usecase.GetCategoriesUseCase;
import com.taskwise.domain.usecase.GetTaskTreeUseCase;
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
public final class AddTaskViewModel_Factory implements Factory<AddTaskViewModel> {
  private final Provider<AddTaskUseCase> addTaskUseCaseProvider;

  private final Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider;

  private final Provider<GetTaskTreeUseCase> getTaskTreeUseCaseProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public AddTaskViewModel_Factory(Provider<AddTaskUseCase> addTaskUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider,
      Provider<GetTaskTreeUseCase> getTaskTreeUseCaseProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.addTaskUseCaseProvider = addTaskUseCaseProvider;
    this.getCategoriesUseCaseProvider = getCategoriesUseCaseProvider;
    this.getTaskTreeUseCaseProvider = getTaskTreeUseCaseProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public AddTaskViewModel get() {
    return newInstance(addTaskUseCaseProvider.get(), getCategoriesUseCaseProvider.get(), getTaskTreeUseCaseProvider.get(), savedStateHandleProvider.get());
  }

  public static AddTaskViewModel_Factory create(Provider<AddTaskUseCase> addTaskUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider,
      Provider<GetTaskTreeUseCase> getTaskTreeUseCaseProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new AddTaskViewModel_Factory(addTaskUseCaseProvider, getCategoriesUseCaseProvider, getTaskTreeUseCaseProvider, savedStateHandleProvider);
  }

  public static AddTaskViewModel newInstance(AddTaskUseCase addTaskUseCase,
      GetCategoriesUseCase getCategoriesUseCase, GetTaskTreeUseCase getTaskTreeUseCase,
      SavedStateHandle savedStateHandle) {
    return new AddTaskViewModel(addTaskUseCase, getCategoriesUseCase, getTaskTreeUseCase, savedStateHandle);
  }
}
