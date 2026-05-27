package com.example.finaltest.data.service;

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
public final class DemoSeeder_Factory implements Factory<DemoSeeder> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  public DemoSeeder_Factory(Provider<FirestoreDataSource> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public DemoSeeder get() {
    return newInstance(firestoreProvider.get());
  }

  public static DemoSeeder_Factory create(Provider<FirestoreDataSource> firestoreProvider) {
    return new DemoSeeder_Factory(firestoreProvider);
  }

  public static DemoSeeder newInstance(FirestoreDataSource firestore) {
    return new DemoSeeder(firestore);
  }
}
