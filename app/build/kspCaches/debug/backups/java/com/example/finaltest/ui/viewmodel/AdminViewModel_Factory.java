package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.data.repository.AuthRepository;
import com.example.finaltest.data.repository.FirebaseTableRepository;
import com.example.finaltest.data.repository.FoodRepository;
import com.example.finaltest.data.repository.OrderRepository;
import com.example.finaltest.data.service.DatabaseSeeder;
import com.google.firebase.firestore.FirebaseFirestore;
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
public final class AdminViewModel_Factory implements Factory<AdminViewModel> {
  private final Provider<OrderRepository> orderRepoProvider;

  private final Provider<FirebaseTableRepository> tableRepoProvider;

  private final Provider<FoodRepository> foodRepoProvider;

  private final Provider<AuthRepository> authRepoProvider;

  private final Provider<DatabaseSeeder> seederProvider;

  private final Provider<FirebaseFirestore> firestoreProvider;

  private AdminViewModel_Factory(Provider<OrderRepository> orderRepoProvider,
      Provider<FirebaseTableRepository> tableRepoProvider,
      Provider<FoodRepository> foodRepoProvider, Provider<AuthRepository> authRepoProvider,
      Provider<DatabaseSeeder> seederProvider, Provider<FirebaseFirestore> firestoreProvider) {
    this.orderRepoProvider = orderRepoProvider;
    this.tableRepoProvider = tableRepoProvider;
    this.foodRepoProvider = foodRepoProvider;
    this.authRepoProvider = authRepoProvider;
    this.seederProvider = seederProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public AdminViewModel get() {
    return newInstance(orderRepoProvider.get(), tableRepoProvider.get(), foodRepoProvider.get(), authRepoProvider.get(), seederProvider.get(), firestoreProvider.get());
  }

  public static AdminViewModel_Factory create(Provider<OrderRepository> orderRepoProvider,
      Provider<FirebaseTableRepository> tableRepoProvider,
      Provider<FoodRepository> foodRepoProvider, Provider<AuthRepository> authRepoProvider,
      Provider<DatabaseSeeder> seederProvider, Provider<FirebaseFirestore> firestoreProvider) {
    return new AdminViewModel_Factory(orderRepoProvider, tableRepoProvider, foodRepoProvider, authRepoProvider, seederProvider, firestoreProvider);
  }

  public static AdminViewModel newInstance(OrderRepository orderRepo,
      FirebaseTableRepository tableRepo, FoodRepository foodRepo, AuthRepository authRepo,
      DatabaseSeeder seeder, FirebaseFirestore firestore) {
    return new AdminViewModel(orderRepo, tableRepo, foodRepo, authRepo, seeder, firestore);
  }
}
