package com.example.finaltest.domain.usecase.management

import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus
import com.example.finaltest.domain.model.MenuCategory
import com.example.finaltest.domain.model.MenuItem
import com.example.finaltest.domain.model.Restaurant
import com.example.finaltest.domain.model.RestaurantTable
import com.example.finaltest.domain.repository.MenuRepository
import com.example.finaltest.domain.repository.RestaurantRepository
import com.example.finaltest.domain.repository.TableRepository
import com.example.finaltest.domain.repository.UserRoleRepository
import javax.inject.Inject

class ObserveStaffUseCase @Inject constructor(private val repository: UserRoleRepository) {
    operator fun invoke(restaurantId: String) = repository.observeStaff(restaurantId)
}

class AssignRoleUseCase @Inject constructor(private val repository: UserRoleRepository) {
    suspend operator fun invoke(staffId: String, role: Role) = repository.assignRole(staffId, role)
}

class CheckPermissionUseCase @Inject constructor(private val repository: UserRoleRepository) {
    suspend operator fun invoke(userId: String, restaurantId: String, permission: String) =
        repository.hasPermission(userId, restaurantId, permission)
}

class ObserveRestaurantUseCase @Inject constructor(private val repository: RestaurantRepository) {
    operator fun invoke(restaurantId: String) = repository.observeRestaurant(restaurantId)
}

class SaveRestaurantUseCase @Inject constructor(private val repository: RestaurantRepository) {
    suspend operator fun invoke(restaurant: Restaurant): String {
        return if (restaurant.id.isBlank()) repository.createRestaurant(restaurant)
        else {
            repository.updateRestaurant(restaurant)
            restaurant.id
        }
    }
}

class ObserveMenuUseCase @Inject constructor(private val repository: MenuRepository) {
    operator fun invoke(restaurantId: String) = repository.observeMenu(restaurantId)
}

class ObserveCategoriesUseCase @Inject constructor(private val repository: MenuRepository) {
    operator fun invoke(restaurantId: String) = repository.observeCategories(restaurantId)
}

class SaveCategoryUseCase @Inject constructor(private val repository: MenuRepository) {
    suspend operator fun invoke(category: MenuCategory) = repository.upsertCategory(category)
}

class SaveMenuItemUseCase @Inject constructor(private val repository: MenuRepository) {
    suspend operator fun invoke(item: MenuItem) = repository.upsertMenuItem(item)
}

class SetDishAvailabilityUseCase @Inject constructor(private val repository: MenuRepository) {
    suspend operator fun invoke(itemId: String, available: Boolean) =
        repository.updateAvailability(itemId, available)
}

class ObserveTablesUseCase @Inject constructor(private val repository: TableRepository) {
    operator fun invoke(restaurantId: String) = repository.observeTables(restaurantId)
}

class SaveTableUseCase @Inject constructor(private val repository: TableRepository) {
    suspend operator fun invoke(table: RestaurantTable) = repository.upsertTable(table)
}

class UpdateTableStatusUseCase @Inject constructor(private val repository: TableRepository) {
    suspend operator fun invoke(tableId: String, status: TableStatus) =
        repository.updateStatus(tableId, status)
}
