package com.example.finaltest.domain.usecase.management;

import com.example.finaltest.domain.repository.UserRoleRepository;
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
public final class CheckPermissionUseCase_Factory implements Factory<CheckPermissionUseCase> {
  private final Provider<UserRoleRepository> repositoryProvider;

  public CheckPermissionUseCase_Factory(Provider<UserRoleRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CheckPermissionUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static CheckPermissionUseCase_Factory create(
      Provider<UserRoleRepository> repositoryProvider) {
    return new CheckPermissionUseCase_Factory(repositoryProvider);
  }

  public static CheckPermissionUseCase newInstance(UserRoleRepository repository) {
    return new CheckPermissionUseCase(repository);
  }
}
