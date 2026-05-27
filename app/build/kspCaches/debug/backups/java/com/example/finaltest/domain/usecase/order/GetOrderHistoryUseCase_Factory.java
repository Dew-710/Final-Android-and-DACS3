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
public final class GetOrderHistoryUseCase_Factory implements Factory<GetOrderHistoryUseCase> {
  private final Provider<OrderRepository> repoProvider;

  private GetOrderHistoryUseCase_Factory(Provider<OrderRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetOrderHistoryUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static GetOrderHistoryUseCase_Factory create(Provider<OrderRepository> repoProvider) {
    return new GetOrderHistoryUseCase_Factory(repoProvider);
  }

  public static GetOrderHistoryUseCase newInstance(OrderRepository repo) {
    return new GetOrderHistoryUseCase(repo);
  }
}
