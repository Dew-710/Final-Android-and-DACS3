package com.example.finaltest.domain.usecase.auth;

import com.example.finaltest.domain.repository.AuthRepository;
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
public final class ObserveAuthStateUseCase_Factory implements Factory<ObserveAuthStateUseCase> {
  private final Provider<AuthRepository> repositoryProvider;

  public ObserveAuthStateUseCase_Factory(Provider<AuthRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveAuthStateUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveAuthStateUseCase_Factory create(
      Provider<AuthRepository> repositoryProvider) {
    return new ObserveAuthStateUseCase_Factory(repositoryProvider);
  }

  public static ObserveAuthStateUseCase newInstance(AuthRepository repository) {
    return new ObserveAuthStateUseCase(repository);
  }
}
