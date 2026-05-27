package com.example.finaltest.presentation.management

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ListItem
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
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.finaltest.core.common.UiState
import com.example.finaltest.domain.model.MenuCategory
import com.example.finaltest.domain.model.MenuItem
import com.example.finaltest.domain.model.Restaurant
import com.example.finaltest.domain.model.RestaurantTable

@Composable
fun StaffScreen(restaurantId: String, viewModel: StaffViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    SimpleStateList(state, emptyText = "No staff") { staff ->
        ListItem(headlineContent = { Text(staff.name.ifBlank { staff.email }) }, supportingContent = { Text(staff.role.code) })
    }
}

@Composable
fun RestaurantProfileScreen(restaurantId: String, ownerId: String, viewModel: RestaurantViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    LaunchedEffect(restaurantId) { if (restaurantId.isNotBlank()) viewModel.load(restaurantId) }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Restaurant Profile", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(name, { name = it }, Modifier.fillMaxWidth(), label = { Text("Name") })
        OutlinedTextField(address, { address = it }, Modifier.fillMaxWidth(), label = { Text("Address") })
        OutlinedTextField(phone, { phone = it }, Modifier.fillMaxWidth(), label = { Text("Phone") })
        Button(onClick = {
            viewModel.save(Restaurant(id = restaurantId, ownerId = ownerId, name = name, address = address, phone = phone))
        }) { Text("Save") }
        if (state is UiState.Error) Text((state as UiState.Error).message, color = MaterialTheme.colorScheme.error)
    }
}

@Composable
fun MenuScreen(restaurantId: String, viewModel: MenuViewModel = hiltViewModel()) {
    val state by viewModel.menuState.collectAsStateWithLifecycle()
    var search by remember { mutableStateOf("") }
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Menu", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(search, { search = it }, Modifier.fillMaxWidth(), label = { Text("Search dish") })
        Button(onClick = {
            viewModel.saveCategory(MenuCategory(restaurantId = restaurantId, name = "Default"))
            viewModel.saveItem(MenuItem(restaurantId = restaurantId, name = "Demo dish", price = 50000))
        }) { Text("Add demo dish") }
        SimpleStateList(state, "No dishes") { item ->
            ListItem(
                headlineContent = { Text(item.name) },
                supportingContent = { Text("${item.price} VND - ${if (item.available) "Available" else "Hidden"}") }
            )
        }
    }
}

@Composable
fun TableMapScreen(restaurantId: String, viewModel: TableViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(restaurantId) { viewModel.load(restaurantId) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Table Map", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { viewModel.save(RestaurantTable(restaurantId = restaurantId, code = "A01", capacity = 4)) }) {
            Text("Add table")
        }
        SimpleStateList(state, "No tables") { table ->
            Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                Column(Modifier.padding(16.dp)) {
                    Text("Table ${table.code}", style = MaterialTheme.typography.titleMedium)
                    Text("${table.area} - ${table.capacity} seats - ${table.status}")
                }
            }
        }
    }
}

@Composable
private fun <T> SimpleStateList(
    state: UiState<List<T>>,
    emptyText: String,
    row: @Composable (T) -> Unit
) {
    when (state) {
        UiState.Loading -> Text("Loading...")
        UiState.Empty -> Text(emptyText)
        is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
        is UiState.Success -> LazyColumn(contentPadding = PaddingValues(vertical = 8.dp)) {
            items(state.data) { row(it) }
        }
        else -> Unit
    }
}
