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
public final class UpdateTableStatusUseCase_Factory implements Factory<UpdateTableStatusUseCase> {
  private final Provider<TableRepository> repositoryProvider;

  public UpdateTableStatusUseCase_Factory(Provider<TableRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public UpdateTableStatusUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static UpdateTableStatusUseCase_Factory create(
      Provider<TableRepository> repositoryProvider) {
    return new UpdateTableStatusUseCase_Factory(repositoryProvider);
  }

  public static UpdateTableStatusUseCase newInstance(TableRepository repository) {
    return new UpdateTableStatusUseCase(repository);
  }
}
