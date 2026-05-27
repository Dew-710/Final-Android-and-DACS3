package com.example.finaltest.presentation.management

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finaltest.core.common.UiState
import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus
import com.example.finaltest.domain.model.MenuCategory
import com.example.finaltest.domain.model.MenuItem
import com.example.finaltest.domain.model.Restaurant
import com.example.finaltest.domain.model.RestaurantTable
import com.example.finaltest.domain.model.StaffMember
import com.example.finaltest.domain.repository.TableRepository
import com.example.finaltest.domain.model.Reservation
import com.example.finaltest.domain.usecase.management.AssignRoleUseCase
import com.example.finaltest.domain.usecase.management.ObserveCategoriesUseCase
import com.example.finaltest.domain.usecase.management.ObserveMenuUseCase
import com.example.finaltest.domain.usecase.management.ObserveRestaurantUseCase
import com.example.finaltest.domain.usecase.management.ObserveStaffUseCase
import com.example.finaltest.domain.usecase.management.ObserveTablesUseCase
import com.example.finaltest.domain.usecase.management.SaveCategoryUseCase
import com.example.finaltest.domain.usecase.management.SaveMenuItemUseCase
import com.example.finaltest.domain.usecase.management.SaveRestaurantUseCase
import com.example.finaltest.domain.usecase.management.SaveTableUseCase
import com.example.finaltest.domain.usecase.management.SetDishAvailabilityUseCase
import com.example.finaltest.domain.usecase.management.UpdateTableStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StaffViewModel @Inject constructor(
    private val observeStaff: ObserveStaffUseCase,
    private val assignRole: AssignRoleUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<StaffMember>>>(UiState.Idle)
    val state: StateFlow<UiState<List<StaffMember>>> = _state.asStateFlow()

    fun load(restaurantId: String) = viewModelScope.launch {
        _state.value = UiState.Loading
        observeStaff(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load staff", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }

    fun assign(staffId: String, role: Role) = viewModelScope.launch { assignRole(staffId, role) }
}

@HiltViewModel
class RestaurantViewModel @Inject constructor(
    private val observeRestaurant: ObserveRestaurantUseCase,
    private val saveRestaurant: SaveRestaurantUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<UiState<Restaurant>>(UiState.Idle)
    val state: StateFlow<UiState<Restaurant>> = _state.asStateFlow()

    fun load(restaurantId: String) = viewModelScope.launch {
        _state.value = UiState.Loading
        observeRestaurant(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load restaurant", it) }
            .collect { _state.value = it?.let { value -> UiState.Success(value) } ?: UiState.Empty }
    }

    fun save(restaurant: Restaurant) = viewModelScope.launch {
        _state.value = UiState.Syncing
        runCatching { saveRestaurant(restaurant) }
            .onSuccess { _state.value = UiState.Success(restaurant.copy(id = it)) }
            .onFailure { _state.value = UiState.Error(it.message ?: "Cannot save restaurant", it) }
    }
}

@HiltViewModel
class MenuViewModel @Inject constructor(
    private val observeMenu: ObserveMenuUseCase,
    private val observeCategories: ObserveCategoriesUseCase,
    private val saveCategory: SaveCategoryUseCase,
    private val saveMenuItem: SaveMenuItemUseCase,
    private val setDishAvailability: SetDishAvailabilityUseCase
) : ViewModel() {
    private val _menuState = MutableStateFlow<UiState<List<MenuItem>>>(UiState.Idle)
    val menuState: StateFlow<UiState<List<MenuItem>>> = _menuState.asStateFlow()

    private val _categoryState = MutableStateFlow<UiState<List<MenuCategory>>>(UiState.Idle)
    val categoryState: StateFlow<UiState<List<MenuCategory>>> = _categoryState.asStateFlow()

    fun load(restaurantId: String) {
        viewModelScope.launch {
            observeMenu(restaurantId).catch { _menuState.value = UiState.Error(it.message ?: "Cannot load menu", it) }
                .collect { _menuState.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
        }
        viewModelScope.launch {
            observeCategories(restaurantId).catch { _categoryState.value = UiState.Error(it.message ?: "Cannot load categories", it) }
                .collect { _categoryState.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
        }
    }

    fun saveCategory(category: MenuCategory) = viewModelScope.launch { saveCategory.invoke(category) }
    fun saveItem(item: MenuItem) = viewModelScope.launch { saveMenuItem(item) }
    fun setAvailable(itemId: String, available: Boolean) = viewModelScope.launch { setDishAvailability(itemId, available) }
}

@HiltViewModel
class TableViewModel @Inject constructor(
    private val observeTables: ObserveTablesUseCase,
    private val saveTable: SaveTableUseCase,
    private val updateTableStatus: UpdateTableStatusUseCase,
    private val tableRepository: TableRepository
) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<RestaurantTable>>>(UiState.Idle)
    val state: StateFlow<UiState<List<RestaurantTable>>> = _state.asStateFlow()

    private val _reservationsState = MutableStateFlow<UiState<List<Reservation>>>(UiState.Idle)
    val reservationsState: StateFlow<UiState<List<Reservation>>> = _reservationsState.asStateFlow()

    fun load(restaurantId: String) = viewModelScope.launch {
        _state.value = UiState.Loading
        observeTables(restaurantId).catch { _state.value = UiState.Error(it.message ?: "Cannot load tables", it) }
            .collect { _state.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }

    fun save(table: RestaurantTable) = viewModelScope.launch { saveTable(table) }
    fun updateStatus(tableId: String, status: TableStatus) = viewModelScope.launch { updateTableStatus(tableId, status) }

    fun loadReservations(restaurantId: String) = viewModelScope.launch {
        _reservationsState.value = UiState.Loading
        tableRepository.observeReservations(restaurantId)
            .catch { _reservationsState.value = UiState.Error(it.message ?: "Cannot load reservations", it) }
            .collect { _reservationsState.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }

    fun loadUserReservations(customerId: String) = viewModelScope.launch {
        _reservationsState.value = UiState.Loading
        tableRepository.observeUserReservations(customerId)
            .catch { _reservationsState.value = UiState.Error(it.message ?: "Cannot load reservations", it) }
            .collect { _reservationsState.value = if (it.isEmpty()) UiState.Empty else UiState.Success(it) }
    }

    fun bookTable(reservation: Reservation, onSuccess: () -> Unit = {}) = viewModelScope.launch {
        tableRepository.createReservation(reservation)
        tableRepository.updateStatus(reservation.tableId, TableStatus.RESERVED)
        onSuccess()
    }

    fun updateReservation(reservationId: String, status: String) = viewModelScope.launch {
        tableRepository.updateReservationStatus(reservationId, status)
    }

    fun delete(tableId: String) = viewModelScope.launch {
        tableRepository.deleteTable(tableId)
    }
}

