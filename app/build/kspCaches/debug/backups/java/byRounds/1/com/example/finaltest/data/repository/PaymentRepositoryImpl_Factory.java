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
public final class PaymentRepositoryImpl_Factory implements Factory<PaymentRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  public PaymentRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public PaymentRepositoryImpl get() {
    return newInstance(firestoreProvider.get());
  }

  public static PaymentRepositoryImpl_Factory create(
      Provider<FirestoreDataSource> firestoreProvider) {
    return new PaymentRepositoryImpl_Factory(firestoreProvider);
  }

  public static PaymentRepositoryImpl newInstance(FirestoreDataSource firestore) {
    return new PaymentRepositoryImpl(firestore);
  }
}
