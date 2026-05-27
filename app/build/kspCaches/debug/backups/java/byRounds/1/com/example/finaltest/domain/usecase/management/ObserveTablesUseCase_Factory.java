package com.example.finaltest.domain.usecase.management;

import com.example.finaltest.domain.repository.TableRepository;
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
public final class ObserveTablesUseCase_Factory implements Factory<ObserveTablesUseCase> {
  private final Provider<TableRepository> repositoryProvider;

  public ObserveTablesUseCase_Factory(Provider<TableRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveTablesUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveTablesUseCase_Factory create(Provider<TableRepository> repositoryProvider) {
    return new ObserveTablesUseCase_Factory(repositoryProvider);
  }

  public static ObserveTablesUseCase newInstance(TableRepository repository) {
    return new ObserveTablesUseCase(repository);
  }
}
