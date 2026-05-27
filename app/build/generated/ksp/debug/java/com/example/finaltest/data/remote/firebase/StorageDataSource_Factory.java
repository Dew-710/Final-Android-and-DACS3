package com.example.finaltest.data.remote.firebase;

import com.google.firebase.storage.FirebaseStorage;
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
public final class StorageDataSource_Factory implements Factory<StorageDataSource> {
  private final Provider<FirebaseStorage> storageProvider;

  public StorageDataSource_Factory(Provider<FirebaseStorage> storageProvider) {
    this.storageProvider = storageProvider;
  }

  @Override
  public StorageDataSource get() {
    return newInstance(storageProvider.get());
  }

  public static StorageDataSource_Factory create(Provider<FirebaseStorage> storageProvider) {
    return new StorageDataSource_Factory(storageProvider);
  }

  public static StorageDataSource newInstance(FirebaseStorage storage) {
    return new StorageDataSource(storage);
  }
}
