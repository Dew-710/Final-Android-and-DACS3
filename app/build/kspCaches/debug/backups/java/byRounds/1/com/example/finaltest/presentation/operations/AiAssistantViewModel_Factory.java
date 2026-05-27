package com.example.finaltest.presentation.operations;

import com.example.finaltest.domain.repository.AiRepository;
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
public final class AiAssistantViewModel_Factory implements Factory<AiAssistantViewModel> {
  private final Provider<AiRepository> repositoryProvider;

  public AiAssistantViewModel_Factory(Provider<AiRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public AiAssistantViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static AiAssistantViewModel_Factory create(Provider<AiRepository> repositoryProvider) {
    return new AiAssistantViewModel_Factory(repositoryProvider);
  }

  public static AiAssistantViewModel newInstance(AiRepository repository) {
    return new AiAssistantViewModel(repository);
  }
}
