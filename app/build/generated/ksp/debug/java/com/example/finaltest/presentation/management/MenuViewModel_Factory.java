package com.example.finaltest.presentation.management;

import com.example.finaltest.domain.usecase.management.ObserveCategoriesUseCase;
import com.example.finaltest.domain.usecase.management.ObserveMenuUseCase;
import com.example.finaltest.domain.usecase.management.SaveCategoryUseCase;
import com.example.finaltest.domain.usecase.management.SaveMenuItemUseCase;
import com.example.finaltest.domain.usecase.management.SetDishAvailabilityUseCase;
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
    "KotlinInternalInJava",
    "cast"
})
public final class MenuViewModel_Factory implements Factory<MenuViewModel> {
  private final Provider<ObserveMenuUseCase> observeMenuProvider;

  private final Provider<ObserveCategoriesUseCase> observeCategoriesProvider;

  private final Provider<SaveCategoryUseCase> saveCategoryProvider;

  private final Provider<SaveMenuItemUseCase> saveMenuItemProvider;

  private final Provider<SetDishAvailabilityUseCase> setDishAvailabilityProvider;

  public MenuViewModel_Factory(Provider<ObserveMenuUseCase> observeMenuProvider,
      Provider<ObserveCategoriesUseCase> observeCategoriesProvider,
      Provider<SaveCategoryUseCase> saveCategoryProvider,
      Provider<SaveMenuItemUseCase> saveMenuItemProvider,
      Provider<SetDishAvailabilityUseCase> setDishAvailabilityProvider) {
    this.observeMenuProvider = observeMenuProvider;
    this.observeCategoriesProvider = observeCategoriesProvider;
    this.saveCategoryProvider = saveCategoryProvider;
    this.saveMenuItemProvider = saveMenuItemProvider;
    this.setDishAvailabilityProvider = setDishAvailabilityProvider;
  }

  @Override
  public MenuViewModel get() {
    return newInstance(observeMenuProvider.get(), observeCategoriesProvider.get(), saveCategoryProvider.get(), saveMenuItemProvider.get(), setDishAvailabilityProvider.get());
  }

  public static MenuViewModel_Factory create(Provider<ObserveMenuUseCase> observeMenuProvider,
      Provider<ObserveCategoriesUseCase> observeCategoriesProvider,
      Provider<SaveCategoryUseCase> saveCategoryProvider,
      Provider<SaveMenuItemUseCase> saveMenuItemProvider,
      Provider<SetDishAvailabilityUseCase> setDishAvailabilityProvider) {
    return new MenuViewModel_Factory(observeMenuProvider, observeCategoriesProvider, saveCategoryProvider, saveMenuItemProvider, setDishAvailabilityProvider);
  }

  public static MenuViewModel newInstance(ObserveMenuUseCase observeMenu,
      ObserveCategoriesUseCase observeCategories, SaveCategoryUseCase saveCategory,
      SaveMenuItemUseCase saveMenuItem, SetDishAvailabilityUseCase setDishAvailability) {
    return new MenuViewModel(observeMenu, observeCategories, saveCategory, saveMenuItem, setDishAvailability);
  }
}
