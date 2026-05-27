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
public final class ObserveStaffUseCase_Factory implements Factory<ObserveStaffUseCase> {
  private final Provider<UserRoleRepository> repositoryProvider;

  public ObserveStaffUseCase_Factory(Provider<UserRoleRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ObserveStaffUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static ObserveStaffUseCase_Factory create(
      Provider<UserRoleRepository> repositoryProvider) {
    return new ObserveStaffUseCase_Factory(repositoryProvider);
  }

  public static ObserveStaffUseCase newInstance(UserRoleRepository repository) {
    return new ObserveStaffUseCase(repository);
  }
}
