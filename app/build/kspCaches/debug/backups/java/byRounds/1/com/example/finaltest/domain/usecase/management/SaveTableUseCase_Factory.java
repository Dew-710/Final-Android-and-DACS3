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
public final class SaveTableUseCase_Factory implements Factory<SaveTableUseCase> {
  private final Provider<TableRepository> repositoryProvider;

  public SaveTableUseCase_Factory(Provider<TableRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveTableUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SaveTableUseCase_Factory create(Provider<TableRepository> repositoryProvider) {
    return new SaveTableUseCase_Factory(repositoryProvider);
  }

  public static SaveTableUseCase newInstance(TableRepository repository) {
    return new SaveTableUseCase(repository);
  }
}
