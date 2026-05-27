package com.example.finaltest.di;

import com.example.finaltest.data.repository.FirebaseReservationRepository;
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
public final class RepositoryModule_ProvideReservationRepositoryFactory implements Factory<FirebaseReservationRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private RepositoryModule_ProvideReservationRepositoryFactory(
      Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public FirebaseReservationRepository get() {
    return provideReservationRepository(firestoreProvider.get());
  }

  public static RepositoryModule_ProvideReservationRepositoryFactory create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new RepositoryModule_ProvideReservationRepositoryFactory(firestoreProvider);
  }

  public static FirebaseReservationRepository provideReservationRepository(
      FirebaseFirestore firestore) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideReservationRepository(firestore));
  }
}
