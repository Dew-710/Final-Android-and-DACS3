package com.example.finaltest.data.repository;

import com.example.finaltest.data.remote.firebase.FirestoreDataSource;
import com.example.finaltest.domain.repository.OrderRepository;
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
public final class KitchenRepositoryImpl_Factory implements Factory<KitchenRepositoryImpl> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  private final Provider<FirestoreDataSource> firestoreProvider;

  public KitchenRepositoryImpl_Factory(Provider<OrderRepository> orderRepositoryProvider,
      Provider<FirestoreDataSource> firestoreProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public KitchenRepositoryImpl get() {
    return newInstance(orderRepositoryProvider.get(), firestoreProvider.get());
  }

  public static KitchenRepositoryImpl_Factory create(
      Provider<OrderRepository> orderRepositoryProvider,
      Provider<FirestoreDataSource> firestoreProvider) {
    return new KitchenRepositoryImpl_Factory(orderRepositoryProvider, firestoreProvider);
  }

  public static KitchenRepositoryImpl newInstance(OrderRepository orderRepository,
      FirestoreDataSource firestore) {
    return new KitchenRepositoryImpl(orderRepository, firestore);
  }
}
