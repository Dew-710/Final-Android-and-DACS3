package com.example.finaltest.domain.usecase.management;

import com.example.finaltest.domain.repository.RestaurantRepository;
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
public final class ObserveRestaurantUseCase_Factory implements Factory<ObserveRestaurantUseCase> {
  private final Provider<RestaurantRepository> repositoryProvider;

  public ObserveRestaurantUseCase_Factory(Provider<RestaurantRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveRestaurantUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveRestaurantUseCase_Factory create(
      Provider<RestaurantRepository> repositoryProvider) {
    return new ObserveRestaurantUseCase_Factory(repositoryProvider);
  }

  public static ObserveRestaurantUseCase newInstance(RestaurantRepository repository) {
    return new ObserveRestaurantUseCase(repository);
  }
}
