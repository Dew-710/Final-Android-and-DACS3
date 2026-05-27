package com.example.finaltest.presentation.operations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finaltest.core.common.UiState
import com.example.finaltest.core.model.OrderStatus
import com.example.finaltest.core.model.PaymentStatus
import com.example.finaltest.domain.model.AiChat
import com.example.finaltest.domain.model.AppNotification
import com.example.finaltest.domain.model.InventoryItem
import com.example.finaltest.domain.model.IotDevice
import com.example.finaltest.domain.model.Order
import com.example.finaltest.domain.model.OrderItem
import com.example.finaltest.domain.model.Payment
import com.example.finaltest.domain.model.RevenueReport
import com.example.finaltest.domain.repository.AiRepository
import com.example.finaltest.domain.repository.InventoryRepository
import com.example.finaltest.domain.repository.IotRepository
import com.example.finaltest.domain.repository.KitchenRepository
import com.example.finaltest.domain.repository.NotificationRepository
import com.example.finaltest.domain.repository.OrderRepository
import com.example.finaltest.domain.repository.PaymentRepository
import com.example.finaltest.domain.repository.ReportRepository
import com.example.finaltest.utils.DateTimeUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

import kotlinx.coroutines.flow.map

@HiltViewModel
class OrderViewModel @Inject constructor(private val repository: OrderRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<Order>>>(UiState.Idle)
    val state: StateFlow<UiState<List<Order>>> = _state.asStateFlow()

    fun load(restaurantId: String) = viewModelScope.launch {
        repository.observeOrders(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load orders", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }

    fun loadUserOrders(restaurantId: String, customerId: String) = viewModelScope.launch {
        _state.value = UiState.Loading
        repository.observeOrders(restaurantId)
            .catch { _state.value = UiState.Error(it.message ?: "Cannot load orders", it) }
            .map { list -> list.filter { it.customerId == customerId } }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }

    fun createOrder(order: Order, onSuccess: () -> Unit = {}) = viewModelScope.launch {
        repository.createOrder(order)
        onSuccess()
    }

    fun createDemo(restaurantId: String, tableId: String? = null) = viewModelScope.launch {
        val order = Order(
            restaurantId = restaurantId,
            tableId = tableId,
            items = listOf(OrderItem(menuItemId = "demo", name = "Demo dish", qty = 1, price = 50000)),
            createdAt = DateTimeUtils.nowMillis()
        )
        repository.createOrder(order)
    }

    fun cancel(orderId: String, reason: String) = viewModelScope.launch { repository.cancelOrder(orderId, reason) }
    fun sendToKitchen(orderId: String) = viewModelScope.launch { repository.updateOrderStatus(orderId, OrderStatus.SENT_TO_KITCHEN) }
}

@HiltViewModel
class KitchenBoardViewModel @Inject constructor(private val repository: KitchenRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<Order>>>(UiState.Idle)
    val state: StateFlow<UiState<List<Order>>> = _state.asStateFlow()
    fun load(restaurantId: String) = viewModelScope.launch {
        repository.observeKitchenOrders(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load kitchen", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }
    fun markReady(orderId: String, itemId: String) = viewModelScope.launch { repository.updateItemStatus(orderId, itemId, "ready") }
    fun updateItemStatus(orderId: String, itemId: String, status: String) = viewModelScope.launch {
        repository.updateItemStatus(orderId, itemId, status)
    }
}

@HiltViewModel
class PaymentViewModel @Inject constructor(private val repository: PaymentRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<Payment>>>(UiState.Idle)
    val state: StateFlow<UiState<List<Payment>>> = _state.asStateFlow()
    var lastQr = MutableStateFlow("")
        private set
    fun load(restaurantId: String) = viewModelScope.launch {
        repository.observePayments(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load payments", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }
    fun payCash(orderId: String, restaurantId: String, amount: Long) = viewModelScope.launch {
        repository.processPayment(Payment(orderId = orderId, restaurantId = restaurantId, method = "cash", amount = amount, status = PaymentStatus.COMPLETED, paidAt = DateTimeUtils.nowMillis()))
    }
    fun generateQr(orderId: String, amount: Long) = viewModelScope.launch { lastQr.value = repository.generateVietQr(orderId, amount) }
}

@HiltViewModel
class InventoryViewModel @Inject constructor(private val repository: InventoryRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<InventoryItem>>>(UiState.Idle)
    val state: StateFlow<UiState<List<InventoryItem>>> = _state.asStateFlow()
    fun load(restaurantId: String) = viewModelScope.launch {
        repository.observeInventory(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load inventory", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }
}

@HiltViewModel
class NotificationViewModel @Inject constructor(private val repository: NotificationRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<AppNotification>>>(UiState.Idle)
    val state: StateFlow<UiState<List<AppNotification>>> = _state.asStateFlow()
    fun load(restaurantId: String, userId: String) = viewModelScope.launch {
        repository.observeNotifications(restaurantId, userId).catch { _state.value = UiState.Error(it.message ?: "Cannot load notifications", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }
    fun markRead(id: String) = viewModelScope.launch { repository.markRead(id) }
}

@HiltViewModel
class ReportViewModel @Inject constructor(private val repository: ReportRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<RevenueReport>>(UiState.Idle)
    val state: StateFlow<UiState<RevenueReport>> = _state.asStateFlow()
    fun load(restaurantId: String, date: String = DateTimeUtils.formatDate(DateTimeUtils.today())) = viewModelScope.launch {
        repository.observeDailyReport(restaurantId, date).catch { _state.value = UiState.Error(it.message ?: "Cannot load report", it) }
            .collect { _state.value = it?.let { report -> UiState.Success(report) } ?: UiState.Empty }
    }
}

@HiltViewModel
class AiAssistantViewModel @Inject constructor(private val repository: AiRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<AiChat>>(UiState.Idle)
    val state: StateFlow<UiState<AiChat>> = _state.asStateFlow()
    fun send(chatId: String, restaurantId: String, userId: String, message: String) = viewModelScope.launch {
        _state.value = UiState.Loading
        runCatching { repository.sendMessage(chatId, restaurantId, userId, message) }
            .onSuccess { _state.value = UiState.Success(it) }
            .onFailure { _state.value = UiState.Error(it.message ?: "AI failed", it) }
    }
}

@HiltViewModel
class IotViewModel @Inject constructor(private val repository: IotRepository) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<IotDevice>>>(UiState.Idle)
    val state: StateFlow<UiState<List<IotDevice>>> = _state.asStateFlow()
    fun load(restaurantId: String) = viewModelScope.launch {
        repository.observeDevices(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load devices", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }
    fun register(restaurantId: String) = viewModelScope.launch {
        repository.registerDevice(IotDevice(restaurantId = restaurantId, name = "Kitchen ESP32"))
    }
}
