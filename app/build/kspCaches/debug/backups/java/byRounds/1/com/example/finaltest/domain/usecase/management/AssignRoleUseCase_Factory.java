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
public final class AssignRoleUseCase_Factory implements Factory<AssignRoleUseCase> {
  private final Provider<UserRoleRepository> repositoryProvider;

  public AssignRoleUseCase_Factory(Provider<UserRoleRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AssignRoleUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static AssignRoleUseCase_Factory create(Provider<UserRoleRepository> repositoryProvider) {
    return new AssignRoleUseCase_Factory(repositoryProvider);
  }

  public static AssignRoleUseCase newInstance(UserRoleRepository repository) {
    return new AssignRoleUseCase(repository);
  }
}
