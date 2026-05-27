package com.example.finaltest.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.finaltest.core.common.UiState
import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus
import com.example.finaltest.core.model.OrderStatus
import com.example.finaltest.core.model.PaymentStatus
import com.example.finaltest.domain.model.*
import com.example.finaltest.navigation.Routes
import com.example.finaltest.presentation.auth.AuthViewModel
import com.example.finaltest.presentation.management.TableViewModel
import com.example.finaltest.presentation.management.MenuViewModel
import com.example.finaltest.presentation.management.StaffViewModel
import com.example.finaltest.presentation.operations.OrderViewModel
import com.example.finaltest.presentation.operations.PaymentViewModel
import com.example.finaltest.presentation.operations.ReportViewModel
import com.example.finaltest.presentation.operations.KitchenBoardViewModel
import com.example.finaltest.utils.DateTimeUtils
import kotlinx.coroutines.launch
import java.util.*

private const val DEFAULT_RESTAURANT_ID = "demo_restaurant"

// -------------------------------------------------------------
// CUSTOMER HOME SCREEN
// -------------------------------------------------------------
@Composable
fun CustomerHomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel(),
    tableViewModel: TableViewModel = hiltViewModel(),
    menuViewModel: MenuViewModel = hiltViewModel(),
    orderViewModel: OrderViewModel = hiltViewModel()
) {
    val authState by authViewModel.state.collectAsState()
    val user = (authState as? UiState.Success)?.data

    var activeTab by remember { mutableStateOf(0) } // 0: Menu, 1: Book Table, 2: History, 3: Profile

    val restaurantId = user?.restaurantId ?: DEFAULT_RESTAURANT_ID
    val customerId = user?.id ?: ""

    // Initial Loading
    LaunchedEffect(restaurantId, customerId) {
        menuViewModel.load(restaurantId)
        tableViewModel.load(restaurantId)
        if (customerId.isNotEmpty()) {
            tableViewModel.loadUserReservations(customerId)
            orderViewModel.loadUserOrders(restaurantId, customerId)
        }
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    icon = { Icon(Icons.Default.Menu, contentDescription = "Menu", tint = if (activeTab == 0) Color(0xFF0F766E) else Color.Gray) },
                    label = { Text("Menu", color = if (activeTab == 0) Color(0xFF0F766E) else Color.Gray) }
                )
                NavigationBarItem(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Đặt Bàn", tint = if (activeTab == 1) Color(0xFF0F766E) else Color.Gray) },
                    label = { Text("Đặt Bàn", color = if (activeTab == 1) Color(0xFF0F766E) else Color.Gray) }
                )
                NavigationBarItem(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    icon = { Icon(Icons.Default.History, contentDescription = "Lịch Sử", tint = if (activeTab == 2) Color(0xFF0F766E) else Color.Gray) },
                    label = { Text("Lịch Sử", color = if (activeTab == 2) Color(0xFF0F766E) else Color.Gray) }
                )
                NavigationBarItem(
                    selected = activeTab == 3,
                    onClick = { activeTab = 3 },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Cá Nhân", tint = if (activeTab == 3) Color(0xFF0F766E) else Color.Gray) },
                    label = { Text("Cá Nhân", color = if (activeTab == 3) Color(0xFF0F766E) else Color.Gray) }
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC)) // Rich Bright Slate
                .padding(paddingValues)
        ) {
            when (activeTab) {
                0 -> CustomerMenuTab(restaurantId, menuViewModel, orderViewModel, tableViewModel, customerId)
                1 -> CustomerBookingTab(restaurantId, tableViewModel, user)
                2 -> CustomerHistoryTab(restaurantId, customerId, tableViewModel, orderViewModel)
                3 -> CustomerProfileTab(user, authViewModel, navController)
            }
        }
    }
}

@Composable
fun CustomerMenuTab(
    restaurantId: String,
    menuViewModel: MenuViewModel,
    orderViewModel: OrderViewModel,
    tableViewModel: TableViewModel,
    customerId: String
) {
    val menuState by menuViewModel.menuState.collectAsState()
    val categoryState by menuViewModel.categoryState.collectAsState()
    val tablesState by tableViewModel.state.collectAsState()

    var selectedCategoryId by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }

    var selectedDishForOrder by remember { mutableStateOf<MenuItem?>(null) }
    var orderQuantity by remember { mutableStateOf(1) }
    var targetTableId by remember { mutableStateOf("Takeaway") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Lotus Bistro Menu",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF0F766E),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Search Bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            placeholder = { Text("Tìm món ăn...", color = Color.Gray) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = Color.Gray) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(0xFF1E293B),
                unfocusedTextColor = Color(0xFF1E293B),
                focusedBorderColor = Color(0xFF0F766E),
                unfocusedBorderColor = Color.Gray
            ),
            singleLine = true
        )

        // Categories Row
        when (val cats = categoryState) {
            is UiState.Success -> {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategoryId.isEmpty(),
                            onClick = { selectedCategoryId = "" },
                            label = { Text("Tất cả", color = if (selectedCategoryId.isEmpty()) Color.White else Color(0xFF475569)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF0F766E)
                            )
                        )
                    }
                    items(cats.data) { cat ->
                        FilterChip(
                            selected = selectedCategoryId == cat.id,
                            onClick = { selectedCategoryId = cat.id },
                            label = { Text(cat.name, color = if (selectedCategoryId == cat.id) Color.White else Color(0xFF475569)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF0F766E)
                            )
                        )
                    }
                }
            }
            else -> {}
        }

        // Dishes List
        when (val dishes = menuState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF0F766E)) }
            is UiState.Success -> {
                val filteredList = dishes.data.filter { item ->
                    (selectedCategoryId.isEmpty() || item.categoryId == selectedCategoryId) &&
                            (searchQuery.isEmpty() || item.name.contains(searchQuery, ignoreCase = true))
                }

                if (filteredList.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Không tìm thấy món ăn nào", color = Color.Gray)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(filteredList) { dish ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(dish.name, style = MaterialTheme.typography.titleMedium, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                                        Text(dish.description, style = MaterialTheme.typography.bodySmall, color = Color(0xFF64748B))
                                        Spacer(Modifier.height(6.dp))
                                        Text("${dish.price.toInt()}đ", style = MaterialTheme.typography.bodyMedium, color = Color(0xFF0F766E), fontWeight = FontWeight.Bold)
                                    }
                                    Button(
                                        onClick = {
                                            selectedDishForOrder = dish
                                            orderQuantity = 1
                                        },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E)),
                                        enabled = dish.available
                                    ) {
                                        Icon(Icons.Default.ShoppingCart, contentDescription = "Order", tint = Color.White)
                                        Spacer(Modifier.width(4.dp))
                                        Text("Gọi món", color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Chưa có menu dữ liệu. Hãy bấm Seed Database ở trang Login.", color = Color.Gray, textAlign = TextAlign.Center)
                }
            }
        }
    }

    // Call food order Dialog
    selectedDishForOrder?.let { dish ->
        Dialog(onDismissRequest = { selectedDishForOrder = null }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Gọi món: ${dish.name}", style = MaterialTheme.typography.titleLarge, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(16.dp))

                    // Quantity selector
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        IconButton(onClick = { if (orderQuantity > 1) orderQuantity-- }) {
                            Icon(Icons.Default.Close, contentDescription = "Minus", tint = Color(0xFF0F766E))
                        }
                        Text("$orderQuantity", style = MaterialTheme.typography.titleLarge, color = Color(0xFF1E293B))
                        IconButton(onClick = { orderQuantity++ }) {
                            Icon(Icons.Default.Add, contentDescription = "Plus", tint = Color(0xFF0F766E))
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // Table Selector
                    Text("Chọn Bàn Ăn:", color = Color(0xFF475569), style = MaterialTheme.typography.bodyMedium)
                    Spacer(Modifier.height(8.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { targetTableId = "Takeaway" },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (targetTableId == "Takeaway") Color(0xFF0F766E) else Color(0xFFE2E8F0)
                            )
                        ) {
                            Text("Mang về (Takeaway)", color = if (targetTableId == "Takeaway") Color.White else Color(0xFF475569))
                        }

                        // Get tables list
                        if (tablesState is UiState.Success) {
                            val tablesList = (tablesState as UiState.Success<List<RestaurantTable>>).data
                            if (tablesList.isNotEmpty()) {
                                var expanded by remember { mutableStateOf(false) }
                                Box {
                                    Button(
                                        onClick = { expanded = true },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (targetTableId != "Takeaway") Color(0xFF0F766E) else Color(0xFFE2E8F0)
                                        )
                                    ) {
                                        Text(
                                            text = if (targetTableId != "Takeaway") "Bàn: $targetTableId" else "Chọn Bàn",
                                            color = if (targetTableId != "Takeaway") Color.White else Color(0xFF475569)
                                        )
                                    }
                                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                        tablesList.forEach { tbl ->
                                            DropdownMenuItem(
                                                text = { Text("Bàn ${tbl.code} (${tbl.area})") },
                                                onClick = {
                                                    targetTableId = tbl.code
                                                    expanded = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(24.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(
                            onClick = { selectedDishForOrder = null },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF64748B))
                        ) { Text("Hủy") }

                        Button(
                            onClick = {
                                val order = Order(
                                    restaurantId = restaurantId,
                                    tableId = if (targetTableId == "Takeaway") null else targetTableId,
                                    customerId = customerId,
                                    items = listOf(
                                        OrderItem(
                                            menuItemId = dish.id,
                                            name = dish.name,
                                            qty = orderQuantity,
                                            price = dish.price
                                        )
                                    ),
                                    status = OrderStatus.NEW,
                                    paymentStatus = PaymentStatus.UNPAID,
                                    createdAt = DateTimeUtils.nowMillis()
                                )
                                orderViewModel.createOrder(order) {
                                    // Change table status to occupied if seated
                                    if (targetTableId != "Takeaway" && tablesState is UiState.Success) {
                                        val match = (tablesState as UiState.Success<List<RestaurantTable>>).data.find { it.code == targetTableId }
                                        if (match != null) {
                                            tableViewModel.updateStatus(match.id, TableStatus.OCCUPIED)
                                        }
                                    }
                                }
                                selectedDishForOrder = null
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E))
                        ) { Text("Xác nhận", color = Color.White) }
                    }
                }
            }
        }
    }
}

