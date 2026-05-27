package com.example.finaltest.data.service

import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus
import com.example.finaltest.core.model.OrderStatus
import com.example.finaltest.data.dto.UserDto
import com.example.finaltest.data.remote.firebase.FirebaseCollections
import com.example.finaltest.data.remote.firebase.FirestoreDataSource
import com.example.finaltest.domain.model.MenuCategory
import com.example.finaltest.domain.model.MenuItem
import com.example.finaltest.domain.model.Order
import com.example.finaltest.domain.model.OrderItem
import com.example.finaltest.domain.model.Restaurant
import com.example.finaltest.domain.model.RestaurantTable
import com.example.finaltest.utils.DateTimeUtils
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DemoSeeder @Inject constructor(
    private val firestore: FirestoreDataSource
) {
    suspend fun seed() {
        val restaurantId = "demo_restaurant"
        val now = DateTimeUtils.nowMillis()

        val accounts = listOf(
            UserDto("demo_admin", "admin@demo.com", "Demo Admin", role = Role.ADMIN.code, restaurantId = restaurantId, createdAt = now, updatedAt = now),
            UserDto("demo_manager", "manager@demo.com", "Demo Manager", role = Role.MANAGER.code, restaurantId = restaurantId, createdAt = now, updatedAt = now),
            UserDto("demo_waiter", "waiter@demo.com", "Demo Waiter", role = Role.WAITER.code, restaurantId = restaurantId, createdAt = now, updatedAt = now),
            UserDto("demo_cashier", "cashier@demo.com", "Demo Cashier", role = Role.CASHIER.code, restaurantId = restaurantId, createdAt = now, updatedAt = now),
            UserDto("demo_kitchen", "kitchen@demo.com", "Demo Kitchen", role = Role.KITCHEN_STAFF.code, restaurantId = restaurantId, createdAt = now, updatedAt = now),
            UserDto("demo_customer", "customer@demo.com", "Demo Customer", role = Role.CUSTOMER.code, restaurantId = restaurantId, createdAt = now, updatedAt = now)
        )

        accounts.forEach { user ->
            firestore.set(FirebaseCollections.USERS, user.id, user)
            if (user.role != Role.CUSTOMER.code) {
                firestore.set(
                    FirebaseCollections.STAFF,
                    "${user.id}_$restaurantId",
                    mapOf("id" to "${user.id}_$restaurantId", "userId" to user.id, "restaurantId" to restaurantId, "role" to Role.fromCode(user.role).name, "status" to "active")
                )
            }
        }

        firestore.set(
            FirebaseCollections.RESTAURANTS,
            restaurantId,
            Restaurant(id = restaurantId, ownerId = "demo_manager", name = "Lotus Bistro", address = "1 Demo Street", phone = "0900000000")
        )

        val catMain = MenuCategory(id = "cat_main", restaurantId = restaurantId, name = "Món Chính", sortOrder = 1)
        val catDrink = MenuCategory(id = "cat_drink", restaurantId = restaurantId, name = "Đồ Uống", sortOrder = 2)
        val catDessert = MenuCategory(id = "cat_dessert", restaurantId = restaurantId, name = "Tráng Miệng", sortOrder = 3)
        firestore.set(FirebaseCollections.CATEGORIES, catMain.id, catMain)
        firestore.set(FirebaseCollections.CATEGORIES, catDrink.id, catDrink)
        firestore.set(FirebaseCollections.CATEGORIES, catDessert.id, catDessert)

        val menu = listOf(
            MenuItem(id = "dish_pho", restaurantId = restaurantId, categoryId = catMain.id, name = "Phở Bò Hà Nội", price = 65000L, available = true),
            MenuItem(id = "dish_rice", restaurantId = restaurantId, categoryId = catMain.id, name = "Cơm Gà Hội An", price = 55000L, available = true),
            MenuItem(id = "dish_salmon", restaurantId = restaurantId, categoryId = catMain.id, name = "Cá Hồi Nướng Sốt Teriyaki", price = 185000L, available = true),
            MenuItem(id = "dish_coffee", restaurantId = restaurantId, categoryId = catDrink.id, name = "Cà Phê Sữa Đá", price = 30000L, available = true),
            MenuItem(id = "dish_tea", restaurantId = restaurantId, categoryId = catDrink.id, name = "Trà Đào Cam Sả", price = 45000L, available = true),
            MenuItem(id = "dish_dessert", restaurantId = restaurantId, categoryId = catDessert.id, name = "Chè Khúc Bạch", price = 35000L, available = true)
        )
        menu.forEach { firestore.set(FirebaseCollections.MENUS, it.id, it) }

        val tables = listOf(
            RestaurantTable(id = "table_a01", restaurantId = restaurantId, code = "A01", capacity = 4, status = TableStatus.AVAILABLE),
            RestaurantTable(id = "table_a02", restaurantId = restaurantId, code = "A02", capacity = 2, status = TableStatus.OCCUPIED),
            RestaurantTable(id = "table_b01", restaurantId = restaurantId, area = "Sân Vườn", code = "B01", capacity = 6, status = TableStatus.RESERVED),
            RestaurantTable(id = "table_vip1", restaurantId = restaurantId, area = "Phòng VIP", code = "VIP1", capacity = 8, status = TableStatus.AVAILABLE)
        )
        tables.forEach { firestore.set(FirebaseCollections.TABLES, it.id, it) }

        val order = Order(
            id = "order_demo_001",
            restaurantId = restaurantId,
            tableId = "table_a02",
            staffId = "demo_waiter",
            status = OrderStatus.SENT_TO_KITCHEN,
            items = listOf(
                OrderItem(id = "item_demo_001", orderId = "order_demo_001", menuItemId = "dish_pho", name = "Phở Bò Hà Nội", qty = 2, price = 65000L, status = "cooking", note = "Không hành lá"),
                OrderItem(id = "item_demo_002", orderId = "order_demo_001", menuItemId = "dish_coffee", name = "Cà Phê Sữa Đá", qty = 1, price = 30000L, status = "ready")
            ),
            createdAt = now
        )
        firestore.set(FirebaseCollections.ORDERS, order.id, order)
        order.items.forEach { firestore.set(FirebaseCollections.ORDER_ITEMS, it.id, it) }
    }
}
