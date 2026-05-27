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
public final class GetTopFoodsUseCase_Factory implements Factory<GetTopFoodsUseCase> {
  private final Provider<AnalyticsRepository> repoProvider;

  private GetTopFoodsUseCase_Factory(Provider<AnalyticsRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetTopFoodsUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static GetTopFoodsUseCase_Factory create(Provider<AnalyticsRepository> repoProvider) {
    return new GetTopFoodsUseCase_Factory(repoProvider);
  }

  public static GetTopFoodsUseCase newInstance(AnalyticsRepository repo) {
    return new GetTopFoodsUseCase(repo);
  }
}
