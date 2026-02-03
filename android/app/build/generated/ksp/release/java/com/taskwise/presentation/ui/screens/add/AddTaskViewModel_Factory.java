package com.taskwise.presentation.ui.screens.add;

import com.taskwise.domain.usecase.AddTaskUseCase;
import com.taskwise.domain.usecase.GetCategoriesUseCase;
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

  public AddTaskViewModel_Factory(Provider<AddTaskUseCase> addTaskUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider) {
    this.addTaskUseCaseProvider = addTaskUseCaseProvider;
    this.getCategoriesUseCaseProvider = getCategoriesUseCaseProvider;
  }

  @Override
  public AddTaskViewModel get() {
    return newInstance(addTaskUseCaseProvider.get(), getCategoriesUseCaseProvider.get());
  }

  public static AddTaskViewModel_Factory create(Provider<AddTaskUseCase> addTaskUseCaseProvider,
      Provider<GetCategoriesUseCase> getCategoriesUseCaseProvider) {
    return new AddTaskViewModel_Factory(addTaskUseCaseProvider, getCategoriesUseCaseProvider);
  }

  public static AddTaskViewModel newInstance(AddTaskUseCase addTaskUseCase,
      GetCategoriesUseCase getCategoriesUseCase) {
    return new AddTaskViewModel(addTaskUseCase, getCategoriesUseCase);
  }
}
