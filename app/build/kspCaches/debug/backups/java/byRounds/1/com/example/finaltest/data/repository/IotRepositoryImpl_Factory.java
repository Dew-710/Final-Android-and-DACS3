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
public final class IotRepositoryImpl_Factory implements Factory<IotRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  public IotRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public IotRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static IotRepositoryImpl_Factory create(Provider<FirestoreDataSource> firestoreProvider) {
    return new IotRepositoryImpl_Factory(firestoreProvider);
  }

  public static IotRepositoryImpl newInstance(FirestoreDataSource firestore) {
    return new IotRepositoryImpl(firestore);
  }
}
