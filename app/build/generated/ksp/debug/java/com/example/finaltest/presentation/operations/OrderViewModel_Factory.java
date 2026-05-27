package com.example.finaltest.presentation.operations;

import com.example.finaltest.domain.repository.OrderRepository;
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
public final class OrderViewModel_Factory implements Factory<OrderViewModel> {
  private final Provider<OrderRepository> repositoryProvider;

  public OrderViewModel_Factory(Provider<OrderRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public OrderViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static OrderViewModel_Factory create(Provider<OrderRepository> repositoryProvider) {
    return new OrderViewModel_Factory(repositoryProvider);
  }

  public static OrderViewModel newInstance(OrderRepository repository) {
    return new OrderViewModel(repository);
  }
}
