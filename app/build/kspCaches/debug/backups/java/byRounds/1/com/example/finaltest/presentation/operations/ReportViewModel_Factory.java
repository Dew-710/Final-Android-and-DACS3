package com.example.finaltest.presentation.operations;

import com.example.finaltest.domain.repository.ReportRepository;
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
public final class ReportViewModel_Factory implements Factory<ReportViewModel> {
  private final Provider<ReportRepository> repositoryProvider;

  public ReportViewModel_Factory(Provider<ReportRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ReportViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ReportViewModel_Factory create(Provider<ReportRepository> repositoryProvider) {
    return new ReportViewModel_Factory(repositoryProvider);
  }

  public static ReportViewModel newInstance(ReportRepository repository) {
    return new ReportViewModel(repository);
  }
}
