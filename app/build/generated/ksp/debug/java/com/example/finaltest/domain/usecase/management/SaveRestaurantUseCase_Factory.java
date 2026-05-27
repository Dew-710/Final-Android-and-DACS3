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
public final class SaveRestaurantUseCase_Factory implements Factory<SaveRestaurantUseCase> {
  private final Provider<RestaurantRepository> repositoryProvider;

  public SaveRestaurantUseCase_Factory(Provider<RestaurantRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveRestaurantUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SaveRestaurantUseCase_Factory create(
      Provider<RestaurantRepository> repositoryProvider) {
    return new SaveRestaurantUseCase_Factory(repositoryProvider);
  }

  public static SaveRestaurantUseCase newInstance(RestaurantRepository repository) {
    return new SaveRestaurantUseCase(repository);
  }
}
