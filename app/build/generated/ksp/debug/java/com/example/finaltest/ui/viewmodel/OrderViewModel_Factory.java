package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.domain.usecase.order.CancelOrderUseCase;
import com.example.finaltest.domain.usecase.order.CreateOrderUseCase;
import com.example.finaltest.domain.usecase.order.GetOrderHistoryUseCase;
import com.example.finaltest.domain.usecase.order.UpdateOrderStatusUseCase;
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
public final class OrderViewModel_Factory implements Factory<OrderViewModel> {
  private final Provider<CreateOrderUseCase> createOrderUseCaseProvider;

  private final Provider<UpdateOrderStatusUseCase> updateStatusUseCaseProvider;

  private final Provider<GetOrderHistoryUseCase> getHistoryUseCaseProvider;

  private final Provider<CancelOrderUseCase> cancelOrderUseCaseProvider;

  private OrderViewModel_Factory(Provider<CreateOrderUseCase> createOrderUseCaseProvider,
      Provider<UpdateOrderStatusUseCase> updateStatusUseCaseProvider,
      Provider<GetOrderHistoryUseCase> getHistoryUseCaseProvider,
      Provider<CancelOrderUseCase> cancelOrderUseCaseProvider) {
    this.createOrderUseCaseProvider = createOrderUseCaseProvider;
    this.updateStatusUseCaseProvider = updateStatusUseCaseProvider;
    this.getHistoryUseCaseProvider = getHistoryUseCaseProvider;
    this.cancelOrderUseCaseProvider = cancelOrderUseCaseProvider;
  }

  @Override
  public OrderViewModel get() {
    return newInstance(createOrderUseCaseProvider.get(), updateStatusUseCaseProvider.get(), getHistoryUseCaseProvider.get(), cancelOrderUseCaseProvider.get());
  }

  public static OrderViewModel_Factory create(
      Provider<CreateOrderUseCase> createOrderUseCaseProvider,
      Provider<UpdateOrderStatusUseCase> updateStatusUseCaseProvider,
      Provider<GetOrderHistoryUseCase> getHistoryUseCaseProvider,
      Provider<CancelOrderUseCase> cancelOrderUseCaseProvider) {
    return new OrderViewModel_Factory(createOrderUseCaseProvider, updateStatusUseCaseProvider, getHistoryUseCaseProvider, cancelOrderUseCaseProvider);
  }

  public static OrderViewModel newInstance(CreateOrderUseCase createOrderUseCase,
      UpdateOrderStatusUseCase updateStatusUseCase, GetOrderHistoryUseCase getHistoryUseCase,
      CancelOrderUseCase cancelOrderUseCase) {
    return new OrderViewModel(createOrderUseCase, updateStatusUseCase, getHistoryUseCase, cancelOrderUseCase);
  }
}
