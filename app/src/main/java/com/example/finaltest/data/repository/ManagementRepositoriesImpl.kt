package com.example.finaltest.data.repository

import android.net.Uri
import com.example.finaltest.core.model.Role
import com.example.finaltest.core.model.TableStatus
import com.example.finaltest.data.remote.firebase.FirebaseCollections
import com.example.finaltest.data.remote.firebase.FirestoreDataSource
import com.example.finaltest.data.remote.firebase.StorageDataSource
import com.example.finaltest.domain.model.MenuCategory
import com.example.finaltest.domain.model.MenuItem
import com.example.finaltest.domain.model.Permission
import com.example.finaltest.domain.model.Restaurant
import com.example.finaltest.domain.model.RestaurantTable
import com.example.finaltest.domain.model.StaffMember
import com.example.finaltest.domain.model.Reservation
import com.example.finaltest.domain.repository.MenuRepository
import com.example.finaltest.domain.repository.RestaurantRepository
import com.example.finaltest.domain.repository.TableRepository
import com.example.finaltest.domain.repository.UserRoleRepository
import com.google.firebase.firestore.Query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRoleRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : UserRoleRepository {
    override fun observeStaff(restaurantId: String): Flow<List<StaffMember>> {
        val query = firestore.firestore.collection(FirebaseCollections.STAFF)
            .whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(StaffMember::class.java)?.copy(id = it.id) }
        }
    }

    override suspend fun assignRole(staffId: String, role: Role) {
        firestore.update(FirebaseCollections.STAFF, staffId, mapOf("role" to role.name))
    }

    override suspend fun hasPermission(userId: String, restaurantId: String, permission: String): Boolean {
        val query = firestore.firestore.collection(FirebaseCollections.STAFF)
            .whereEqualTo("userId", userId)
            .whereEqualTo("restaurantId", restaurantId)
            .limit(1)
            .get()
            .await()
        val role = query.documents.firstOrNull()?.getString("role") ?: return false
        return role == Role.ADMIN.name || role == Role.MANAGER.name || permission.startsWith(role.lowercase())
    }

    override fun observePermissions(): Flow<List<Permission>> {
        return firestore.listenQuery(firestore.firestore.collection(FirebaseCollections.PERMISSIONS))
            .map { docs -> docs.mapNotNull { it.toObject(Permission::class.java)?.copy(id = it.id) } }
    }
}

@Singleton
class RestaurantRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource,
    private val storage: StorageDataSource
) : RestaurantRepository {
    override fun observeRestaurant(restaurantId: String): Flow<Restaurant?> =
        firestore.listenDocument(FirebaseCollections.RESTAURANTS, restaurantId)
            .map { it?.toObject(Restaurant::class.java)?.copy(id = it.id) }

    override suspend fun createRestaurant(restaurant: Restaurant): String {
        val id = restaurant.id.ifBlank { firestore.firestore.collection(FirebaseCollections.RESTAURANTS).document().id }
        firestore.set(FirebaseCollections.RESTAURANTS, id, restaurant.copy(id = id))
        return id
    }

    override suspend fun updateRestaurant(restaurant: Restaurant) {
        firestore.set(FirebaseCollections.RESTAURANTS, restaurant.id, restaurant)
    }

    override suspend fun uploadLogo(restaurantId: String, uri: Uri): String {
        val url = storage.upload("restaurants/$restaurantId/logo.jpg", uri)
        firestore.update(FirebaseCollections.RESTAURANTS, restaurantId, mapOf("logoUrl" to url))
        return url
    }
}

