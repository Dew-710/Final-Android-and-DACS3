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
public final class GetAllReservationsUseCase_Factory implements Factory<GetAllReservationsUseCase> {
  private final Provider<FirebaseReservationRepository> repoProvider;

  private GetAllReservationsUseCase_Factory(Provider<FirebaseReservationRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetAllReservationsUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static GetAllReservationsUseCase_Factory create(
      Provider<FirebaseReservationRepository> repoProvider) {
    return new GetAllReservationsUseCase_Factory(repoProvider);
  }

  public static GetAllReservationsUseCase newInstance(FirebaseReservationRepository repo) {
    return new GetAllReservationsUseCase(repo);
  }
}
