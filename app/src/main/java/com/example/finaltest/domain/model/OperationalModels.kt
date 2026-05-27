package com.example.finaltest.domain.model

import com.example.finaltest.core.model.OrderStatus
import com.example.finaltest.core.model.PaymentStatus
import com.example.finaltest.core.sync.SyncStatus

data class OrderItem(
    val id: String = "",
    val orderId: String = "",
    val menuItemId: String = "",
    val name: String = "",
    val qty: Int = 1,
    val price: Long = 0L,
    val status: String = "new",
    val note: String = ""
)

data class Order(
    val id: String = "",
    val restaurantId: String = "",
    val tableId: String? = null,
    val customerId: String? = null,
    val staffId: String? = null,
    val items: List<OrderItem> = emptyList(),
    val status: OrderStatus = OrderStatus.DRAFT,
    val paymentStatus: PaymentStatus = PaymentStatus.UNPAID,
    val totalAmount: Long = items.sumOf { it.qty * it.price },
    val cancelReason: String = "",
    val syncStatus: SyncStatus = SyncStatus.SYNCED,
    val createdAt: Long = 0L
)

data class Payment(
    val id: String = "",
    val orderId: String = "",
    val restaurantId: String = "",
    val method: String = "cash",
    val amount: Long = 0L,
    val status: PaymentStatus = PaymentStatus.PENDING,
    val vietQrPayload: String = "",
    val invoiceUrl: String = "",
    val paidAt: Long = 0L
)

data class Ingredient(
    val id: String = "",
    val restaurantId: String = "",
    val name: String = "",
    val unit: String = "unit",
    val costPrice: Long = 0L,
    val supplierId: String = "",
    val expiresAt: Long = 0L
)

data class InventoryItem(
    val id: String = "",
    val restaurantId: String = "",
    val ingredientId: String = "",
    val name: String = "",
    val quantity: Double = 0.0,
    val unit: String = "unit",
    val minThreshold: Double = 0.0
)

data class Supplier(
    val id: String = "",
    val restaurantId: String = "",
    val name: String = "",
    val phone: String = "",
    val address: String = ""
)

data class AppNotification(
    val id: String = "",
    val restaurantId: String = "",
    val userId: String? = null,
    val role: String? = null,
    val title: String = "",
    val body: String = "",
    val type: String = "",
    val read: Boolean = false,
    val createdAt: Long = 0L
)

data class RevenueReport(
    val id: String = "",
    val restaurantId: String = "",
    val date: String = "",
    val revenue: Long = 0L,
    val orderCount: Int = 0,
    val bestSelling: Map<String, Int> = emptyMap(),
    val staffPerformance: Map<String, Long> = emptyMap(),
    val tableOccupancy: Map<String, Int> = emptyMap()
)

data class AiMessage(
    val role: String = "user",
    val content: String = "",
    val createdAt: Long = 0L
)

data class AiChat(
    val id: String = "",
    val restaurantId: String = "",
    val userId: String = "",
    val messages: List<AiMessage> = emptyList()
)

data class IotDevice(
    val id: String = "",
    val restaurantId: String = "",
    val name: String = "",
    val type: String = "kitchen_display",
    val token: String = "",
    val status: String = "offline",
    val lastSeenAt: Long = 0L
)

data class Esp32Session(
    val id: String = "",
    val deviceId: String = "",
    val restaurantId: String = "",
    val status: String = "connected",
    val ip: String = "",
    val connectedAt: Long = 0L,
    val disconnectedAt: Long = 0L
)

data class WebSocketEvent(
    val type: String = "",
    val restaurantId: String = "",
    val orderId: String = "",
    val payload: Map<String, String> = emptyMap()
)

data class Reservation(
    val id: String = "",
    val restaurantId: String = "",
    val tableId: String = "",
    val tableName: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val customerPhone: String = "",
    val numberOfGuests: Int = 2,
    val reservationTime: Long = 0L,
    val status: String = "PENDING", // PENDING, CONFIRMED, CHECKED_IN, CANCELLED
    val note: String = "",
    val createdAt: Long = 0L
)

