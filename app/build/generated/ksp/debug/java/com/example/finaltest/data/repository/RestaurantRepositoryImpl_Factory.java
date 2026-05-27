package com.example.finaltest.data.repository;

import com.example.finaltest.data.remote.firebase.FirestoreDataSource;
import com.example.finaltest.data.remote.firebase.StorageDataSource;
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
public final class RestaurantRepositoryImpl_Factory implements Factory<RestaurantRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  private final Provider<StorageDataSource> storageProvider;

  public RestaurantRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider,
      Provider<StorageDataSource> storageProvider) {
    this.firestoreProvider = firestoreProvider;
    this.storageProvider = storageProvider;
  }

  @Override
  public RestaurantRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), storageProvider.get());
  }

  public static RestaurantRepositoryImpl_Factory create(
      Provider<FirestoreDataSource> firestoreProvider,
      Provider<StorageDataSource> storageProvider) {
    return new RestaurantRepositoryImpl_Factory(firestoreProvider, storageProvider);
  }

  public static RestaurantRepositoryImpl newInstance(FirestoreDataSource firestore,
      StorageDataSource storage) {
    return new RestaurantRepositoryImpl(firestore, storage);
  }
}
