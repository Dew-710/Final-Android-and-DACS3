package com.example.finaltest.domain.usecase.menu;

import com.example.finaltest.data.repository.FoodRepository;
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
public final class SearchFoodUseCase_Factory implements Factory<SearchFoodUseCase> {
  private final Provider<FoodRepository> repoProvider;

  private SearchFoodUseCase_Factory(Provider<FoodRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public SearchFoodUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static SearchFoodUseCase_Factory create(Provider<FoodRepository> repoProvider) {
    return new SearchFoodUseCase_Factory(repoProvider);
  }

  public static SearchFoodUseCase newInstance(FoodRepository repo) {
    return new SearchFoodUseCase(repo);
  }
}
