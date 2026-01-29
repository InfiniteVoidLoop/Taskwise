package com.taskwise.presentation.ui.screens.add;

import com.taskwise.domain.usecase.AddTaskUseCase;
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

  public AddTaskViewModel_Factory(Provider<AddTaskUseCase> addTaskUseCaseProvider) {
    this.addTaskUseCaseProvider = addTaskUseCaseProvider;
  }

  @Override
  public AddTaskViewModel get() {
    return newInstance(addTaskUseCaseProvider.get());
  }

  public static AddTaskViewModel_Factory create(Provider<AddTaskUseCase> addTaskUseCaseProvider) {
    return new AddTaskViewModel_Factory(addTaskUseCaseProvider);
  }

  public static AddTaskViewModel newInstance(AddTaskUseCase addTaskUseCase) {
    return new AddTaskViewModel(addTaskUseCase);
  }
}
