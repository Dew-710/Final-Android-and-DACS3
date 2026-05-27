package com.example.finaltest.domain.usecase.management;

import com.example.finaltest.domain.repository.MenuRepository;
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
public final class SaveCategoryUseCase_Factory implements Factory<SaveCategoryUseCase> {
  private final Provider<MenuRepository> repositoryProvider;

  public SaveCategoryUseCase_Factory(Provider<MenuRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public SaveCategoryUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static SaveCategoryUseCase_Factory create(Provider<MenuRepository> repositoryProvider) {
    return new SaveCategoryUseCase_Factory(repositoryProvider);
  }

  public static SaveCategoryUseCase newInstance(MenuRepository repository) {
    return new SaveCategoryUseCase(repository);
  }
}
