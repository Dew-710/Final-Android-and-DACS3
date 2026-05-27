package com.example.finaltest.domain.usecase.order;

import com.example.finaltest.data.repository.OrderRepository;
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
public final class CancelOrderUseCase_Factory implements Factory<CancelOrderUseCase> {
  private final Provider<OrderRepository> repoProvider;

  private CancelOrderUseCase_Factory(Provider<OrderRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public CancelOrderUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static CancelOrderUseCase_Factory create(Provider<OrderRepository> repoProvider) {
    return new CancelOrderUseCase_Factory(repoProvider);
  }

  public static CancelOrderUseCase newInstance(OrderRepository repo) {
    return new CancelOrderUseCase(repo);
  }
}
