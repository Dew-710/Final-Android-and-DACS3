package com.example.finaltest.domain.repository

import com.example.finaltest.core.model.OrderStatus
import com.example.finaltest.core.model.PaymentStatus
import com.example.finaltest.domain.model.AiChat
import com.example.finaltest.domain.model.AppNotification
import com.example.finaltest.domain.model.Esp32Session
import com.example.finaltest.domain.model.Ingredient
import com.example.finaltest.domain.model.InventoryItem
import com.example.finaltest.domain.model.IotDevice
import com.example.finaltest.domain.model.Order
import com.example.finaltest.domain.model.Payment
import com.example.finaltest.domain.model.RevenueReport
import com.example.finaltest.domain.model.Supplier
import com.example.finaltest.domain.model.WebSocketEvent
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun observeOrders(restaurantId: String): Flow<List<Order>>
    fun observePendingOrders(): Flow<List<Order>>
    suspend fun createOrder(order: Order): String
    suspend fun updateOrderStatus(orderId: String, status: OrderStatus)
    suspend fun cancelOrder(orderId: String, reason: String)
    suspend fun queueOfflineOrder(order: Order)
}

interface KitchenRepository {
    fun observeKitchenOrders(restaurantId: String): Flow<List<Order>>
    suspend fun updateItemStatus(orderId: String, itemId: String, status: String)
}

interface PaymentRepository {
    fun observePayments(restaurantId: String): Flow<List<Payment>>
    suspend fun processPayment(payment: Payment): String
    suspend fun generateVietQr(orderId: String, amount: Long): String
    suspend fun updatePaymentStatus(paymentId: String, status: PaymentStatus)
}

interface InventoryRepository {
    fun observeInventory(restaurantId: String): Flow<List<InventoryItem>>
    fun observeSuppliers(restaurantId: String): Flow<List<Supplier>>
    suspend fun saveIngredient(ingredient: Ingredient): String
    suspend fun saveSupplier(supplier: Supplier): String
    suspend fun stockIn(item: InventoryItem, quantity: Double)
    suspend fun stockOut(item: InventoryItem, quantity: Double)
}

interface NotificationRepository {
    fun observeNotifications(restaurantId: String, userId: String): Flow<List<AppNotification>>
    suspend fun markRead(notificationId: String)
    suspend fun send(notification: AppNotification): String
}

interface ReportRepository {
    fun observeDailyReport(restaurantId: String, date: String): Flow<RevenueReport?>
}

interface AiRepository {
    fun observeChat(chatId: String): Flow<AiChat?>
    suspend fun sendMessage(chatId: String, restaurantId: String, userId: String, message: String): AiChat
}

interface IotRepository {
    fun observeDevices(restaurantId: String): Flow<List<IotDevice>>
    fun observeSessions(restaurantId: String): Flow<List<Esp32Session>>
    suspend fun registerDevice(device: IotDevice): String
    suspend fun sendEvent(event: WebSocketEvent)
}
