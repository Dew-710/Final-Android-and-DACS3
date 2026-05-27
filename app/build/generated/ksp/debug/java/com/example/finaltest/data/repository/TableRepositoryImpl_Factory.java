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
public final class TableRepositoryImpl_Factory implements Factory<TableRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  public TableRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public TableRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static TableRepositoryImpl_Factory create(
      Provider<FirestoreDataSource> firestoreProvider) {
    return new TableRepositoryImpl_Factory(firestoreProvider);
  }

  public static TableRepositoryImpl newInstance(FirestoreDataSource firestore) {
    return new TableRepositoryImpl(firestore);
  }
}
