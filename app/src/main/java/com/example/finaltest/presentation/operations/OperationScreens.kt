package com.example.finaltest.presentation.operations

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.finaltest.core.common.UiState

@Composable
fun OrderScreen(restaurantId: String, viewModel: OrderViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    ModuleListScreen("Orders", state, addLabel = "Create demo order", onAdd = { viewModel.createDemo(restaurantId) }) {
        Text("#${it.id.takeLast(6)} ${it.status} - ${it.totalAmount} VND")
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { viewModel.sendToKitchen(it.id) }) { Text("Kitchen") }
            Button(onClick = { viewModel.cancel(it.id, "Customer request") }) { Text("Cancel") }
        }
    }
}

@Composable
fun KitchenBoardScreen(restaurantId: String, viewModel: KitchenBoardViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    ModuleListScreen("Kitchen Display", state, dark = true) {
        Text("#${it.id.takeLast(6)} ${it.status}", color = Color.White, style = MaterialTheme.typography.headlineSmall)
        Text("${it.items.size} items", color = Color(0xFF67E8F9))
    }
}

@Composable
fun PaymentScreen(restaurantId: String, viewModel: PaymentViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val qr by viewModel.lastQr.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Checkout", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { viewModel.generateQr("demo-order", 50000) }) { Text("Generate VietQR mock") }
        if (qr.isNotBlank()) Text(qr)
        StateRows(state) { Text("${it.method} ${it.amount} - ${it.status}") }
    }
}

@Composable
fun InventoryScreen(restaurantId: String, viewModel: InventoryViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    ModuleListScreen("Inventory", state) {
        Text("${it.name}: ${it.quantity} ${it.unit}")
        if (it.quantity <= it.minThreshold) Text("Low stock", color = MaterialTheme.colorScheme.error)
    }
}

@Composable
fun NotificationScreen(restaurantId: String, userId: String, viewModel: NotificationViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId, userId) { viewModel.load(restaurantId, userId) }
    ModuleListScreen("Notifications", state) {
        Text(it.title)
        Text(it.body, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun ReportScreen(restaurantId: String, viewModel: ReportViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Daily Report", style = MaterialTheme.typography.headlineSmall)
        when (val value = state) {
            is UiState.Success -> {
                Text("Revenue: ${value.data.revenue} VND")
                Text("Orders: ${value.data.orderCount}")
                Text("PDF/Excel export placeholder")
            }
            UiState.Empty -> Text("No report yet")
            is UiState.Error -> Text(value.message, color = MaterialTheme.colorScheme.error)
            else -> Text("Loading")
        }
    }
}

@Composable
fun AiAssistantScreen(restaurantId: String, userId: String, viewModel: AiAssistantViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var message by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("AI Assistant", style = MaterialTheme.typography.headlineSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { message = "Today revenue?" }) { Text("Revenue") }
            Button(onClick = { message = "Low stock?" }) { Text("Stock") }
        }
        OutlinedTextField(message, { message = it }, Modifier.fillMaxWidth(), label = { Text("Ask AI") })
        Button(onClick = { viewModel.send("default_$userId", restaurantId, userId, message) }) { Text("Send") }
        if (state is UiState.Success) {
            (state as UiState.Success).data.messages.forEach { Text("${it.role}: ${it.content}") }
        }
        Text("Fallback to staff available when AI cannot answer")
    }
}

@Composable
fun IotDeviceScreen(restaurantId: String, viewModel: IotViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    ModuleListScreen("ESP32 Devices", state, addLabel = "Register ESP32", onAdd = { viewModel.register(restaurantId) }) {
        Text("${it.name} - ${it.status}")
        Text("Token: ${it.token.take(8)}...")
    }
}

@Composable
private fun <T> ModuleListScreen(
    title: String,
    state: UiState<List<T>>,
    dark: Boolean = false,
    addLabel: String? = null,
    onAdd: (() -> Unit)? = null,
    row: @Composable (T) -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(if (dark) Color(0xFF020617) else Color.Transparent)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, color = if (dark) Color.White else MaterialTheme.colorScheme.onBackground)
        if (addLabel != null && onAdd != null) Button(onClick = onAdd) { Text(addLabel) }
        StateRows(state, dark, row)
    }
}

@Composable
private fun <T> StateRows(state: UiState<List<T>>, dark: Boolean = false, row: @Composable (T) -> Unit) {
    when (state) {
        UiState.Loading -> Text("Loading")
        UiState.Empty -> Text("No data", color = if (dark) Color.White else MaterialTheme.colorScheme.onBackground)
        is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
        is UiState.Success -> LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(state.data) { item ->
                Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) { row(item) }
                }
            }
        }
        else -> Unit
    }
}
