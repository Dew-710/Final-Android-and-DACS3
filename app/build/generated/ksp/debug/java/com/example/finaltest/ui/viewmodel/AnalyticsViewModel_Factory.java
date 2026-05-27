package com.example.finaltest.ui.viewmodel;

import com.example.finaltest.domain.usecase.analytics.GetRevenueReportUseCase;
import com.example.finaltest.domain.usecase.analytics.GetTopFoodsUseCase;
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
public final class AnalyticsViewModel_Factory implements Factory<AnalyticsViewModel> {
  private final Provider<GetRevenueReportUseCase> revenueUseCaseProvider;

  private final Provider<GetTopFoodsUseCase> topFoodsUseCaseProvider;

  private AnalyticsViewModel_Factory(Provider<GetRevenueReportUseCase> revenueUseCaseProvider,
      Provider<GetTopFoodsUseCase> topFoodsUseCaseProvider) {
    this.revenueUseCaseProvider = revenueUseCaseProvider;
    this.topFoodsUseCaseProvider = topFoodsUseCaseProvider;
  }

  @Override
  public AnalyticsViewModel get() {
    return newInstance(revenueUseCaseProvider.get(), topFoodsUseCaseProvider.get());
  }

  public static AnalyticsViewModel_Factory create(
      Provider<GetRevenueReportUseCase> revenueUseCaseProvider,
      Provider<GetTopFoodsUseCase> topFoodsUseCaseProvider) {
    return new AnalyticsViewModel_Factory(revenueUseCaseProvider, topFoodsUseCaseProvider);
  }

  public static AnalyticsViewModel newInstance(GetRevenueReportUseCase revenueUseCase,
      GetTopFoodsUseCase topFoodsUseCase) {
    return new AnalyticsViewModel(revenueUseCase, topFoodsUseCase);
  }
}
