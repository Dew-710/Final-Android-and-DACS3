package com.example.finaltest.di;

import com.example.finaltest.data.repository.RealtimeRepository;
import com.google.firebase.database.FirebaseDatabase;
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
public final class RepositoryModule_ProvideRealtimeRepositoryFactory implements Factory<RealtimeRepository> {
  private final Provider<FirebaseDatabase> databaseProvider;

  private RepositoryModule_ProvideRealtimeRepositoryFactory(
      Provider<FirebaseDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public RealtimeRepository get() {
    return provideRealtimeRepository(databaseProvider.get());
  }

  public static RepositoryModule_ProvideRealtimeRepositoryFactory create(
      Provider<FirebaseDatabase> databaseProvider) {
    return new RepositoryModule_ProvideRealtimeRepositoryFactory(databaseProvider);
  }

  public static RealtimeRepository provideRealtimeRepository(FirebaseDatabase database) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideRealtimeRepository(database));
  }
}
