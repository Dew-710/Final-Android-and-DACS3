package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.data.repository.FirebaseReservationRepository;
import com.example.finaltest.data.repository.FirebaseTableRepository;
import com.example.finaltest.data.repository.FoodRepository;
import com.example.finaltest.data.repository.OrderRepository;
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
public final class StaffViewModel_Factory implements Factory<StaffViewModel> {
  private final Provider<FoodRepository> foodRepoProvider;

  private final Provider<OrderRepository> orderRepoProvider;

  private final Provider<FirebaseTableRepository> tableRepoProvider;

  private final Provider<FirebaseReservationRepository> reservationRepoProvider;

  private StaffViewModel_Factory(Provider<FoodRepository> foodRepoProvider,
      Provider<OrderRepository> orderRepoProvider,
      Provider<FirebaseTableRepository> tableRepoProvider,
      Provider<FirebaseReservationRepository> reservationRepoProvider) {
    this.foodRepoProvider = foodRepoProvider;
    this.orderRepoProvider = orderRepoProvider;
    this.tableRepoProvider = tableRepoProvider;
    this.reservationRepoProvider = reservationRepoProvider;
  }

  @Override
  public StaffViewModel get() {
    return newInstance(foodRepoProvider.get(), orderRepoProvider.get(), tableRepoProvider.get(), reservationRepoProvider.get());
  }

  public static StaffViewModel_Factory create(Provider<FoodRepository> foodRepoProvider,
      Provider<OrderRepository> orderRepoProvider,
      Provider<FirebaseTableRepository> tableRepoProvider,
      Provider<FirebaseReservationRepository> reservationRepoProvider) {
    return new StaffViewModel_Factory(foodRepoProvider, orderRepoProvider, tableRepoProvider, reservationRepoProvider);
  }

  public static StaffViewModel newInstance(FoodRepository foodRepo, OrderRepository orderRepo,
      FirebaseTableRepository tableRepo, FirebaseReservationRepository reservationRepo) {
    return new StaffViewModel(foodRepo, orderRepo, tableRepo, reservationRepo);
  }
}