@Singleton
class MenuRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource,
    private val storage: StorageDataSource
) : MenuRepository {
    override fun observeCategories(restaurantId: String): Flow<List<MenuCategory>> {
        val query = firestore.firestore.collection(FirebaseCollections.CATEGORIES)
            .whereEqualTo("restaurantId", restaurantId)
            .orderBy("sortOrder", Query.Direction.ASCENDING)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(MenuCategory::class.java)?.copy(id = it.id) }
        }
    }

    override fun observeMenu(restaurantId: String): Flow<List<MenuItem>> {
        val query = firestore.firestore.collection(FirebaseCollections.MENUS)
            .whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(MenuItem::class.java)?.copy(id = it.id) }
        }
    }

    override suspend fun upsertCategory(category: MenuCategory): String {
        val id = category.id.ifBlank { firestore.firestore.collection(FirebaseCollections.CATEGORIES).document().id }
        firestore.set(FirebaseCollections.CATEGORIES, id, category.copy(id = id))
        return id
    }

    override suspend fun upsertMenuItem(item: MenuItem): String {
        val id = item.id.ifBlank { firestore.firestore.collection(FirebaseCollections.MENUS).document().id }
        val keywords = item.name.lowercase().split(" ").filter { it.isNotBlank() }
        firestore.set(FirebaseCollections.MENUS, id, item.copy(id = id, searchKeywords = keywords))
        return id
    }

    override suspend fun updateAvailability(itemId: String, available: Boolean) {
        firestore.update(FirebaseCollections.MENUS, itemId, mapOf("available" to available))
    }

    override suspend fun uploadDishImage(restaurantId: String, itemId: String, uri: Uri): String {
        val url = storage.upload("restaurants/$restaurantId/menu/$itemId.jpg", uri)
        firestore.update(FirebaseCollections.MENUS, itemId, mapOf("imageUrl" to url))
        return url
    }

    override suspend fun deleteMenuItem(itemId: String) {
        firestore.delete(FirebaseCollections.MENUS, itemId)
    }
}

@Singleton
class TableRepositoryImpl @Inject constructor(
    private val firestore: FirestoreDataSource
) : TableRepository {
    override fun observeTables(restaurantId: String): Flow<List<RestaurantTable>> {
        val query = firestore.firestore.collection(FirebaseCollections.TABLES)
            .whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(RestaurantTable::class.java)?.copy(id = it.id) }
        }
    }

    override suspend fun upsertTable(table: RestaurantTable): String {
        val id = table.id.ifBlank { firestore.firestore.collection(FirebaseCollections.TABLES).document().id }
        firestore.set(FirebaseCollections.TABLES, id, table.copy(id = id))
        return id
    }

    override suspend fun updateStatus(tableId: String, status: TableStatus) {
        firestore.update(FirebaseCollections.TABLES, tableId, mapOf("status" to status.name))
    }

    override suspend fun deleteTable(tableId: String) {
        firestore.delete(FirebaseCollections.TABLES, tableId)
    }

    override fun observeReservations(restaurantId: String): Flow<List<Reservation>> {
        val query = firestore.firestore.collection(FirebaseCollections.RESERVATIONS)
            .whereEqualTo("restaurantId", restaurantId)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(Reservation::class.java)?.copy(id = it.id) }
        }
    }

    override fun observeUserReservations(customerId: String): Flow<List<Reservation>> {
        val query = firestore.firestore.collection(FirebaseCollections.RESERVATIONS)
            .whereEqualTo("customerId", customerId)
        return firestore.listenQuery(query).map { docs ->
            docs.mapNotNull { it.toObject(Reservation::class.java)?.copy(id = it.id) }
        }
    }

    override suspend fun createReservation(reservation: Reservation): String {
        val id = reservation.id.ifBlank { firestore.firestore.collection(FirebaseCollections.RESERVATIONS).document().id }
        firestore.set(FirebaseCollections.RESERVATIONS, id, reservation.copy(id = id))
        return id
    }

    override suspend fun updateReservationStatus(reservationId: String, status: String) {
        firestore.update(FirebaseCollections.RESERVATIONS, reservationId, mapOf("status" to status))
        if (status == "CHECKED_IN") {
            val resDoc = firestore.firestore.collection(FirebaseCollections.RESERVATIONS).document(reservationId).get().await()
            val tableId = resDoc.getString("tableId")
            if (!tableId.isNullOrBlank()) {
                updateStatus(tableId, TableStatus.OCCUPIED)
            }
        } else if (status == "CANCELLED") {
            val resDoc = firestore.firestore.collection(FirebaseCollections.RESERVATIONS).document(reservationId).get().await()
            val tableId = resDoc.getString("tableId")
            if (!tableId.isNullOrBlank()) {
                updateStatus(tableId, TableStatus.AVAILABLE)
            }
        }
    }
}