@Composable
fun CustomerBookingTab(
    restaurantId: String,
    tableViewModel: TableViewModel,
    user: AppUser?
) {
    val tablesState by tableViewModel.state.collectAsState()

    var showBookingDialog by remember { mutableStateOf<RestaurantTable?>(null) }
    var bookName by remember { mutableStateOf(user?.name ?: "") }
    var bookPhone by remember { mutableStateOf(user?.phone ?: "") }
    var guestsCount by remember { mutableStateOf(2) }
    var bookTimeText by remember { mutableStateOf("19:00") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Đặt Bàn Trước",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF0F766E),
            fontWeight = FontWeight.Bold
        )
        Text("Chọn bàn còn trống trong danh sách để đặt trước:", color = Color(0xFF475569), style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(16.dp))

        when (val tblState = tablesState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF0F766E)) }
            is UiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(tblState.data) { table ->
                        val isAvailable = table.status == TableStatus.AVAILABLE
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isAvailable) Color.White else Color(0xFFF1F5F9)
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = if (isAvailable) 2.dp else 0.dp
                            ),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable(enabled = isAvailable) { showBookingDialog = table }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("Bàn ${table.code}", style = MaterialTheme.typography.titleMedium, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                                    val badgeColors = when (table.status) {
                                        TableStatus.AVAILABLE -> Pair(Color(0xFFD1FAE5), Color(0xFF065F46))
                                        TableStatus.OCCUPIED -> Pair(Color(0xFFFFE4E6), Color(0xFF9F1239))
                                        TableStatus.RESERVED -> Pair(Color(0xFFFEF3C7), Color(0xFF92400E))
                                        else -> Pair(Color(0xFFE2E8F0), Color(0xFF475569))
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(badgeColors.first)
                                            .padding(horizontal = 6.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = if (table.status == TableStatus.AVAILABLE) "Trống" else if (table.status == TableStatus.OCCUPIED) "Bận" else "Đã Đặt",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = badgeColors.second,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Spacer(Modifier.height(8.dp))
                                Text("Khu vực: ${table.area}", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
                                Text("Sức chứa: ${table.capacity} người", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
            else -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Không có dữ liệu bàn ăn.", color = Color.Gray)
                }
            }
        }
    }

    showBookingDialog?.let { table ->
        Dialog(onDismissRequest = { showBookingDialog = null }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Đặt Bàn ${table.code}", style = MaterialTheme.typography.titleLarge, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        value = bookName,
                        onValueChange = { bookName = it },
                        label = { Text("Tên người đặt") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color(0xFF1E293B),
                            unfocusedTextColor = Color(0xFF1E293B),
                            focusedBorderColor = Color(0xFF0F766E)
                        )
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = bookPhone,
                        onValueChange = { bookPhone = it },
                        label = { Text("Số điện thoại") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color(0xFF1E293B),
                            unfocusedTextColor = Color(0xFF1E293B),
                            focusedBorderColor = Color(0xFF0F766E)
                        )
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = bookTimeText,
                        onValueChange = { bookTimeText = it },
                        label = { Text("Giờ đến (ví dụ: 19:30)") },
                        modifier = Modifier.fillMaxWidth(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color(0xFF1E293B),
                            unfocusedTextColor = Color(0xFF1E293B),
                            focusedBorderColor = Color(0xFF0F766E)
                        )
                    )
                    Spacer(Modifier.height(16.dp))

                    Text("Số khách đi cùng: $guestsCount người", color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(vertical = 8.dp)
                    ) {
                        listOf(2, 4, 6, 8).forEach { qty ->
                            Button(
                                onClick = { guestsCount = qty },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (guestsCount == qty) Color(0xFF0F766E) else Color(0xFFE2E8F0)
                                )
                            ) {
                                Text("$qty", color = if (guestsCount == qty) Color.White else Color(0xFF475569))
                            }
                        }
                    }

                    Spacer(Modifier.height(20.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(
                            onClick = { showBookingDialog = null },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF64748B))
                        ) { Text("Hủy") }

                        Button(
                            onClick = {
                                val reservation = Reservation(
                                    restaurantId = restaurantId,
                                    tableId = table.id,
                                    tableName = table.code,
                                    customerId = user?.id ?: "",
                                    customerName = bookName,
                                    customerPhone = bookPhone,
                                    numberOfGuests = guestsCount,
                                    reservationTime = DateTimeUtils.nowMillis() + 3600000, // mock +1h
                                    status = "PENDING",
                                    createdAt = DateTimeUtils.nowMillis()
                                )
                                tableViewModel.bookTable(reservation) {
                                    tableViewModel.loadUserReservations(user?.id ?: "")
                                }
                                showBookingDialog = null
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E))
                        ) { Text("Đặt Ngay", color = Color.White) }
                    }
                }
            }
        }
    }
}

@Composable
fun CustomerHistoryTab(
    restaurantId: String,
    customerId: String,
    tableViewModel: TableViewModel,
    orderViewModel: OrderViewModel
) {
    val reservationsState by tableViewModel.reservationsState.collectAsState()
    val ordersState by orderViewModel.state.collectAsState()

    var historySubTab by remember { mutableStateOf(0) } // 0: Reservations, 1: Orders

    LaunchedEffect(customerId) {
        if (customerId.isNotEmpty()) {
            tableViewModel.loadUserReservations(customerId)
            orderViewModel.loadUserOrders(restaurantId, customerId)
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Lịch Sử Hoạt Động",
            style = MaterialTheme.typography.headlineMedium,
            color = Color(0xFF0F766E),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        TabRow(
            selectedTabIndex = historySubTab,
            containerColor = Color.White,
            contentColor = Color(0xFF0F766E)
        ) {
            Tab(
                selected = historySubTab == 0,
                onClick = { historySubTab = 0 },
                text = { Text("Lịch Đặt Bàn", color = if (historySubTab == 0) Color(0xFF0F766E) else Color.Gray, fontWeight = FontWeight.Bold) }
            )
            Tab(
                selected = historySubTab == 1,
                onClick = { historySubTab = 1 },
                text = { Text("Đơn Gọi Món", color = if (historySubTab == 1) Color(0xFF0F766E) else Color.Gray, fontWeight = FontWeight.Bold) }
            )
        }

        Spacer(Modifier.height(16.dp))

        if (historySubTab == 0) {
            // Reservations List
            when (val bookings = reservationsState) {
                is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF0F766E)) }
                is UiState.Success -> {
                    if (bookings.data.isEmpty()) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Bạn chưa đặt bàn nào.", color = Color.Gray) }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(bookings.data) { book ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    shape = RoundedCornerShape(16.dp),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("Bàn: ${book.tableName}", style = MaterialTheme.typography.titleMedium, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                                            val badgeColors = when (book.status) {
                                                "PENDING" -> Pair(Color(0xFFFEF3C7), Color(0xFFB45309))
                                                "CONFIRMED" -> Pair(Color(0xFFDBEAFE), Color(0xFF1D4ED8))
                                                "CHECKED_IN" -> Pair(Color(0xFFD1FAE5), Color(0xFF047857))
                                                else -> Pair(Color(0xFFF1F5F9), Color(0xFF64748B))
                                            }
                                            Box(
                                                modifier = Modifier
                                                    .clip(RoundedCornerShape(4.dp))
                                                    .background(badgeColors.first)
                                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                            ) {
                                                Text(
                                                    text = if (book.status == "PENDING") "Đang chờ" else if (book.status == "CONFIRMED") "Đã Xác Nhận" else "Đã Nhận Bàn",
                                                    color = badgeColors.second,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }
                                        Spacer(Modifier.height(8.dp))
                                        Text("Khách: ${book.numberOfGuests} người", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
                                        Text("Thời gian: ${DateTimeUtils.formatMillis(book.reservationTime)}", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }
                else -> { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Chưa có lịch sử đặt bàn.", color = Color.Gray) } }
            }
        } else {
            // Orders List
            when (val orders = ordersState) {
                is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF0F766E)) }
                is UiState.Success -> {
                    if (orders.data.isEmpty()) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Bạn chưa có đơn đặt món nào.", color = Color.Gray) }
                    } else {
                        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(orders.data) { ord ->
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    shape = RoundedCornerShape(16.dp),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("Hóa Đơn: #${ord.id.takeLast(8)}", style = MaterialTheme.typography.titleMedium, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
                                            Text(
                                                text = ord.status.name,
                                                color = Color(0xFF0F766E),
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(Modifier.height(8.dp))
                                        ord.items.forEach { item ->
                                            Text("• ${item.name} (x${item.qty})", color = Color(0xFF475569), style = MaterialTheme.typography.bodySmall)
                                        }
                                        Spacer(Modifier.height(8.dp))
                                        Text("Tổng tiền: ${ord.totalAmount.toInt()}đ", color = Color(0xFFE11D48), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                    }
                                }
                            }
                        }
                    }
                }
                else -> { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Chưa có lịch sử đơn hàng.", color = Color.Gray) } }
            }
        }
    }
}

