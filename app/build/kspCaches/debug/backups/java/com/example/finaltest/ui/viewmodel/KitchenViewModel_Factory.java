package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.data.repository.RealtimeRepository;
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
public final class KitchenViewModel_Factory implements Factory<KitchenViewModel> {
  private final Provider<RealtimeRepository> realtimeRepoProvider;

  private KitchenViewModel_Factory(Provider<RealtimeRepository> realtimeRepoProvider) {
    this.realtimeRepoProvider = realtimeRepoProvider;
  }

  @Override
  public KitchenViewModel get() {
    return newInstance(realtimeRepoProvider.get());
  }

  public static KitchenViewModel_Factory create(Provider<RealtimeRepository> realtimeRepoProvider) {
    return new KitchenViewModel_Factory(realtimeRepoProvider);
  }

  public static KitchenViewModel newInstance(RealtimeRepository realtimeRepo) {
    return new KitchenViewModel(realtimeRepo);
  }
}
