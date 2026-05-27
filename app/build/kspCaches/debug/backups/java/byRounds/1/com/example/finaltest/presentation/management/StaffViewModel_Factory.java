package com.example.finaltest.presentation.management;

import com.example.finaltest.domain.usecase.management.AssignRoleUseCase;
import com.example.finaltest.domain.usecase.management.ObserveStaffUseCase;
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
public final class StaffViewModel_Factory implements Factory<StaffViewModel> {
  private final Provider<ObserveStaffUseCase> observeStaffProvider;

  private final Provider<AssignRoleUseCase> assignRoleProvider;

  public StaffViewModel_Factory(Provider<ObserveStaffUseCase> observeStaffProvider,
      Provider<AssignRoleUseCase> assignRoleProvider) {
    this.observeStaffProvider = observeStaffProvider;
    this.assignRoleProvider = assignRoleProvider;
  }

  @Override
  public StaffViewModel get() {
    return newInstance(observeStaffProvider.get(), assignRoleProvider.get());
  }

  public static StaffViewModel_Factory create(Provider<ObserveStaffUseCase> observeStaffProvider,
      Provider<AssignRoleUseCase> assignRoleProvider) {
    return new StaffViewModel_Factory(observeStaffProvider, assignRoleProvider);
  }

  public static StaffViewModel newInstance(ObserveStaffUseCase observeStaff,
      AssignRoleUseCase assignRole) {
    return new StaffViewModel(observeStaff, assignRole);
  }
}