@Composable
fun CustomerProfileTab(
    user: AppUser?,
    authViewModel: AuthViewModel,
    navController: NavController
) {
    var editName by remember { mutableStateOf(user?.name ?: "") }
    var editPhone by remember { mutableStateOf(user?.phone ?: "") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.Person, contentDescription = "Avatar", tint = Color(0xFF0F766E), modifier = Modifier.size(96.dp))
        Spacer(Modifier.height(16.dp))

        Text(user?.email ?: "customer@demo.com", style = MaterialTheme.typography.titleMedium, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold)
        Text("Vai trò: CUSTOMER", style = MaterialTheme.typography.bodySmall, color = Color.Gray)

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = editName,
            onValueChange = { editName = it },
            label = { Text("Tên hiển thị") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(0xFF1E293B),
                unfocusedTextColor = Color(0xFF1E293B),
                focusedBorderColor = Color(0xFF0F766E)
            )
        )
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = editPhone,
            onValueChange = { editPhone = it },
            label = { Text("Số điện thoại") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(0xFF1E293B),
                unfocusedTextColor = Color(0xFF1E293B),
                focusedBorderColor = Color(0xFF0F766E)
            )
        )

        Spacer(Modifier.height(24.dp))

        Button(
            onClick = {
                if (user != null) {
                    authViewModel.updateProfile(user.id, editName, editPhone)
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E)),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Lưu Thay Đổi", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(12.dp))

        OutlinedButton(
            onClick = {
                authViewModel.logout()
                navController.navigate(Routes.LOGIN) {
                    popUpTo(0)
                }
            },
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Đăng Xuất")
        }
    }
}


// -------------------------------------------------------------
// STAFF / WAITER POS HOME SCREEN
// -------------------------------------------------------------
@Composable
fun WaiterHomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel(),
    tableViewModel: TableViewModel = hiltViewModel(),
    orderViewModel: OrderViewModel = hiltViewModel(),
    menuViewModel: MenuViewModel = hiltViewModel(),
    paymentViewModel: PaymentViewModel = hiltViewModel()
) {
    var activeTab by remember { mutableStateOf(0) } // 0: Table Map, 1: Reservations, 2: Active Orders

    LaunchedEffect(Unit) {
        tableViewModel.load(DEFAULT_RESTAURANT_ID)
        tableViewModel.loadReservations(DEFAULT_RESTAURANT_ID)
        orderViewModel.load(DEFAULT_RESTAURANT_ID)
        menuViewModel.load(DEFAULT_RESTAURANT_ID)
    }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Bàn ăn", tint = if (activeTab == 0) Color(0xFF4F46E5) else Color.Gray) },
                    label = { Text("Bàn Ăn", color = if (activeTab == 0) Color(0xFF4F46E5) else Color.Gray) }
                )
                NavigationBarItem(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    icon = { Icon(Icons.Default.Notifications, contentDescription = "Đặt chỗ", tint = if (activeTab == 1) Color(0xFF4F46E5) else Color.Gray) },
                    label = { Text("Lịch Đặt", color = if (activeTab == 1) Color(0xFF4F46E5) else Color.Gray) }
                )
                NavigationBarItem(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Đơn hàng", tint = if (activeTab == 2) Color(0xFF4F46E5) else Color.Gray) },
                    label = { Text("Đơn Hàng", color = if (activeTab == 2) Color(0xFF4F46E5) else Color.Gray) }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC)) // Premium Slate 50
                .padding(padding)
        ) {
            when (activeTab) {
                0 -> StaffTableMapTab(tableViewModel, orderViewModel, menuViewModel, paymentViewModel)
                1 -> StaffReservationsTab(tableViewModel)
                2 -> StaffActiveOrdersTab(orderViewModel)
            }
        }
    }
}

