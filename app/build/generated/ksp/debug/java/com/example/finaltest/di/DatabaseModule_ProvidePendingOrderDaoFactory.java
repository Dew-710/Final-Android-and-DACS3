package com.example.finaltest.di;

import com.example.finaltest.data.local.AppDatabase;
import com.example.finaltest.data.local.PendingOrderDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvidePendingOrderDaoFactory implements Factory<PendingOrderDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvidePendingOrderDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public PendingOrderDao get() {
    return providePendingOrderDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvidePendingOrderDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvidePendingOrderDaoFactory(databaseProvider);
  }

  public static PendingOrderDao providePendingOrderDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.providePendingOrderDao(database));
  }
}
