package com.example.finaltest.di

import android.content.Context
import androidx.room.Room
import com.example.finaltest.core.common.Constants
import com.example.finaltest.data.local.AppDatabase
import com.example.finaltest.data.local.PendingOrderDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, Constants.DATABASE_NAME).build()

    @Provides
    fun providePendingOrderDao(database: AppDatabase): PendingOrderDao = database.pendingOrderDao()
}