@Composable
fun StaffTableMapTab(
    tableViewModel: TableViewModel,
    orderViewModel: OrderViewModel,
    menuViewModel: MenuViewModel,
    paymentViewModel: PaymentViewModel
) {
    val tablesState by tableViewModel.state.collectAsState()
    val ordersState by orderViewModel.state.collectAsState()
    val menuState by menuViewModel.menuState.collectAsState()

    var selectedTable by remember { mutableStateOf<RestaurantTable?>(null) }
    var showOrderDialog by remember { mutableStateOf(false) }
    var selectedDishes = remember { mutableStateMapOf<String, Int>() } // DishId -> Qty

    var showCheckoutDialog by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Sơ Đồ Bàn Ăn", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
            IconButton(onClick = { tableViewModel.load(DEFAULT_RESTAURANT_ID) }) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = Color(0xFF4F46E5))
            }
        }
        Spacer(Modifier.height(8.dp))

        // Status Legend Bar
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(10.dp).clip(androidx.compose.foundation.shape.CircleShape).background(Color(0xFF10B981)))
                Spacer(Modifier.width(6.dp))
                Text("Trống", style = MaterialTheme.typography.bodySmall, color = Color(0xFF64748B), fontWeight = FontWeight.Medium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(10.dp).clip(androidx.compose.foundation.shape.CircleShape).background(Color(0xFFEF4444)))
                Spacer(Modifier.width(6.dp))
                Text("Có khách", style = MaterialTheme.typography.bodySmall, color = Color(0xFF64748B), fontWeight = FontWeight.Medium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(10.dp).clip(androidx.compose.foundation.shape.CircleShape).background(Color(0xFFF59E0B)))
                Spacer(Modifier.width(6.dp))
                Text("Đã đặt trước", style = MaterialTheme.typography.bodySmall, color = Color(0xFF64748B), fontWeight = FontWeight.Medium)
            }
        }
        Spacer(Modifier.height(4.dp))

        when (val tbls = tablesState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(tbls.data) { table ->
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = when (table.status) {
                                    TableStatus.AVAILABLE -> Color.White
                                    TableStatus.RESERVED -> Color(0xFFFFFBEB)
                                    TableStatus.OCCUPIED -> Color(0xFFFEF2F2)
                                    else -> Color(0xFFF1F5F9)
                                }
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedTable = table }
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text("Bàn: ${table.code}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                                Text("Khu: ${table.area} | Sức chứa: ${table.capacity}", style = MaterialTheme.typography.bodySmall, color = Color(0xFF64748B))
                                Spacer(Modifier.height(8.dp))
                                val badgeColors = when (table.status) {
                                    TableStatus.AVAILABLE -> Pair(Color(0xFFECFDF5), Color(0xFF10B981))
                                    TableStatus.RESERVED -> Pair(Color(0xFFFFFBEB), Color(0xFFF59E0B))
                                    TableStatus.OCCUPIED -> Pair(Color(0xFFFEF2F2), Color(0xFFEF4444))
                                    else -> Pair(Color(0xFFF1F5F9), Color(0xFF64748B))
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(badgeColors.first)
                                        .padding(horizontal = 8.dp, vertical = 4.dp)
                                ) {
                                    Text(
                                        text = if (table.status == TableStatus.AVAILABLE) "TRỐNG" else if (table.status == TableStatus.OCCUPIED) "CÓ KHÁCH" else "ĐÃ ĐẶT",
                                        color = badgeColors.second,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }

    // Detail Action Dialog for Table
    selectedTable?.let { table ->
        Dialog(onDismissRequest = { selectedTable = null }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Bàn ${table.code} (${table.area})", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text("Trạng thái hiện tại: ${table.status.name}", color = Color.Gray)
                    Spacer(Modifier.height(20.dp))

                    if (table.status == TableStatus.AVAILABLE || table.status == TableStatus.RESERVED) {
                        Button(
                            onClick = {
                                tableViewModel.updateStatus(table.id, TableStatus.OCCUPIED)
                                selectedTable = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)), // Emerald
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Check-In Bàn (Khách vào)", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(10.dp))
                    }

                    if (table.status == TableStatus.OCCUPIED) {
                        Button(
                            onClick = {
                                selectedDishes.clear()
                                showOrderDialog = true
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)), // Indigo
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Add")
                            Spacer(Modifier.width(6.dp))
                            Text("Gọi món mới", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = {
                                showCheckoutDialog = true
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF59E0B)), // Amber
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Check-Out / Thanh Toán", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = {
                                tableViewModel.updateStatus(table.id, TableStatus.AVAILABLE)
                                selectedTable = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF64748B)), // Slate Gray
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Giải phóng bàn (Trống)", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(10.dp))
                    }

                    OutlinedButton(
                        onClick = { selectedTable = null },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Đóng", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }

    // Call food order Dialog for Staff
    if (showOrderDialog && selectedTable != null) {
        Dialog(onDismissRequest = { showOrderDialog = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxHeight(0.8f)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Gọi món cho Bàn ${selectedTable?.code}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))

                    when (val dishes = menuState) {
                        is UiState.Success -> {
                            LazyColumn(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(dishes.data) { dish ->
                                    val currentQty = selectedDishes[dish.id] ?: 0
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(dish.name, fontWeight = FontWeight.Bold)
                                            Text("${dish.price.toInt()} VND", color = Color(0xFFE11D48), fontWeight = FontWeight.SemiBold)
                                        }
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(onClick = {
                                                if (currentQty > 0) {
                                                    if (currentQty == 1) selectedDishes.remove(dish.id)
                                                    else selectedDishes[dish.id] = currentQty - 1
                                                }
                                            }) { Icon(Icons.Default.Close, contentDescription = "Minus") }
                                            Text("$currentQty", style = MaterialTheme.typography.bodyLarge)
                                            IconButton(onClick = {
                                                selectedDishes[dish.id] = currentQty + 1
                                            }) { Icon(Icons.Default.Add, contentDescription = "Plus") }
                                        }
                                    }
                                }
                            }
                        }
                        else -> { Box(Modifier.weight(1f)) { Text("Không tìm thấy món ăn nào.") } }
                    }

                    Spacer(Modifier.height(16.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(onClick = { showOrderDialog = false }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) { Text("Hủy") }
                        Button(
                            onClick = {
                                val orderItemsList = selectedDishes.mapNotNull { entry ->
                                    val dish = (menuState as? UiState.Success)?.data?.find { it.id == entry.key }
                                    dish?.let {
                                        OrderItem(
                                            menuItemId = it.id,
                                            name = it.name,
                                            qty = entry.value,
                                            price = it.price
                                        )
                                    }
                                }
                                if (orderItemsList.isNotEmpty()) {
                                    val order = Order(
                                        restaurantId = DEFAULT_RESTAURANT_ID,
                                        tableId = selectedTable?.code,
                                        items = orderItemsList,
                                        status = OrderStatus.NEW,
                                        paymentStatus = PaymentStatus.UNPAID,
                                        createdAt = DateTimeUtils.nowMillis()
                                    )
                                    orderViewModel.createOrder(order) {
                                        orderViewModel.load(DEFAULT_RESTAURANT_ID)
                                    }
                                }
                                showOrderDialog = false
                                selectedTable = null
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Xác nhận", color = Color.White, fontWeight = FontWeight.Bold) }
                    }
                }
            }
        }
    }

    // Checkout Bill Dialog
    if (showCheckoutDialog && selectedTable != null) {
        // Find unpaid orders for this table
        val unpaidOrders = (ordersState as? UiState.Success)?.data?.filter {
            it.tableId == selectedTable?.code && it.paymentStatus == PaymentStatus.UNPAID
        } ?: emptyList()
        val totalBillAmount = unpaidOrders.sumOf { it.totalAmount }

        Dialog(onDismissRequest = { showCheckoutDialog = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Thanh Toán Bàn ${selectedTable?.code}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))

                    if (unpaidOrders.isEmpty()) {
                        Text("Bàn này không có hóa đơn chưa thanh toán nào.", color = Color.Gray)
                    } else {
                        Text("Các món ăn đã gọi:", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(6.dp))
                        unpaidOrders.forEach { ord ->
                            ord.items.forEach { item ->
                                Text("- ${item.name} x${item.qty} (${item.price.toInt()} VND)", color = Color.DarkGray)
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        Text("Tổng thanh toán:", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                        Text("${totalBillAmount.toInt()} VND", style = MaterialTheme.typography.headlineMedium, color = Color(0xFFE11D48), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(20.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    // Process cash payment
                                    unpaidOrders.forEach { ord ->
                                        paymentViewModel.payCash(ord.id, DEFAULT_RESTAURANT_ID, ord.totalAmount.toLong())
                                    }
                                    tableViewModel.updateStatus(selectedTable!!.id, TableStatus.AVAILABLE)
                                    showCheckoutDialog = false
                                    selectedTable = null
                                    orderViewModel.load(DEFAULT_RESTAURANT_ID)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) { Text("Tiền Mặt", fontWeight = FontWeight.Bold, color = Color.White) }

                            Button(
                                onClick = {
                                    // Mock QR payment
                                    unpaidOrders.forEach { ord ->
                                        paymentViewModel.payCash(ord.id, DEFAULT_RESTAURANT_ID, ord.totalAmount.toLong())
                                    }
                                    tableViewModel.updateStatus(selectedTable!!.id, TableStatus.AVAILABLE)
                                    showCheckoutDialog = false
                                    selectedTable = null
                                    orderViewModel.load(DEFAULT_RESTAURANT_ID)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) { Text("VietQR", fontWeight = FontWeight.Bold, color = Color.White) }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    OutlinedButton(onClick = { showCheckoutDialog = false }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) { Text("Hủy", fontWeight = FontWeight.Bold) }
                }
            }
        }
    }
}

@Composable
fun StaffReservationsTab(tableViewModel: TableViewModel) {
    val reservationsState by tableViewModel.reservationsState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Lịch Đặt Bàn", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
            IconButton(onClick = { tableViewModel.loadReservations(DEFAULT_RESTAURANT_ID) }) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = Color(0xFF4F46E5))
            }
        }
        Spacer(Modifier.height(12.dp))

        when (val resState = reservationsState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Lỗi tải lịch đặt bàn: ${resState.message}", color = Color.Red) }
            UiState.Empty -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Không có lịch đặt bàn nào.", color = Color.Gray) }
            is UiState.Success -> {
                if (resState.data.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Không có lịch đặt bàn nào.", color = Color.Gray)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(resState.data) { res ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("Khách: ${res.customerName}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                                        val badgeColors = when (res.status) {
                                            "PENDING" -> Pair(Color(0xFFFFFBEB), Color(0xFFF59E0B))
                                            "CONFIRMED" -> Pair(Color(0xFFEFF6FF), Color(0xFF3B82F6))
                                            "CHECKED_IN" -> Pair(Color(0xFFECFDF5), Color(0xFF10B981))
                                            else -> Pair(Color(0xFFF1F5F9), Color(0xFF64748B))
                                        }
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(badgeColors.first)
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = if (res.status == "PENDING") "Đang chờ" else if (res.status == "CONFIRMED") "Đã Xác Nhận" else "Đã Nhận Bàn",
                                                color = badgeColors.second,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    Text("SĐT: ${res.customerPhone}", color = Color(0xFF475569))
                                    Text("Bàn đặt: Bàn ${res.tableName}", color = Color(0xFF475569))
                                    Text("Số khách: ${res.numberOfGuests} người", color = Color(0xFF475569))
                                    Text("Thời gian: ${DateTimeUtils.formatMillis(res.reservationTime)}", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)

                                    if (res.status == "PENDING") {
                                        Spacer(Modifier.height(12.dp))
                                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                            Button(
                                                onClick = { tableViewModel.updateReservation(res.id, "CONFIRMED") },
                                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier.weight(1f)
                                            ) { Text("Xác nhận", color = Color.White, fontWeight = FontWeight.Bold) }

                                            OutlinedButton(
                                                onClick = { tableViewModel.updateReservation(res.id, "CANCELLED") },
                                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFEF4444)),
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier.weight(1f)
                                            ) { Text("Huỷ bỏ", fontWeight = FontWeight.Bold) }
                                        }
                                    }

                                    if (res.status == "CONFIRMED") {
                                        Spacer(Modifier.height(12.dp))
                                        Button(
                                            onClick = { tableViewModel.updateReservation(res.id, "CHECKED_IN") },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(12.dp)
                                        ) { Text("Check-In Nhận Bàn", color = Color.White, fontWeight = FontWeight.Bold) }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
fun StaffActiveOrdersTab(orderViewModel: OrderViewModel) {
    val ordersState by orderViewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Đơn Gọi Món", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
            IconButton(onClick = { orderViewModel.load(DEFAULT_RESTAURANT_ID) }) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = Color(0xFF4F46E5))
            }
        }
        Spacer(Modifier.height(12.dp))

        when (val ords = ordersState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Success -> {
                val activeList = ords.data.filter { it.status != OrderStatus.COMPLETED && it.status != OrderStatus.CANCELLED }
                if (activeList.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Không có đơn hàng hoạt động nào.", color = Color.Gray) }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(activeList) { ord ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("Bàn: ${ord.tableId ?: "Mang về"}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                                        Text(
                                            text = if (ord.status == OrderStatus.NEW) "MỚI" else "ĐANG CHẾ BIẾN",
                                            color = if (ord.status == OrderStatus.NEW) Color(0xFF3B82F6) else Color(0xFFD97706),
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.labelMedium
                                        )
                                    }
                                    Spacer(Modifier.height(8.dp))
                                    ord.items.forEach { item ->
                                        Text("• ${item.name} (x${item.qty})", color = Color(0xFF475569), style = MaterialTheme.typography.bodyMedium)
                                    }
                                    Spacer(Modifier.height(12.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("Tổng cộng: ${ord.totalAmount.toInt()}đ", fontWeight = FontWeight.Bold, color = Color(0xFFE11D48), style = MaterialTheme.typography.titleMedium)

                                        if (ord.status == OrderStatus.NEW) {
                                            Button(
                                                onClick = { orderViewModel.sendToKitchen(ord.id) },
                                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                                                shape = RoundedCornerShape(12.dp),
                                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp)
                                            ) { Text("Gửi Bếp", color = Color.White, fontWeight = FontWeight.Bold) }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

// -------------------------------------------------------------
// ADMIN CONSOLE HOME SCREEN
// -------------------------------------------------------------
@Composable
fun AdminHomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel(),
    reportViewModel: ReportViewModel = hiltViewModel(),
    menuViewModel: MenuViewModel = hiltViewModel(),
    tableViewModel: TableViewModel = hiltViewModel(),
    staffViewModel: StaffViewModel = hiltViewModel()
) {
    var activeTab by remember { mutableStateOf(0) } // 0: Revenue, 1: Menu CRUD, 2: Table CRUD, 3: Staff CRUD, 4: System

    LaunchedEffect(Unit) {
        reportViewModel.load(DEFAULT_RESTAURANT_ID)
        menuViewModel.load(DEFAULT_RESTAURANT_ID)
        tableViewModel.load(DEFAULT_RESTAURANT_ID)
        staffViewModel.load(DEFAULT_RESTAURANT_ID)
    }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    icon = { Icon(Icons.Default.Star, contentDescription = "Doanh thu", tint = if (activeTab == 0) Color(0xFF4F46E5) else Color(0xFF64748B)) },
                    label = { Text("Doanh Thu", color = if (activeTab == 0) Color(0xFF4F46E5) else Color(0xFF64748B), fontWeight = FontWeight.SemiBold) }
                )
                NavigationBarItem(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    icon = { Icon(Icons.Default.Edit, contentDescription = "Menu CRUD", tint = if (activeTab == 1) Color(0xFF4F46E5) else Color(0xFF64748B)) },
                    label = { Text("Menu", color = if (activeTab == 1) Color(0xFF4F46E5) else Color(0xFF64748B), fontWeight = FontWeight.SemiBold) }
                )
                NavigationBarItem(
                    selected = activeTab == 2,
                    onClick = { activeTab = 2 },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Bàn CRUD", tint = if (activeTab == 2) Color(0xFF4F46E5) else Color(0xFF64748B)) },
                    label = { Text("Bàn Ăn", color = if (activeTab == 2) Color(0xFF4F46E5) else Color(0xFF64748B), fontWeight = FontWeight.SemiBold) }
                )
                NavigationBarItem(
                    selected = activeTab == 3,
                    onClick = { activeTab = 3 },
                    icon = { Icon(Icons.Default.Person, contentDescription = "Nhân viên", tint = if (activeTab == 3) Color(0xFF4F46E5) else Color(0xFF64748B)) },
                    label = { Text("Nhân Viên", color = if (activeTab == 3) Color(0xFF4F46E5) else Color(0xFF64748B), fontWeight = FontWeight.SemiBold) }
                )
                NavigationBarItem(
                    selected = activeTab == 4,
                    onClick = { activeTab = 4 },
                    icon = { Icon(Icons.Default.Settings, contentDescription = "Hệ thống", tint = if (activeTab == 4) Color(0xFF4F46E5) else Color(0xFF64748B)) },
                    label = { Text("Hệ Thống", color = if (activeTab == 4) Color(0xFF4F46E5) else Color(0xFF64748B), fontWeight = FontWeight.SemiBold) }
                )
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8FAFC)) // Bright Slate Theme
                .padding(padding)
        ) {
            when (activeTab) {
                0 -> AdminRevenueTab(reportViewModel)
                1 -> AdminMenuCrudTab(menuViewModel)
                2 -> AdminTableCrudTab(tableViewModel)
                3 -> AdminStaffCrudTab(staffViewModel)
                4 -> AdminSystemTab(authViewModel, navController)
            }
        }
    }
}

