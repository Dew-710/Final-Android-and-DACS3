package com.example.finaltest.ui.viewmodel;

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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<AuthRepository> authRepoProvider;

  private ProfileViewModel_Factory(Provider<AuthRepository> authRepoProvider) {
    this.authRepoProvider = authRepoProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(authRepoProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<AuthRepository> authRepoProvider) {
    return new ProfileViewModel_Factory(authRepoProvider);
  }

  public static ProfileViewModel newInstance(AuthRepository authRepo) {
    return new ProfileViewModel(authRepo);
  }
}
