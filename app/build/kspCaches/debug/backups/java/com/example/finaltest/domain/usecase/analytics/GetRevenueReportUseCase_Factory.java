package com.example.finaltest.domain.usecase.analytics;

import com.example.finaltest.data.repository.AnalyticsRepository;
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
public final class GetRevenueReportUseCase_Factory implements Factory<GetRevenueReportUseCase> {
  private final Provider<AnalyticsRepository> repoProvider;

  private GetRevenueReportUseCase_Factory(Provider<AnalyticsRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetRevenueReportUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static GetRevenueReportUseCase_Factory create(Provider<AnalyticsRepository> repoProvider) {
    return new GetRevenueReportUseCase_Factory(repoProvider);
  }

  public static GetRevenueReportUseCase newInstance(AnalyticsRepository repo) {
    return new GetRevenueReportUseCase(repo);
  }
}
