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
public final class MenuRepositoryImpl_Factory implements Factory<MenuRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  private final Provider<StorageDataSource> storageProvider;

  public MenuRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider,
      Provider<StorageDataSource> storageProvider) {
    this.firestoreProvider = firestoreProvider;
    this.storageProvider = storageProvider;
  }

  @Override
  public MenuRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), storageProvider.get());
  }

  public static MenuRepositoryImpl_Factory create(Provider<FirestoreDataSource> firestoreProvider,
      Provider<StorageDataSource> storageProvider) {
    return new MenuRepositoryImpl_Factory(firestoreProvider, storageProvider);
  }

  public static MenuRepositoryImpl newInstance(FirestoreDataSource firestore,
      StorageDataSource storage) {
    return new MenuRepositoryImpl(firestore, storage);
  }
}
