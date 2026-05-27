package com.example.finaltest.data.service;

import android.content.Context;
import com.google.firebase.functions.FirebaseFunctions;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class AppStartupSeeder_Factory implements Factory<AppStartupSeeder> {
  private final Provider<Context> contextProvider;

  private final Provider<FirebaseFunctions> functionsProvider;

  private final Provider<DemoSeeder> demoSeederProvider;

  public AppStartupSeeder_Factory(Provider<Context> contextProvider,
      Provider<FirebaseFunctions> functionsProvider, Provider<DemoSeeder> demoSeederProvider) {
    this.contextProvider = contextProvider;
    this.functionsProvider = functionsProvider;
    this.demoSeederProvider = demoSeederProvider;
  }

  @Override
  public AppStartupSeeder get() {
    return newInstance(contextProvider.get(), functionsProvider.get(), demoSeederProvider.get());
  }

  public static AppStartupSeeder_Factory create(Provider<Context> contextProvider,
      Provider<FirebaseFunctions> functionsProvider, Provider<DemoSeeder> demoSeederProvider) {
    return new AppStartupSeeder_Factory(contextProvider, functionsProvider, demoSeederProvider);
  }

  public static AppStartupSeeder newInstance(Context context, FirebaseFunctions functions,
      DemoSeeder demoSeeder) {
    return new AppStartupSeeder(context, functions, demoSeeder);
  }
}
