package com.example.finaltest.domain.usecase.order;

import com.example.finaltest.data.repository.OrderRepository;
import com.example.finaltest.data.repository.VoucherRepository;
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
public final class CreateOrderUseCase_Factory implements Factory<CreateOrderUseCase> {
  private final Provider<OrderRepository> orderRepoProvider;

  private final Provider<VoucherRepository> voucherRepoProvider;

  private CreateOrderUseCase_Factory(Provider<OrderRepository> orderRepoProvider,
      Provider<VoucherRepository> voucherRepoProvider) {
    this.orderRepoProvider = orderRepoProvider;
    this.voucherRepoProvider = voucherRepoProvider;
  }

  @Override
  public CreateOrderUseCase get() {
    return newInstance(orderRepoProvider.get(), voucherRepoProvider.get());
  }

  public static CreateOrderUseCase_Factory create(Provider<OrderRepository> orderRepoProvider,
      Provider<VoucherRepository> voucherRepoProvider) {
    return new CreateOrderUseCase_Factory(orderRepoProvider, voucherRepoProvider);
  }

  public static CreateOrderUseCase newInstance(OrderRepository orderRepo,
      VoucherRepository voucherRepo) {
    return new CreateOrderUseCase(orderRepo, voucherRepo);
  }
}
