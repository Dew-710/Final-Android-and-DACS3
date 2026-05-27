package com.example.finaltest.presentation.operations;

import com.example.finaltest.domain.repository.IotRepository;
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
public final class IotViewModel_Factory implements Factory<IotViewModel> {
  private final Provider<IotRepository> repositoryProvider;

  public IotViewModel_Factory(Provider<IotRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public IotViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static IotViewModel_Factory create(Provider<IotRepository> repositoryProvider) {
    return new IotViewModel_Factory(repositoryProvider);
  }

  public static IotViewModel newInstance(IotRepository repository) {
    return new IotViewModel(repository);
  }
}
