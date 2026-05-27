package com.example.finaltest.presentation.operations;

import com.example.finaltest.domain.repository.InventoryRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "cast"
})
public final class InventoryViewModel_Factory implements Factory<InventoryViewModel> {
  private final Provider<InventoryRepository> repositoryProvider;

  public InventoryViewModel_Factory(Provider<InventoryRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public InventoryViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static InventoryViewModel_Factory create(
      Provider<InventoryRepository> repositoryProvider) {
    return new InventoryViewModel_Factory(repositoryProvider);
  }

  public static InventoryViewModel newInstance(InventoryRepository repository) {
    return new InventoryViewModel(repository);
  }
}
