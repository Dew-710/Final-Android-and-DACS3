package com.example.finaltest.data.repository;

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
public final class BranchRepository_Factory implements Factory<BranchRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private BranchRepository_Factory(Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public BranchRepository get() {
    return newInstance(firestoreProvider.get());
  }

  public static BranchRepository_Factory create(Provider<FirebaseFirestore> firestoreProvider) {
    return new BranchRepository_Factory(firestoreProvider);
  }

  public static BranchRepository newInstance(FirebaseFirestore firestore) {
    return new BranchRepository(firestore);
  }
}
