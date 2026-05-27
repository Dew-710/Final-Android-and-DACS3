package com.example.finaltest.di

import com.example.finaltest.data.repository.AuthRepositoryImpl
import com.example.finaltest.data.repository.AiRepositoryImpl
import com.example.finaltest.data.repository.InventoryRepositoryImpl
import com.example.finaltest.data.repository.IotRepositoryImpl
import com.example.finaltest.data.repository.KitchenRepositoryImpl
import com.example.finaltest.data.repository.MenuRepositoryImpl
import com.example.finaltest.data.repository.NotificationRepositoryImpl
import com.example.finaltest.data.repository.OrderRepositoryImpl
import com.example.finaltest.data.repository.PaymentRepositoryImpl
import com.example.finaltest.data.repository.ReportRepositoryImpl
import com.example.finaltest.data.repository.RestaurantRepositoryImpl
import com.example.finaltest.data.repository.TableRepositoryImpl
import com.example.finaltest.data.repository.UserRoleRepositoryImpl
import com.example.finaltest.domain.repository.AuthRepository
import com.example.finaltest.domain.repository.AiRepository
import com.example.finaltest.domain.repository.InventoryRepository
import com.example.finaltest.domain.repository.IotRepository
import com.example.finaltest.domain.repository.KitchenRepository
import com.example.finaltest.domain.repository.MenuRepository
import com.example.finaltest.domain.repository.NotificationRepository
import com.example.finaltest.domain.repository.OrderRepository
import com.example.finaltest.domain.repository.PaymentRepository
import com.example.finaltest.domain.repository.ReportRepository
import com.example.finaltest.domain.repository.RestaurantRepository
import com.example.finaltest.domain.repository.TableRepository
import com.example.finaltest.domain.repository.UserRoleRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindUserRoleRepository(impl: UserRoleRepositoryImpl): UserRoleRepository

    @Binds
    @Singleton
    abstract fun bindRestaurantRepository(impl: RestaurantRepositoryImpl): RestaurantRepository

    @Binds
    @Singleton
    abstract fun bindMenuRepository(impl: MenuRepositoryImpl): MenuRepository

    @Binds
    @Singleton
    abstract fun bindTableRepository(impl: TableRepositoryImpl): TableRepository

    @Binds
    @Singleton
    abstract fun bindOrderRepository(impl: OrderRepositoryImpl): OrderRepository

    @Binds
    @Singleton
    abstract fun bindKitchenRepository(impl: KitchenRepositoryImpl): KitchenRepository

    @Binds
    @Singleton
    abstract fun bindPaymentRepository(impl: PaymentRepositoryImpl): PaymentRepository

    @Binds
    @Singleton
    abstract fun bindInventoryRepository(impl: InventoryRepositoryImpl): InventoryRepository

    @Binds
    @Singleton
    abstract fun bindNotificationRepository(impl: NotificationRepositoryImpl): NotificationRepository

    @Binds
    @Singleton
    abstract fun bindReportRepository(impl: ReportRepositoryImpl): ReportRepository

    @Binds
    @Singleton
    abstract fun bindAiRepository(impl: AiRepositoryImpl): AiRepository

    @Binds
    @Singleton
    abstract fun bindIotRepository(impl: IotRepositoryImpl): IotRepository
}
