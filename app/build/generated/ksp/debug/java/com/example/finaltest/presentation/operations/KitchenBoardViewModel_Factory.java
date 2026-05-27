package com.example.finaltest.presentation.operations;

import com.example.finaltest.domain.repository.KitchenRepository;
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
public final class KitchenBoardViewModel_Factory implements Factory<KitchenBoardViewModel> {
  private final Provider<KitchenRepository> repositoryProvider;

  public KitchenBoardViewModel_Factory(Provider<KitchenRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public KitchenBoardViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static KitchenBoardViewModel_Factory create(
      Provider<KitchenRepository> repositoryProvider) {
    return new KitchenBoardViewModel_Factory(repositoryProvider);
  }

  public static KitchenBoardViewModel newInstance(KitchenRepository repository) {
    return new KitchenBoardViewModel(repository);
  }
}
