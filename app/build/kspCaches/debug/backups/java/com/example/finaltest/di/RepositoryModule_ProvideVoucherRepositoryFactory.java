package com.example.finaltest.di;

import com.example.finaltest.data.repository.VoucherRepository;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.functions.FirebaseFunctions;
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
public final class RepositoryModule_ProvideVoucherRepositoryFactory implements Factory<VoucherRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private final Provider<FirebaseFunctions> functionsProvider;

  private RepositoryModule_ProvideVoucherRepositoryFactory(
      Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseFunctions> functionsProvider) {
    this.firestoreProvider = firestoreProvider;
    this.functionsProvider = functionsProvider;
  }

  @Override
  public VoucherRepository get() {
    return provideVoucherRepository(firestoreProvider.get(), functionsProvider.get());
  }

  public static RepositoryModule_ProvideVoucherRepositoryFactory create(
      Provider<FirebaseFirestore> firestoreProvider,
      Provider<FirebaseFunctions> functionsProvider) {
    return new RepositoryModule_ProvideVoucherRepositoryFactory(firestoreProvider, functionsProvider);
  }

  public static VoucherRepository provideVoucherRepository(FirebaseFirestore firestore,
      FirebaseFunctions functions) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideVoucherRepository(firestore, functions));
  }
}
