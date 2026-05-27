package com.example.finaltest.data.repository

import com.example.finaltest.core.common.Constants
import com.example.finaltest.core.model.OrderStatus
import com.example.finaltest.core.model.PaymentStatus
import com.example.finaltest.core.sync.SyncStatus
import com.example.finaltest.data.local.PendingOrderDao
import com.example.finaltest.data.local.PendingOrderEntity
import com.example.finaltest.data.remote.firebase.FirebaseCollections
import com.example.finaltest.data.remote.firebase.FirestoreDataSource
import com.example.finaltest.domain.model.AiChat
import com.example.finaltest.domain.model.AiMessage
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
import com.example.finaltest.domain.repository.AiRepository
import com.example.finaltest.domain.repository.InventoryRepository
import com.example.finaltest.domain.repository.IotRepository
import com.example.finaltest.domain.repository.KitchenRepository
import com.example.finaltest.domain.repository.NotificationRepository
import com.example.finaltest.domain.repository.OrderRepository
import com.example.finaltest.domain.repository.PaymentRepository
import com.example.finaltest.domain.repository.ReportRepository
import com.example.finaltest.utils.DateTimeUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OrderRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource,
    private val pendingOrderDao: PendingOrderDao
) : OrderRepository {
    override fun observeOrders(restaurantId: String): Flow<List<Order>> {
        val query = firestore.firestore.collection(FirebaseCollections.ORDERS).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs -> docs.mapNotNull { it.toObject(Order::class.java)?.copy(id = it.id) } }
    }

    override fun observePendingOrders(): Flow<List<Order>> =
        pendingOrderDao.observePendingOrders().map { rows ->
            rows.map { Order(id = it.clientRequestId, restaurantId = it.restaurantId, syncStatus = it.syncStatus) }
        }

    override suspend fun createOrder(order: Order): String {
        val id = order.id.ifBlank { firestore.firestore.collection(FirebaseCollections.ORDERS).document().id }
        firestore.set(FirebaseCollections.ORDERS, id, order.copy(id = id, status = OrderStatus.NEW, totalAmount = order.items.sumOf { it.qty * it.price }))
        order.items.forEach { item ->
            val itemId = item.id.ifBlank { firestore.firestore.collection(FirebaseCollections.ORDER_ITEMS).document().id }
            firestore.set(FirebaseCollections.ORDER_ITEMS, itemId, item.copy(id = itemId, orderId = id))
        }
        return id
    }

    override suspend fun updateOrderStatus(orderId: String, status: OrderStatus) {
        firestore.update(FirebaseCollections.ORDERS, orderId, mapOf("status" to status.name))
    }

    override suspend fun cancelOrder(orderId: String, reason: String) {
        firestore.update(FirebaseCollections.ORDERS, orderId, mapOf("status" to OrderStatus.CANCELLED.name, "cancelReason" to reason))
    }

    override suspend fun queueOfflineOrder(order: Order) {
        pendingOrderDao.upsert(
            PendingOrderEntity(
                clientRequestId = order.id.ifBlank { UUID.randomUUID().toString() },
                restaurantId = order.restaurantId,
                payload = order.toString(),
                syncStatus = SyncStatus.PENDING,
                createdAt = DateTimeUtils.nowMillis()
            )
        )
    }
}

@Singleton
class KitchenRepositoryImpl @Inject constructor(
    private val orderRepository: OrderRepository,
    private val firestore: FirestoreDataSource
) : KitchenRepository {
    override fun observeKitchenOrders(restaurantId: String): Flow<List<Order>> =
        orderRepository.observeOrders(restaurantId).map { orders ->
            orders.filter { it.status in listOf(OrderStatus.NEW, OrderStatus.SENT_TO_KITCHEN, OrderStatus.PREPARING, OrderStatus.READY) }
        }

    override suspend fun updateItemStatus(orderId: String, itemId: String, status: String) {
        firestore.update(FirebaseCollections.ORDER_ITEMS, itemId, mapOf("status" to status))
        if (status == "ready") firestore.update(FirebaseCollections.ORDERS, orderId, mapOf("status" to OrderStatus.READY.name))
    }
}

@Singleton
class PaymentRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : PaymentRepository {
    override fun observePayments(restaurantId: String): Flow<List<Payment>> {
        val query = firestore.firestore.collection(FirebaseCollections.PAYMENTS).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs -> docs.mapNotNull { it.toObject(Payment::class.java)?.copy(id = it.id) } }
    }

    override suspend fun processPayment(payment: Payment): String {
        val id = payment.id.ifBlank { firestore.firestore.collection(FirebaseCollections.PAYMENTS).document().id }
        firestore.set(FirebaseCollections.PAYMENTS, id, payment.copy(id = id))
        if (payment.status == PaymentStatus.COMPLETED) {
            firestore.update(FirebaseCollections.ORDERS, payment.orderId, mapOf("paymentStatus" to PaymentStatus.COMPLETED.name))
        }
        return id
    }

    override suspend fun generateVietQr(orderId: String, amount: Long): String =
        "${Constants.VIETQR_MOCK_PREFIX}?orderId=$orderId&amount=$amount"

    override suspend fun updatePaymentStatus(paymentId: String, status: PaymentStatus) {
        firestore.update(FirebaseCollections.PAYMENTS, paymentId, mapOf("status" to status.name))
    }
}

