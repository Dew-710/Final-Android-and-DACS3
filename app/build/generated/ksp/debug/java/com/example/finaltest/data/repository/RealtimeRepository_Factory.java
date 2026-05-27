package com.example.finaltest.data.repository;

import com.google.firebase.database.FirebaseDatabase;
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
public final class RealtimeRepository_Factory implements Factory<RealtimeRepository> {
  private final Provider<FirebaseDatabase> databaseProvider;

  private RealtimeRepository_Factory(Provider<FirebaseDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public RealtimeRepository get() {
    return newInstance(databaseProvider.get());
  }

  public static RealtimeRepository_Factory create(Provider<FirebaseDatabase> databaseProvider) {
    return new RealtimeRepository_Factory(databaseProvider);
  }

  public static RealtimeRepository newInstance(FirebaseDatabase database) {
    return new RealtimeRepository(database);
  }
}