@Composable
fun AdminRevenueTab(reportViewModel: ReportViewModel) {
    val reportState by reportViewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Báo Cáo Doanh Thu", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
        Text("Thống kê chi tiết doanh thu hoạt động:", color = Color(0xFF64748B), style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(16.dp))

        when (val rep = reportState) {
            is UiState.Loading -> Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Success -> {
                val data = rep.data
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Doanh Thu Hôm Nay", color = Color(0xFF64748B), style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("${data.revenue.toInt()} VND", style = MaterialTheme.typography.displaySmall, color = Color(0xFF10B981), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        Text("Số lượng đơn hoàn thành: ${data.orderCount}", color = Color(0xFF1E293B), fontWeight = FontWeight.Medium)
                    }
                }
                Spacer(Modifier.height(20.dp))

                Text("Món Bán Chạy Nhất:", color = Color(0xFF0F172A), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                if (data.bestSelling.isEmpty()) {
                    Text("Chưa có món ăn nào được bán hôm nay.", color = Color(0xFF64748B), style = MaterialTheme.typography.bodyMedium)
                } else {
                    data.bestSelling.forEach { entry ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text("Món ID: ${entry.key}", color = Color(0xFF1E293B), fontWeight = FontWeight.Medium)
                                Text("Đã bán: ${entry.value} phần", color = Color(0xFFD97706), fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
            else -> {
                // Mock dashboard when empty
                Card(
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Doanh Thu Hôm Nay (Mẫu)", color = Color(0xFF64748B), style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(8.dp))
                        Text("5,500,000 VND", style = MaterialTheme.typography.displaySmall, color = Color(0xFF10B981), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        Text("Số lượng đơn hoàn thành: 82", color = Color(0xFF1E293B), fontWeight = FontWeight.Medium)
                    }
                }
                Spacer(Modifier.height(20.dp))
                Text("Món Bán Chạy Nhất (Mẫu):", color = Color(0xFF0F172A), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                listOf("Phở Bò" to 24, "Cà Phê Sữa" to 18, "Cơm Gà" to 14).forEach { entry ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                    ) {
                        Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(entry.first, color = Color(0xFF1E293B), fontWeight = FontWeight.Medium)
                            Text("Đã bán: ${entry.second} phần", color = Color(0xFFD97706), fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminMenuCrudTab(menuViewModel: MenuViewModel) {
    val menuState by menuViewModel.menuState.collectAsState()
    val categoryState by menuViewModel.categoryState.collectAsState()

    var showAddCategory by remember { mutableStateOf(false) }
    var catName by remember { mutableStateOf("") }

    var showAddItem by remember { mutableStateOf(false) }
    var itemName by remember { mutableStateOf("") }
    var itemDesc by remember { mutableStateOf("") }
    var itemPrice by remember { mutableStateOf("") }
    var itemCatId by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Quản Lý Menu", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { showAddCategory = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D9488)),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Cat", tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Danh Mục", color = Color.White, style = MaterialTheme.typography.labelMedium)
                }
                Button(
                    onClick = { showAddItem = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Add Item", tint = Color.White, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Món Mới", color = Color.White, style = MaterialTheme.typography.labelMedium)
                }
            }
        }
        Spacer(Modifier.height(16.dp))

        when (val items = menuState) {
            is UiState.Loading -> Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Success -> {
                if (items.data.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Chưa có món ăn nào trong menu.", color = Color.Gray)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(items.data) { item ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(item.name, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                        Spacer(Modifier.height(2.dp))
                                        Text(item.description.ifEmpty { "Không có mô tả" }, color = Color(0xFF64748B), style = MaterialTheme.typography.bodyMedium)
                                        Spacer(Modifier.height(4.dp))
                                        Text("${item.price.toInt()}đ", color = Color(0xFFE11D48), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                    }
                                    Column(horizontalAlignment = Alignment.End) {
                                        Text(
                                            text = if (item.available) "Còn hàng" else "Hết hàng",
                                            color = if (item.available) Color(0xFF10B981) else Color(0xFFEF4444),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(bottom = 6.dp)
                                        )
                                        Switch(
                                            checked = item.available,
                                            onCheckedChange = { menuViewModel.setAvailable(item.id, it) },
                                            colors = SwitchDefaults.colors(
                                                checkedThumbColor = Color.White,
                                                checkedTrackColor = Color(0xFF10B981)
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> { Text("Không có món ăn nào.", color = Color.Gray) }
        }
    }

    // Add category dialog
    if (showAddCategory) {
        Dialog(onDismissRequest = { showAddCategory = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Thêm Danh Mục Mới", style = MaterialTheme.typography.titleMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value = catName,
                        onValueChange = { catName = it },
                        label = { Text("Tên danh mục") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = Color(0xFF0F172A),
                            focusedBorderColor = Color(0xFF4F46E5),
                            unfocusedBorderColor = Color(0xFFCBD5E1)
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showAddCategory = false },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF64748B)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Hủy") }
                        Button(
                            onClick = {
                                if (catName.isNotEmpty()) {
                                    menuViewModel.saveCategory(MenuCategory(restaurantId = DEFAULT_RESTAURANT_ID, name = catName, sortOrder = 9))
                                    catName = ""
                                    showAddCategory = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Thêm") }
                    }
                }
            }
        }
    }

    // Add item dialog
    if (showAddItem) {
        Dialog(onDismissRequest = { showAddItem = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState())) {
                    Text("Thêm Món Ăn Mới", style = MaterialTheme.typography.titleMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = itemName,
                        onValueChange = { itemName = it },
                        label = { Text("Tên món ăn") },
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color(0xFF0F172A), focusedBorderColor = Color(0xFF4F46E5)),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = itemDesc,
                        onValueChange = { itemDesc = it },
                        label = { Text("Mô tả món ăn") },
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color(0xFF0F172A), focusedBorderColor = Color(0xFF4F46E5)),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = itemPrice,
                        onValueChange = { itemPrice = it },
                        label = { Text("Giá tiền (VND)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color(0xFF0F172A), focusedBorderColor = Color(0xFF4F46E5)),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))

                    Text("Danh mục phân loại:", color = Color(0xFF475569), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.height(4.dp))
                    when (val cats = categoryState) {
                        is UiState.Success -> {
                            var expanded by remember { mutableStateOf(false) }
                            Box {
                                OutlinedButton(
                                    onClick = { expanded = true },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        if (itemCatId.isEmpty()) "Chọn danh mục"
                                        else cats.data.find { it.id == itemCatId }?.name ?: "Chọn danh mục",
                                        color = Color(0xFF4F46E5)
                                    )
                                }
                                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }, modifier = Modifier.fillMaxWidth(0.9f)) {
                                    cats.data.forEach { cat ->
                                        DropdownMenuItem(
                                            text = { Text(cat.name) },
                                            onClick = {
                                                itemCatId = cat.id
                                                expanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }
                        else -> { Text("Không có danh mục nào.", color = Color.Gray) }
                    }

                    Spacer(Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showAddItem = false },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF64748B)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Hủy") }
                        Button(
                            onClick = {
                                val price = itemPrice.toLongOrNull() ?: 0L
                                if (itemName.isNotEmpty() && itemCatId.isNotEmpty() && price > 0L) {
                                    menuViewModel.saveItem(
                                        MenuItem(
                                            restaurantId = DEFAULT_RESTAURANT_ID,
                                            categoryId = itemCatId,
                                            name = itemName,
                                            description = itemDesc,
                                            price = price,
                                            available = true
                                        )
                                    )
                                    itemName = ""
                                    itemDesc = ""
                                    itemPrice = ""
                                    itemCatId = ""
                                    showAddItem = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Lưu") }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminTableCrudTab(tableViewModel: TableViewModel) {
    val state by tableViewModel.state.collectAsState()

    var showAddTable by remember { mutableStateOf(false) }
    var tableCode by remember { mutableStateOf("") }
    var tableCapacity by remember { mutableStateOf("4") }
    var tableArea by remember { mutableStateOf("Main") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Quản Lý Bàn", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
            Button(
                onClick = { showAddTable = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Table", tint = Color.White)
                Spacer(Modifier.width(4.dp))
                Text("Thêm Bàn", color = Color.White, style = MaterialTheme.typography.labelMedium)
            }
        }
        Spacer(Modifier.height(16.dp))

        when (val tbls = state) {
            is UiState.Loading -> Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Success -> {
                if (tbls.data.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Chưa có bàn ăn nào.", color = Color.Gray)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(tbls.data) { tbl ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Column {
                                        Text("Bàn: ${tbl.code}", color = Color(0xFF1E293B), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                        Spacer(Modifier.height(2.dp))
                                        Text("Khu vực: ${tbl.area} | Số ghế: ${tbl.capacity}", color = Color(0xFF64748B), style = MaterialTheme.typography.bodyMedium)
                                    }
                                    IconButton(onClick = { tableViewModel.delete(tbl.id) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFEF4444))
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }

    if (showAddTable) {
        Dialog(onDismissRequest = { showAddTable = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Thêm Bàn Ăn Mới", style = MaterialTheme.typography.titleMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))

                    OutlinedTextField(
                        value = tableCode,
                        onValueChange = { tableCode = it },
                        label = { Text("Mã bàn (ví dụ: A03)") },
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color(0xFF0F172A), focusedBorderColor = Color(0xFF4F46E5)),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = tableCapacity,
                        onValueChange = { tableCapacity = it },
                        label = { Text("Số ghế") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color(0xFF0F172A), focusedBorderColor = Color(0xFF4F46E5)),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = tableArea,
                        onValueChange = { tableArea = it },
                        label = { Text("Khu vực (Main/VIP/Garden)") },
                        colors = OutlinedTextFieldDefaults.colors(focusedTextColor = Color(0xFF0F172A), focusedBorderColor = Color(0xFF4F46E5)),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showAddTable = false },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF64748B)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Hủy") }
                        Button(
                            onClick = {
                                val cap = tableCapacity.toIntOrNull() ?: 4
                                if (tableCode.isNotEmpty()) {
                                    tableViewModel.save(
                                        RestaurantTable(
                                            restaurantId = DEFAULT_RESTAURANT_ID,
                                            code = tableCode,
                                            capacity = cap,
                                            area = tableArea,
                                            status = TableStatus.AVAILABLE
                                        )
                                    )
                                    tableCode = ""
                                    showAddTable = false
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Lưu") }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminStaffCrudTab(staffViewModel: StaffViewModel) {
    val state by staffViewModel.state.collectAsState()

    var editingStaff by remember { mutableStateOf<StaffMember?>(null) }
    var selectedRole by remember { mutableStateOf(Role.WAITER) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Quản Lý Nhân Viên", style = MaterialTheme.typography.headlineMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
            IconButton(onClick = { staffViewModel.load(DEFAULT_RESTAURANT_ID) }) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh", tint = Color(0xFF4F46E5))
            }
        }
        Spacer(Modifier.height(16.dp))

        when (val staffList = state) {
            is UiState.Loading -> Box(modifier = Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
            is UiState.Success -> {
                if (staffList.data.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Chưa có nhân viên nào.", color = Color.Gray)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(staffList.data) { member ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                modifier = Modifier.clickable {
                                    editingStaff = member
                                    selectedRole = member.role
                                }
                            ) {
                                Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                    Column {
                                        Text(member.name, color = Color(0xFF1E293B), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                                        Spacer(Modifier.height(2.dp))
                                        Text("Email: ${member.email}", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(Color(0xFFEEF2F6))
                                            .padding(horizontal = 10.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = when(member.role) {
                                                Role.ADMIN -> "Quản Trị Viên (Admin)"
                                                Role.WAITER -> "Phục Vụ (Waiter)"
                                                Role.KITCHEN_STAFF -> "Nhà Bếp (Kitchen)"
                                                else -> member.role.name
                                            },
                                            color = Color(0xFF4F46E5),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Chưa có nhân viên. Seed Database để tạo tài khoản nhân viên mẫu.", color = Color.Gray, textAlign = TextAlign.Center) }
            }
        }
    }

    editingStaff?.let { staff ->
        Dialog(onDismissRequest = { editingStaff = null }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Phân Vai Trò: ${staff.name}", style = MaterialTheme.typography.titleMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(12.dp))

                    Role.entries.forEach { role ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth().clickable { selectedRole = role }.padding(vertical = 6.dp)
                        ) {
                            RadioButton(
                                selected = selectedRole == role,
                                onClick = { selectedRole = role },
                                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF4F46E5))
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = when(role) {
                                    Role.ADMIN -> "Quản Trị Viên (Admin)"
                                    Role.WAITER -> "Phục Vụ (Waiter)"
                                    Role.KITCHEN_STAFF -> "Nhà Bếp (Kitchen)"
                                    else -> role.name
                                },
                                color = Color(0xFF1E293B)
                            )
                        }
                    }

                    Spacer(Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { editingStaff = null },
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF64748B)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Hủy") }
                        Button(
                            onClick = {
                                staffViewModel.assign(staff.id, selectedRole)
                                editingStaff = null
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) { Text("Lưu") }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminSystemTab(
    authViewModel: AuthViewModel,
    navController: NavController
) {
    val coroutineScope = rememberCoroutineScope()
    var seedStatusLog by remember { mutableStateOf("Chưa chạy seed") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(Icons.Default.Settings, contentDescription = "System Settings", tint = Color(0xFF4F46E5), modifier = Modifier.size(64.dp))
        Text("Cài Đặt Hệ Thống & Seed dữ liệu", style = MaterialTheme.typography.titleMedium, color = Color(0xFF0F172A), fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                seedStatusLog = "Đang chạy Cloud Seed (Cloud Functions)..."
                authViewModel.forceCloudSeed()
                seedStatusLog = "Đã gửi request Seed Database Cloud!"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0D9488)),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Seed Database (Cloud Callable Functions)", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Button(
            onClick = {
                seedStatusLog = "Đang chạy Client Backup Seed..."
                authViewModel.forceClientSeed()
                seedStatusLog = "Đã gửi request Seed Direct Client Firestore!"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Seed Database (Client-side Direct Firestore)", color = Color.White, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(8.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF2F6)),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Log Trạng Thái Seed:", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(4.dp))
                Text(seedStatusLog, color = Color(0xFF10B981), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(24.dp))

        OutlinedButton(
            onClick = {
                authViewModel.logout()
                navController.navigate(Routes.LOGIN) {
                    popUpTo(0)
                }
            },
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
            border = androidx.compose.foundation.BorderStroke(1.dp, Color.Red),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text("Đăng Xuất Admin Console", fontWeight = FontWeight.Bold)
        }
    }
}


// -------------------------------------------------------------
// STUB/UNUSED HIGH LEVEL PLACEHOLDERS
// -------------------------------------------------------------
@Composable
fun ManagerHomeScreen(navController: NavController) {
    // Redirect manager to admin console since manager has admin-like CRUD rights
    AdminHomeScreen(navController = navController)
}

@Composable
fun KitchenHomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel(),
    kitchenViewModel: KitchenBoardViewModel = hiltViewModel(),
    tableViewModel: TableViewModel = hiltViewModel()
) {
    val kitchenState by kitchenViewModel.state.collectAsState()
    val tablesState by tableViewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        kitchenViewModel.load(DEFAULT_RESTAURANT_ID)
        tableViewModel.load(DEFAULT_RESTAURANT_ID)
    }

    val tablesList = (tablesState as? UiState.Success)?.data ?: emptyList()
    val tableMap = remember(tablesList) { tablesList.associateBy { it.id } }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8FAFC))) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Bếp Nhà Hàng (Kitchen Display)", color = Color(0xFF0F172A), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Màn hình điều phối chế biến món ăn thời gian thực", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
            }
            Button(
                onClick = {
                    authViewModel.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Đăng xuất", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (val state = kitchenState) {
                is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator(color = Color(0xFF4F46E5)) }
                is UiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Lỗi tải dữ liệu bếp: ${state.message}", color = Color.Red) }
                UiState.Empty -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Chưa có món ăn nào cần chuẩn bị trong bếp", color = Color.Gray) }
                is UiState.Success -> {
                    val orders = state.data
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(320.dp),
                        modifier = Modifier.fillMaxSize().padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(orders) { order ->
                            val tableName = tableMap[order.tableId]?.code ?: order.tableId ?: "Mang về"
                            val timeElapsed = DateTimeUtils.nowMillis() - order.createdAt
                            val minutesElapsed = (timeElapsed / 60000).coerceAtLeast(0)

                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "Bàn: $tableName",
                                            color = Color(0xFF1E293B),
                                            fontWeight = FontWeight.Bold,
                                            style = MaterialTheme.typography.titleLarge
                                        )
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(if (minutesElapsed > 15) Color(0xFFFFE4E6) else Color(0xFFF1F5F9))
                                                .padding(horizontal = 8.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = "${minutesElapsed} phút trước",
                                                color = if (minutesElapsed > 15) Color(0xFF9F1239) else Color(0xFF475569),
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Mã đơn: #${order.id.takeLast(8)}",
                                        color = Color(0xFF64748B),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                    androidx.compose.material3.HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp), color = Color(0xFFE2E8F0))

                                    order.items.forEach { item ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 6.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Row(verticalAlignment = Alignment.CenterVertically) {
                                                    Text(
                                                        text = "${item.qty}x ",
                                                        color = Color(0xFF4F46E5),
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    Text(
                                                        text = item.name,
                                                        color = Color(0xFF1E293B),
                                                        fontWeight = FontWeight.SemiBold
                                                    )
                                                }
                                                if (item.note.isNotBlank()) {
                                                    Text(
                                                        text = "Ghi chú: ${item.note}",
                                                        color = Color(0xFFB45309),
                                                        style = MaterialTheme.typography.bodySmall,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }

                                            // Item Action Buttons
                                            when (item.status) {
                                                "ready" -> {
                                                    Text(
                                                        text = "✓ Đã xong",
                                                        color = Color(0xFF10B981),
                                                        fontWeight = FontWeight.Bold,
                                                        style = MaterialTheme.typography.bodyMedium
                                                    )
                                                }
                                                "cooking" -> {
                                                    Button(
                                                        onClick = { kitchenViewModel.updateItemStatus(order.id, item.id, "ready") },
                                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                                        shape = RoundedCornerShape(6.dp),
                                                        modifier = Modifier.height(30.dp)
                                                    ) {
                                                        Text("Hoàn thành", color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                                    }
                                                }
                                                else -> {
                                                    Button(
                                                        onClick = { kitchenViewModel.updateItemStatus(order.id, item.id, "cooking") },
                                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                                        shape = RoundedCornerShape(6.dp),
                                                        modifier = Modifier.height(30.dp)
                                                    ) {
                                                        Text("Nấu món", color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                else -> {}
            }
        }
    }
}

@Composable
fun CashierHomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel = hiltViewModel(),
    tableViewModel: TableViewModel = hiltViewModel(),
    orderViewModel: OrderViewModel = hiltViewModel(),
    paymentViewModel: PaymentViewModel = hiltViewModel()
) {
    var activeTab by remember { mutableStateOf(0) } // 0: Billing/Checkout, 1: History

    LaunchedEffect(Unit) {
        tableViewModel.load(DEFAULT_RESTAURANT_ID)
        orderViewModel.load(DEFAULT_RESTAURANT_ID)
        paymentViewModel.load(DEFAULT_RESTAURANT_ID)
    }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8FAFC))) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Quầy Thu Ngân (Cashier Console)", color = Color(0xFF0F172A), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("Hệ thống thanh toán hóa đơn khách hàng", color = Color(0xFF64748B), style = MaterialTheme.typography.bodySmall)
            }
            Button(
                onClick = {
                    authViewModel.logout()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0)
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEF4444)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Đăng xuất", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }

        // Tab Navigation
        TabRow(
            selectedTabIndex = activeTab,
            containerColor = Color.White,
            contentColor = Color(0xFF4F46E5)
        ) {
            Tab(
                selected = activeTab == 0,
                onClick = { activeTab = 0 },
                text = { Text("Thanh Toán", fontWeight = FontWeight.Bold, color = if (activeTab == 0) Color(0xFF4F46E5) else Color(0xFF64748B)) }
            )
            Tab(
                selected = activeTab == 1,
                onClick = { activeTab = 1 },
                text = { Text("Lịch Sử Giao Dịch", fontWeight = FontWeight.Bold, color = if (activeTab == 1) Color(0xFF4F46E5) else Color(0xFF64748B)) }
            )
        }

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (activeTab) {
                0 -> CashierBillingTab(tableViewModel, orderViewModel, paymentViewModel)
                1 -> CashierHistoryTab(paymentViewModel)
            }
        }
    }
}

@Composable
fun CashierBillingTab(
    tableViewModel: TableViewModel,
    orderViewModel: OrderViewModel,
    paymentViewModel: PaymentViewModel
) {
    val tablesState by tableViewModel.state.collectAsState()
    val ordersState by orderViewModel.state.collectAsState()
    val qrState by paymentViewModel.lastQr.collectAsState()

    var selectedTable by remember { mutableStateOf<RestaurantTable?>(null) }
    var showQrDialog by remember { mutableStateOf(false) }

    val tables = (tablesState as? UiState.Success)?.data ?: emptyList()
    val occupiedTables = tables.filter { it.status == TableStatus.OCCUPIED }
    val orders = (ordersState as? UiState.Success)?.data ?: emptyList()

    Row(modifier = Modifier.fillMaxSize()) {
        // Left Column: Table List
        Column(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxHeight()
                .background(Color(0xFFF8FAFC))
                .padding(12.dp)
        ) {
            Text(
                text = "Bàn ăn đang phục vụ (${occupiedTables.size})",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF1E293B)
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (occupiedTables.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Không có bàn nào cần thanh toán", color = Color.Gray, textAlign = TextAlign.Center)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(occupiedTables) { table ->
                        val isSelected = selectedTable?.id == table.id
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) Color(0xFF4F46E5) else Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedTable = table },
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = table.code,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else Color(0xFF1E293B)
                                    )
                                    Text(
                                        text = "Khu: ${table.area}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isSelected) Color.LightGray else Color.Gray
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.ArrowForward,
                                    contentDescription = null,
                                    tint = if (isSelected) Color.White else Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }

        // Right Column: Invoice Details & Action
        Column(
            modifier = Modifier
                .weight(1.8f)
                .fillMaxHeight()
                .padding(16.dp)
        ) {
            val currentTable = selectedTable
            if (currentTable == null) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Vui lòng chọn một bàn ăn ở danh sách bên trái để xem hóa đơn và tính tiền", color = Color.Gray, textAlign = TextAlign.Center)
                }
            } else {
                val tableOrders = orders.filter {
                    it.tableId == currentTable.id &&
                            it.paymentStatus == PaymentStatus.UNPAID &&
                            it.status != OrderStatus.CANCELLED
                }

                if (tableOrders.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("Bàn này chưa có hóa đơn chưa thanh toán.", color = Color.Gray)
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = {
                                    tableViewModel.updateStatus(currentTable.id, TableStatus.AVAILABLE)
                                    selectedTable = null
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF64748B)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Giải phóng bàn ăn này", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                } else {
                    val activeOrder = tableOrders.first()

                    Text(
                        text = "Chi Tiết Hóa Đơn: ${currentTable.code}",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "Mã hóa đơn: #${activeOrder.id.takeLast(8)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(activeOrder.items) { item ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = item.name,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF1E293B)
                                    )
                                    Text(
                                        text = "${item.qty}x ${item.price.toInt()}đ",
                                        color = Color.Gray,
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                Text(
                                    text = "${item.qty * item.price.toInt()}đ",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1E293B)
                                )
                            }
                            androidx.compose.material3.HorizontalDivider(color = Color(0xFFE2E8F0))
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Tổng thanh toán:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = "${activeOrder.totalAmount.toInt()}đ",
                            color = Color(0xFFE11D48),
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = {
                                paymentViewModel.payCash(activeOrder.id, DEFAULT_RESTAURANT_ID, activeOrder.totalAmount.toLong())
                                tableViewModel.updateStatus(currentTable.id, TableStatus.AVAILABLE)
                                selectedTable = null
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Home, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Tiền mặt", fontWeight = FontWeight.Bold, color = Color.White)
                        }

                        Button(
                            onClick = {
                                paymentViewModel.generateQr(activeOrder.id, activeOrder.totalAmount.toLong())
                                showQrDialog = true
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Share, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Quét VietQR", fontWeight = FontWeight.Bold, color = Color.White)
                        }
                    }
                }
            }
        }
    }

    if (showQrDialog) {
        Dialog(onDismissRequest = { showQrDialog = false }) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Thanh Toán Chuyển Khoản",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF1E293B)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Box(
                        modifier = Modifier
                            .size(200.dp)
                            .background(Color.White)
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (qrState.isNotBlank()) {
                            Column(
                                modifier = Modifier.fillMaxSize(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(140.dp)
                                        .background(Color.Black)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(16.dp)
                                            .background(Color.White)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text("Mã VietQR Demo", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                            }
                        } else {
                            CircularProgressIndicator(color = Color(0xFF4F46E5))
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Số tiền: ${selectedTable?.let { t -> orders.find { it.tableId == t.id && it.paymentStatus == PaymentStatus.UNPAID }?.totalAmount?.toInt() } ?: 0}đ",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE11D48),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            selectedTable?.let { table ->
                                val activeOrder = orders.find { it.tableId == table.id && it.paymentStatus == PaymentStatus.UNPAID }
                                if (activeOrder != null) {
                                    paymentViewModel.payCash(activeOrder.id, DEFAULT_RESTAURANT_ID, activeOrder.totalAmount.toLong())
                                    tableViewModel.updateStatus(table.id, TableStatus.AVAILABLE)
                                }
                            }
                            selectedTable = null
                            showQrDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Xác nhận đã nhận tiền", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(onClick = { showQrDialog = false }) {
                        Text("Hủy bỏ", color = Color(0xFF64748B), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun CashierHistoryTab(paymentViewModel: PaymentViewModel) {
    val paymentsState by paymentViewModel.state.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when (val state = paymentsState) {
            is UiState.Loading -> CircularProgressIndicator(color = Color(0xFF4F46E5), modifier = Modifier.align(Alignment.Center))
            is UiState.Error -> Text("Lỗi: ${state.message}", color = Color.Red, modifier = Modifier.align(Alignment.Center))
            UiState.Empty -> Text("Chưa có giao dịch thanh toán nào hôm nay", color = Color.Gray, modifier = Modifier.align(Alignment.Center))
            is UiState.Success -> {
                val payments = state.data.sortedByDescending { it.paidAt }
                Column(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "Lịch sử giao dịch",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFF1E293B)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(payments) { payment ->
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "Mã đơn: #${payment.orderId.takeLast(8)}",
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1E293B)
                                        )
                                        Text(
                                            text = "Phương thức: ${if (payment.method == "cash") "Tiền mặt" else "Chuyển khoản"}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.Gray
                                        )
                                        Text(
                                            text = "Thời gian: ${DateTimeUtils.formatMillis(payment.paidAt)}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.Gray
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(4.dp))
                                            .background(Color(0xFFECFDF5))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "+${payment.amount.toInt()}đ",
                                            color = Color(0xFF10B981),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
fun SettingsScreen() {
    Box(modifier = Modifier.fillMaxSize().background(Color.White), contentAlignment = Alignment.Center) {
        Text("Cấu hình thiết lập hệ thống.")
    }
}

@Composable
fun Esp32PreviewScreen() {
    Column(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("MÀN HÌNH BẾP ESP32", color = Color.White, style = MaterialTheme.typography.displayMedium)
        Text("ĐANG CHỜ KẾT NỐI PHẦN CỨNG...", color = Color.Yellow, style = MaterialTheme.typography.displaySmall)
    }
}
