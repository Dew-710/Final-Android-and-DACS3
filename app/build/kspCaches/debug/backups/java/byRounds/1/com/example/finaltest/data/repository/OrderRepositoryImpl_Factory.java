package com.example.finaltest.data.repository;

import com.example.finaltest.data.local.PendingOrderDao;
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
public final class OrderRepositoryImpl_Factory implements Factory<OrderRepositoryImpl> {
  private final Provider<FirestoreDataSource> firestoreProvider;

  private final Provider<PendingOrderDao> pendingOrderDaoProvider;

  public OrderRepositoryImpl_Factory(Provider<FirestoreDataSource> firestoreProvider,
      Provider<PendingOrderDao> pendingOrderDaoProvider) {
    this.firestoreProvider = firestoreProvider;
    this.pendingOrderDaoProvider = pendingOrderDaoProvider;
  }

  @Override
  public OrderRepositoryImpl get() {
    return newInstance(firestoreProvider.get(), pendingOrderDaoProvider.get());
  }

  public static OrderRepositoryImpl_Factory create(Provider<FirestoreDataSource> firestoreProvider,
      Provider<PendingOrderDao> pendingOrderDaoProvider) {
    return new OrderRepositoryImpl_Factory(firestoreProvider, pendingOrderDaoProvider);
  }

  public static OrderRepositoryImpl newInstance(FirestoreDataSource firestore,
      PendingOrderDao pendingOrderDao) {
    return new OrderRepositoryImpl(firestore, pendingOrderDao);
  }
}
