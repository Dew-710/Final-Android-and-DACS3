package com.example.finaltest.presentation.management;

import com.example.finaltest.domain.repository.TableRepository;
import com.example.finaltest.domain.usecase.management.ObserveTablesUseCase;
import com.example.finaltest.domain.usecase.management.SaveTableUseCase;
import com.example.finaltest.domain.usecase.management.UpdateTableStatusUseCase;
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
public final class TableViewModel_Factory implements Factory<TableViewModel> {
  private final Provider<ObserveTablesUseCase> observeTablesProvider;

  private final Provider<SaveTableUseCase> saveTableProvider;

  private final Provider<UpdateTableStatusUseCase> updateTableStatusProvider;

  private final Provider<TableRepository> tableRepositoryProvider;

  public TableViewModel_Factory(Provider<ObserveTablesUseCase> observeTablesProvider,
      Provider<SaveTableUseCase> saveTableProvider,
      Provider<UpdateTableStatusUseCase> updateTableStatusProvider,
      Provider<TableRepository> tableRepositoryProvider) {
    this.observeTablesProvider = observeTablesProvider;
    this.saveTableProvider = saveTableProvider;
    this.updateTableStatusProvider = updateTableStatusProvider;
    this.tableRepositoryProvider = tableRepositoryProvider;
  }

  @Override
  public TableViewModel get() {
    return newInstance(observeTablesProvider.get(), saveTableProvider.get(), updateTableStatusProvider.get(), tableRepositoryProvider.get());
  }

  public static TableViewModel_Factory create(Provider<ObserveTablesUseCase> observeTablesProvider,
      Provider<SaveTableUseCase> saveTableProvider,
      Provider<UpdateTableStatusUseCase> updateTableStatusProvider,
      Provider<TableRepository> tableRepositoryProvider) {
    return new TableViewModel_Factory(observeTablesProvider, saveTableProvider, updateTableStatusProvider, tableRepositoryProvider);
  }

  public static TableViewModel newInstance(ObserveTablesUseCase observeTables,
      SaveTableUseCase saveTable, UpdateTableStatusUseCase updateTableStatus,
      TableRepository tableRepository) {
    return new TableViewModel(observeTables, saveTable, updateTableStatus, tableRepository);
  }
}
