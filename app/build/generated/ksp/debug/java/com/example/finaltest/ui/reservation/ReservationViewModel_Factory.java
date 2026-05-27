package com.example.finaltest.ui.reservation;

import com.example.finaltest.data.repository.FirebaseReservationRepository;
import com.example.finaltest.data.repository.FirebaseTableRepository;
import com.example.finaltest.data.service.DatabaseSeeder;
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
public final class ReservationViewModel_Factory implements Factory<ReservationViewModel> {
  private final Provider<FirebaseReservationRepository> reservationRepositoryProvider;

  private final Provider<FirebaseTableRepository> tableRepositoryProvider;

  private final Provider<DatabaseSeeder> seederProvider;

  private ReservationViewModel_Factory(
      Provider<FirebaseReservationRepository> reservationRepositoryProvider,
      Provider<FirebaseTableRepository> tableRepositoryProvider,
      Provider<DatabaseSeeder> seederProvider) {
    this.reservationRepositoryProvider = reservationRepositoryProvider;
    this.tableRepositoryProvider = tableRepositoryProvider;
    this.seederProvider = seederProvider;
  }

  @Override
  public ReservationViewModel get() {
    return newInstance(reservationRepositoryProvider.get(), tableRepositoryProvider.get(), seederProvider.get());
  }

  public static ReservationViewModel_Factory create(
      Provider<FirebaseReservationRepository> reservationRepositoryProvider,
      Provider<FirebaseTableRepository> tableRepositoryProvider,
      Provider<DatabaseSeeder> seederProvider) {
    return new ReservationViewModel_Factory(reservationRepositoryProvider, tableRepositoryProvider, seederProvider);
  }

  public static ReservationViewModel newInstance(
      FirebaseReservationRepository reservationRepository, FirebaseTableRepository tableRepository,
      DatabaseSeeder seeder) {
    return new ReservationViewModel(reservationRepository, tableRepository, seeder);
  }
}
