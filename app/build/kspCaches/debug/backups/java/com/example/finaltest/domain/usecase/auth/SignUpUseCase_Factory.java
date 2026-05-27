package com.example.finaltest.domain.usecase.auth;

import com.example.finaltest.data.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class SignUpUseCase_Factory implements Factory<SignUpUseCase> {
  private final Provider<AuthRepository> repoProvider;

  private SignUpUseCase_Factory(Provider<AuthRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public SignUpUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static SignUpUseCase_Factory create(Provider<AuthRepository> repoProvider) {
    return new SignUpUseCase_Factory(repoProvider);
  }

  public static SignUpUseCase newInstance(AuthRepository repo) {
    return new SignUpUseCase(repo);
  }
}
