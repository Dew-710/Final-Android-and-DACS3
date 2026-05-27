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
public final class ObserveMenuUseCase_Factory implements Factory<ObserveMenuUseCase> {
  private final Provider<MenuRepository> repositoryProvider;

  public ObserveMenuUseCase_Factory(Provider<MenuRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveMenuUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveMenuUseCase_Factory create(Provider<MenuRepository> repositoryProvider) {
    return new ObserveMenuUseCase_Factory(repositoryProvider);
  }

  public static ObserveMenuUseCase newInstance(MenuRepository repository) {
    return new ObserveMenuUseCase(repository);
  }
}
