package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.domain.usecase.menu.GetMenuUseCase;
import com.example.finaltest.domain.usecase.menu.SearchFoodUseCase;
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
public final class FoodViewModel_Factory implements Factory<FoodViewModel> {
  private final Provider<GetMenuUseCase> getMenuUseCaseProvider;

  private final Provider<SearchFoodUseCase> searchFoodUseCaseProvider;

  private FoodViewModel_Factory(Provider<GetMenuUseCase> getMenuUseCaseProvider,
      Provider<SearchFoodUseCase> searchFoodUseCaseProvider) {
    this.getMenuUseCaseProvider = getMenuUseCaseProvider;
    this.searchFoodUseCaseProvider = searchFoodUseCaseProvider;
  }

  @Override
  public FoodViewModel get() {
    return newInstance(getMenuUseCaseProvider.get(), searchFoodUseCaseProvider.get());
  }

  public static FoodViewModel_Factory create(Provider<GetMenuUseCase> getMenuUseCaseProvider,
      Provider<SearchFoodUseCase> searchFoodUseCaseProvider) {
    return new FoodViewModel_Factory(getMenuUseCaseProvider, searchFoodUseCaseProvider);
  }

  public static FoodViewModel newInstance(GetMenuUseCase getMenuUseCase,
      SearchFoodUseCase searchFoodUseCase) {
    return new FoodViewModel(getMenuUseCase, searchFoodUseCase);
  }
}
