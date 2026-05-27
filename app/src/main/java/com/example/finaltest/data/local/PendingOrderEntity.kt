package com.example.finaltest.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.finaltest.core.sync.SyncStatus

@Entity(tableName = "pending_orders")
data class PendingOrderEntity(
    @PrimaryKey val clientRequestId: String,
    val restaurantId: String,
    val payload: String,
    val syncStatus: SyncStatus,
    val createdAt: Long
)
