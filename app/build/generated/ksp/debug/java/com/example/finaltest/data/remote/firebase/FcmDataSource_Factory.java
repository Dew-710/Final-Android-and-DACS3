package com.example.finaltest.data.remote.firebase;

import com.google.firebase.messaging.FirebaseMessaging;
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
public final class FcmDataSource_Factory implements Factory<FcmDataSource> {
  private final Provider<FirebaseMessaging> messagingProvider;

  public FcmDataSource_Factory(Provider<FirebaseMessaging> messagingProvider) {
    this.messagingProvider = messagingProvider;
  }

  @Override
  public FcmDataSource get() {
    return newInstance(messagingProvider.get());
  }

  public static FcmDataSource_Factory create(Provider<FirebaseMessaging> messagingProvider) {
    return new FcmDataSource_Factory(messagingProvider);
  }

  public static FcmDataSource newInstance(FirebaseMessaging messaging) {
    return new FcmDataSource(messaging);
  }
}
