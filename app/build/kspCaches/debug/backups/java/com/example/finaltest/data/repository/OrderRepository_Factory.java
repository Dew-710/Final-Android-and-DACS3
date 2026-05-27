package com.example.finaltest.data.repository;

import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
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
public final class OrderRepository_Factory implements Factory<OrderRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseDatabase> rtdbProvider;

  private OrderRepository_Factory(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseDatabase> rtdbProvider) {
    this.firestoreProvider = firestoreProvider;
    this.rtdbProvider = rtdbProvider;
  }

  @Override
  public OrderRepository get() {
    return newInstance(firestoreProvider.get(), rtdbProvider.get());
  }

  public static OrderRepository_Factory create(Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseDatabase> rtdbProvider) {
    return new OrderRepository_Factory(firestoreProvider, rtdbProvider);
  }

  public static OrderRepository newInstance(FirebaseFirestore firestore, FirebaseDatabase rtdb) {
    return new OrderRepository(firestore, rtdb);
  }
}
