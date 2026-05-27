package com.example.finaltest.presentation.management;

import com.example.finaltest.domain.usecase.management.ObserveRestaurantUseCase;
import com.example.finaltest.domain.usecase.management.SaveRestaurantUseCase;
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
public final class RestaurantViewModel_Factory implements Factory<RestaurantViewModel> {
  private final Provider<ObserveRestaurantUseCase> observeRestaurantProvider;

  private final Provider<SaveRestaurantUseCase> saveRestaurantProvider;

  public RestaurantViewModel_Factory(Provider<ObserveRestaurantUseCase> observeRestaurantProvider,
      Provider<SaveRestaurantUseCase> saveRestaurantProvider) {
    this.observeRestaurantProvider = observeRestaurantProvider;
    this.saveRestaurantProvider = saveRestaurantProvider;
  }

  @Override
  public RestaurantViewModel get() {
    return newInstance(observeRestaurantProvider.get(), saveRestaurantProvider.get());
  }

  public static RestaurantViewModel_Factory create(
      Provider<ObserveRestaurantUseCase> observeRestaurantProvider,
      Provider<SaveRestaurantUseCase> saveRestaurantProvider) {
    return new RestaurantViewModel_Factory(observeRestaurantProvider, saveRestaurantProvider);
  }

  public static RestaurantViewModel newInstance(ObserveRestaurantUseCase observeRestaurant,
      SaveRestaurantUseCase saveRestaurant) {
    return new RestaurantViewModel(observeRestaurant, saveRestaurant);
  }
}
