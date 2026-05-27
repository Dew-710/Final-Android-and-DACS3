package com.example.finaltest.data.repository;

import com.example.finaltest.data.remote.firebase.AuthDataSource;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<AuthDataSource> authDataSourceProvider;

  private final Provider<FirestoreDataSource> firestoreDataSourceProvider;

  public AuthRepositoryImpl_Factory(Provider<AuthDataSource> authDataSourceProvider,
      Provider<FirestoreDataSource> firestoreDataSourceProvider) {
    this.authDataSourceProvider = authDataSourceProvider;
    this.firestoreDataSourceProvider = firestoreDataSourceProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(authDataSourceProvider.get(), firestoreDataSourceProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<AuthDataSource> authDataSourceProvider,
      Provider<FirestoreDataSource> firestoreDataSourceProvider) {
    return new AuthRepositoryImpl_Factory(authDataSourceProvider, firestoreDataSourceProvider);
  }

  public static AuthRepositoryImpl newInstance(AuthDataSource authDataSource,
      FirestoreDataSource firestoreDataSource) {
    return new AuthRepositoryImpl(authDataSource, firestoreDataSource);
  }
}
