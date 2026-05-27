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
public final class ObserveCategoriesUseCase_Factory implements Factory<ObserveCategoriesUseCase> {
  private final Provider<MenuRepository> repositoryProvider;

  public ObserveCategoriesUseCase_Factory(Provider<MenuRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveCategoriesUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveCategoriesUseCase_Factory create(
      Provider<MenuRepository> repositoryProvider) {
    return new ObserveCategoriesUseCase_Factory(repositoryProvider);
  }

  public static ObserveCategoriesUseCase newInstance(MenuRepository repository) {
    return new ObserveCategoriesUseCase(repository);
  }
}
