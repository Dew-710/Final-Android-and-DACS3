package com.example.finaltest;

import com.example.finaltest.data.service.AppStartupSeeder;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class RestaurantApplication_MembersInjector implements MembersInjector<RestaurantApplication> {
  private final Provider<AppStartupSeeder> appStartupSeederProvider;

  public RestaurantApplication_MembersInjector(
      Provider<AppStartupSeeder> appStartupSeederProvider) {
    this.appStartupSeederProvider = appStartupSeederProvider;
  }

  public static MembersInjector<RestaurantApplication> create(
      Provider<AppStartupSeeder> appStartupSeederProvider) {
    return new RestaurantApplication_MembersInjector(appStartupSeederProvider);
  }

  @Override
  public void injectMembers(RestaurantApplication instance) {
    injectAppStartupSeeder(instance, appStartupSeederProvider.get());
  }

  @InjectedFieldSignature("com.example.finaltest.RestaurantApplication.appStartupSeeder")
  public static void injectAppStartupSeeder(RestaurantApplication instance,
      AppStartupSeeder appStartupSeeder) {
    instance.appStartupSeeder = appStartupSeeder;
  }
}
