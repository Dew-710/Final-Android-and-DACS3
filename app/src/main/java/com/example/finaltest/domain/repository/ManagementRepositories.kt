package com.example.finaltest.domain.repository

import android.net.Uri
import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus
import com.example.finaltest.domain.model.MenuCategory
import com.example.finaltest.domain.model.MenuItem
import com.example.finaltest.domain.model.Permission
import com.example.finaltest.domain.model.Restaurant
import com.example.finaltest.domain.model.RestaurantTable
import com.example.finaltest.domain.model.StaffMember
import com.example.finaltest.domain.model.Reservation
import kotlinx.coroutines.flow.Flow

interface UserRoleRepository {
    fun observeStaff(restaurantId: String): Flow<List<StaffMember>>
    suspend fun assignRole(staffId: String, role: Role)
    suspend fun hasPermission(userId: String, restaurantId: String, permission: String): Boolean
    fun observePermissions(): Flow<List<Permission>>
}

interface RestaurantRepository {
    fun observeRestaurant(restaurantId: String): Flow<Restaurant?>
    suspend fun createRestaurant(restaurant: Restaurant): String
    suspend fun updateRestaurant(restaurant: Restaurant)
    suspend fun uploadLogo(restaurantId: String, uri: Uri): String
}

interface MenuRepository {
    fun observeCategories(restaurantId: String): Flow<List<MenuCategory>>
    fun observeMenu(restaurantId: String): Flow<List<MenuItem>>
    suspend fun upsertCategory(category: MenuCategory): String
    suspend fun upsertMenuItem(item: MenuItem): String
    suspend fun updateAvailability(itemId: String, available: Boolean)
    suspend fun uploadDishImage(restaurantId: String, itemId: String, uri: Uri): String
    suspend fun deleteMenuItem(itemId: String)
}

interface TableRepository {
    fun observeTables(restaurantId: String): Flow<List<RestaurantTable>>
    suspend fun upsertTable(table: RestaurantTable): String
    suspend fun updateStatus(tableId: String, status: TableStatus)
    suspend fun deleteTable(tableId: String)
    fun observeReservations(restaurantId: String): Flow<List<Reservation>>
    fun observeUserReservations(customerId: String): Flow<List<Reservation>>
    suspend fun createReservation(reservation: Reservation): String
    suspend fun updateReservationStatus(reservationId: String, status: String)
}