@Singleton
class InventoryRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : InventoryRepository {
    override fun observeInventory(restaurantId: String): Flow<List<InventoryItem>> {
        val query = firestore.firestore.collection(FirebaseCollections.INVENTORY).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs -> docs.mapNotNull { it.toObject(InventoryItem::class.java)?.copy(id = it.id) } }
    }

    override fun observeSuppliers(restaurantId: String): Flow<List<Supplier>> {
        val query = firestore.firestore.collection(FirebaseCollections.SUPPLIERS).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs -> docs.mapNotNull { it.toObject(Supplier::class.java)?.copy(id = it.id) } }
    }

    override suspend fun saveIngredient(ingredient: Ingredient): String {
        val id = ingredient.id.ifBlank { firestore.firestore.collection(FirebaseCollections.INGREDIENTS).document().id }
        firestore.set(FirebaseCollections.INGREDIENTS, id, ingredient.copy(id = id))
        return id
    }

    override suspend fun saveSupplier(supplier: Supplier): String {
        val id = supplier.id.ifBlank { firestore.firestore.collection(FirebaseCollections.SUPPLIERS).document().id }
        firestore.set(FirebaseCollections.SUPPLIERS, id, supplier.copy(id = id))
        return id
    }

    override suspend fun stockIn(item: InventoryItem, quantity: Double) {
        firestore.set(FirebaseCollections.INVENTORY, item.id, item.copy(quantity = item.quantity + quantity))
    }

    override suspend fun stockOut(item: InventoryItem, quantity: Double) {
        firestore.set(FirebaseCollections.INVENTORY, item.id, item.copy(quantity = (item.quantity - quantity).coerceAtLeast(0.0)))
    }
}

@Singleton
class NotificationRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : NotificationRepository {
    override fun observeNotifications(restaurantId: String, userId: String): Flow<List<AppNotification>> {
        val query = firestore.firestore.collection(FirebaseCollections.NOTIFICATIONS).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(AppNotification::class.java)?.copy(id = it.id) }
                .filter { it.userId == null || it.userId == userId }
        }
    }

    override suspend fun markRead(notificationId: String) {
        firestore.update(FirebaseCollections.NOTIFICATIONS, notificationId, mapOf("read" to true))
    }

    override suspend fun send(notification: AppNotification): String =
        firestore.add(FirebaseCollections.NOTIFICATIONS, notification)
}

@Singleton
class ReportRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : ReportRepository {
    override fun observeDailyReport(restaurantId: String, date: String): Flow<RevenueReport?> {
        val query = firestore.firestore.collection(FirebaseCollections.REPORTS)
            .whereEqualTo("restaurantId", restaurantId)
            .whereEqualTo("date", date)
            .limit(1)
        return firestore.listenQuery(query).map { docs ->
            docs.firstOrNull()?.let { it.toObject(RevenueReport::class.java)?.copy(id = it.id) }
        }
    }
}

@Singleton
class AiRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : AiRepository {
    override fun observeChat(chatId: String): Flow<AiChat?> =
        firestore.listenDocument(FirebaseCollections.AI_CHATS, chatId).map { it?.toObject(AiChat::class.java)?.copy(id = it.id) }

    override suspend fun sendMessage(chatId: String, restaurantId: String, userId: String, message: String): AiChat {
        val reply = "Mock AI: I received your request: $message"
        val chat = AiChat(
            id = chatId,
            restaurantId = restaurantId,
            userId = userId,
            messages = listOf(
                AiMessage("user", message, DateTimeUtils.nowMillis()),
                AiMessage("assistant", reply, DateTimeUtils.nowMillis())
            )
        )
        firestore.set(FirebaseCollections.AI_CHATS, chatId, chat)
        return chat
    }
}

@Singleton
class IotRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : IotRepository {
    override fun observeDevices(restaurantId: String): Flow<List<IotDevice>> {
        val query = firestore.firestore.collection(FirebaseCollections.IOT_DEVICES).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs -> docs.mapNotNull { it.toObject(IotDevice::class.java)?.copy(id = it.id) } }
    }

    override fun observeSessions(restaurantId: String): Flow<List<Esp32Session>> {
        val query = firestore.firestore.collection(FirebaseCollections.ESP32_SESSIONS).whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs -> docs.mapNotNull { it.toObject(Esp32Session::class.java)?.copy(id = it.id) } }
    }

    override suspend fun registerDevice(device: IotDevice): String {
        val id = device.id.ifBlank { firestore.firestore.collection(FirebaseCollections.IOT_DEVICES).document().id }
        firestore.set(FirebaseCollections.IOT_DEVICES, id, device.copy(id = id, token = device.token.ifBlank { UUID.randomUUID().toString() }))
        return id
    }

    override suspend fun sendEvent(event: WebSocketEvent) {
        firestore.add("websocket_events", event)
    }
}
