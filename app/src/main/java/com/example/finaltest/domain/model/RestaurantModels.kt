package com.example.finaltest.domain.model

import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus

data class StaffMember(
    val id: String = "",
    val userId: String = "",
    val restaurantId: String = "",
    val role: Role = Role.WAITER,
    val name: String = "",
    val email: String = "",
    val status: String = "active"
)

data class Permission(
    val id: String = "",
    val code: String = "",
    val module: String = "",
    val description: String = ""
)

data class Restaurant(
    val id: String = "",
    val ownerId: String = "",
    val name: String = "",
    val address: String = "",
    val phone: String = "",
    val logoUrl: String = "",
    val branchName: String = "Main Branch",
    val workingHours: Map<String, String> = emptyMap()
)

data class MenuCategory(
    val id: String = "",
    val restaurantId: String = "",
    val name: String = "",
    val sortOrder: Int = 0,
    val active: Boolean = true
)

data class MenuItem(
    val id: String = "",
    val restaurantId: String = "",
    val categoryId: String = "",
    val name: String = "",
    val description: String = "",
    val price: Long = 0L,
    val imageUrl: String = "",
    val available: Boolean = true,
    val searchKeywords: List<String> = emptyList()
)

data class RestaurantTable(
    val id: String = "",
    val restaurantId: String = "",
    val area: String = "Main",
    val code: String = "",
    val capacity: Int = 2,
    val status: TableStatus = TableStatus.AVAILABLE,
    val currentOrderId: String? = null
)
