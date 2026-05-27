package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.domain.usecase.menu.GetMenuUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class MenuViewModel_Factory implements Factory<MenuViewModel> {
  private final Provider<GetMenuUseCase> getMenuUseCaseProvider;

  private MenuViewModel_Factory(Provider<GetMenuUseCase> getMenuUseCaseProvider) {
    this.getMenuUseCaseProvider = getMenuUseCaseProvider;
  }

  @Override
  public MenuViewModel get() {
    return newInstance(getMenuUseCaseProvider.get());
  }

  public static MenuViewModel_Factory create(Provider<GetMenuUseCase> getMenuUseCaseProvider) {
    return new MenuViewModel_Factory(getMenuUseCaseProvider);
  }

  public static MenuViewModel newInstance(GetMenuUseCase getMenuUseCase) {
    return new MenuViewModel(getMenuUseCase);
  }
}
