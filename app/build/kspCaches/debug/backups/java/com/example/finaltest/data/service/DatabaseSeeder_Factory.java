package com.example.finaltest.data.service;

import com.google.firebase.firestore.FirebaseFirestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class DatabaseSeeder_Factory implements Factory<DatabaseSeeder> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private DatabaseSeeder_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public DatabaseSeeder get() {
    return newInstance(firestoreProvider.get());
  }

  public static DatabaseSeeder_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new DatabaseSeeder_Factory(firestoreProvider);
  }

  public static DatabaseSeeder newInstance(FirebaseFirestore firestore) {
    return new DatabaseSeeder(firestore);
  }
}
