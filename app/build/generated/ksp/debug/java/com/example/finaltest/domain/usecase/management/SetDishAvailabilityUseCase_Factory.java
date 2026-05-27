package com.example.finaltest.domain.usecase.management;

import com.example.finaltest.domain.repository.MenuRepository;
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
public final class SetDishAvailabilityUseCase_Factory implements Factory<SetDishAvailabilityUseCase> {
  private final Provider<MenuRepository> repositoryProvider;

  public SetDishAvailabilityUseCase_Factory(Provider<MenuRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SetDishAvailabilityUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SetDishAvailabilityUseCase_Factory create(
      Provider<MenuRepository> repositoryProvider) {
    return new SetDishAvailabilityUseCase_Factory(repositoryProvider);
  }

  public static SetDishAvailabilityUseCase newInstance(MenuRepository repository) {
    return new SetDishAvailabilityUseCase(repository);
  }
}
