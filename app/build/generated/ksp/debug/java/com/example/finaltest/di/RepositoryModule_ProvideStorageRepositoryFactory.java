package com.example.finaltest.di;

import com.example.finaltest.data.service.FirebaseStorageService;
import com.google.firebase.storage.FirebaseStorage;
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
public final class RepositoryModule_ProvideStorageRepositoryFactory implements Factory<FirebaseStorageService> {
  private final Provider<FirebaseStorage> storageProvider;

  private RepositoryModule_ProvideStorageRepositoryFactory(
      Provider<FirebaseStorage> storageProvider) {
    this.storageProvider = storageProvider;
  }

  @Override
  public FirebaseStorageService get() {
    return provideStorageRepository(storageProvider.get());
  }

  public static RepositoryModule_ProvideStorageRepositoryFactory create(
      Provider<FirebaseStorage> storageProvider) {
    return new RepositoryModule_ProvideStorageRepositoryFactory(storageProvider);
  }

  public static FirebaseStorageService provideStorageRepository(FirebaseStorage storage) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideStorageRepository(storage));
  }
}
