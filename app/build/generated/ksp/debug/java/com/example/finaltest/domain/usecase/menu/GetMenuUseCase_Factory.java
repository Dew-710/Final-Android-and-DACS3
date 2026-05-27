package com.example.finaltest.domain.usecase.menu;

import com.example.finaltest.data.repository.FoodRepository;
import com.example.finaltest.data.repository.MenuRepository;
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
public final class GetMenuUseCase_Factory implements Factory<GetMenuUseCase> {
  private final Provider<MenuRepository> menuRepoProvider;

  private final Provider<FoodRepository> foodRepoProvider;

  private GetMenuUseCase_Factory(Provider<MenuRepository> menuRepoProvider,
      Provider<FoodRepository> foodRepoProvider) {
    this.menuRepoProvider = menuRepoProvider;
    this.foodRepoProvider = foodRepoProvider;
  }

  @Override
  public GetMenuUseCase get() {
    return newInstance(menuRepoProvider.get(), foodRepoProvider.get());
  }

  public static GetMenuUseCase_Factory create(Provider<MenuRepository> menuRepoProvider,
      Provider<FoodRepository> foodRepoProvider) {
    return new GetMenuUseCase_Factory(menuRepoProvider, foodRepoProvider);
  }

  public static GetMenuUseCase newInstance(MenuRepository menuRepo, FoodRepository foodRepo) {
    return new GetMenuUseCase(menuRepo, foodRepo);
  }
}
