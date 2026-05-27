package com.example.finaltest.di;

import com.example.finaltest.data.repository.NotificationRepository;
import com.google.firebase.firestore.FirebaseFirestore;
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
public final class RepositoryModule_ProvideNotificationRepositoryFactory implements Factory<NotificationRepository> {
  private final Provider<FirebaseFirestore> firestoreProvider;

  private RepositoryModule_ProvideNotificationRepositoryFactory(
      Provider<FirebaseFirestore> firestoreProvider) {
    this.firestoreProvider = firestoreProvider;
  }

  @Override
  public NotificationRepository get() {
    return provideNotificationRepository(firestoreProvider.get());
  }

  public static RepositoryModule_ProvideNotificationRepositoryFactory create(
      Provider<FirebaseFirestore> firestoreProvider) {
    return new RepositoryModule_ProvideNotificationRepositoryFactory(firestoreProvider);
  }

  public static NotificationRepository provideNotificationRepository(FirebaseFirestore firestore) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideNotificationRepository(firestore));
  }
}
