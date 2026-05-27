package com.example.finaltest.domain.usecase.reservation;

import com.example.finaltest.data.repository.FirebaseReservationRepository;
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
public final class CreateReservationUseCase_Factory implements Factory<CreateReservationUseCase> {
  private final Provider<FirebaseReservationRepository> repoProvider;

  private CreateReservationUseCase_Factory(Provider<FirebaseReservationRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public CreateReservationUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static CreateReservationUseCase_Factory create(
      Provider<FirebaseReservationRepository> repoProvider) {
    return new CreateReservationUseCase_Factory(repoProvider);
  }

  public static CreateReservationUseCase newInstance(FirebaseReservationRepository repo) {
    return new CreateReservationUseCase(repo);
  }
}
