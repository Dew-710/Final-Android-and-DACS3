package com.example.finaltest.di;

import com.example.finaltest.data.repository.OrderRepository;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RepositoryModule_ProvideOrderRepositoryFactory implements Factory<OrderRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseDatabase> databaseProvider;

  private RepositoryModule_ProvideOrderRepositoryFactory(
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseDatabase> databaseProvider) {
    this.firestoreProvider = firestoreProvider;
    this.databaseProvider = databaseProvider;
  }

  @Override
  public OrderRepository get() {
    return provideOrderRepository(firestoreProvider.get(), databaseProvider.get());
  }

  public static RepositoryModule_ProvideOrderRepositoryFactory create(
      Provider<FirebaseFirestore> firestoreProvider, Provider<FirebaseDatabase> databaseProvider) {
    return new RepositoryModule_ProvideOrderRepositoryFactory(firestoreProvider, databaseProvider);
  }

  public static OrderRepository provideOrderRepository(FirebaseFirestore firestore,
      FirebaseDatabase database) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideOrderRepository(firestore, database));
  }
}
