package com.example.finaltest.data.repository;

import com.example.finaltest.data.remote.firebase.FirestoreDataSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "cast"
})
public final class InventoryRepositoryImpl_Factory implements Factory<InventoryRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  public InventoryRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public InventoryRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static InventoryRepositoryImpl_Factory create(
      Provider<FirestoreDataSource> firestoreProvider) {
    return new InventoryRepositoryImpl_Factory(firestoreProvider);
  }

  public static InventoryRepositoryImpl newInstance(FirestoreDataSource firestore) {
    return new InventoryRepositoryImpl(firestore);
  }
}
