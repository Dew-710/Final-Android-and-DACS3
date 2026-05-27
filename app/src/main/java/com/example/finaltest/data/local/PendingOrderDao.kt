package com.example.finaltest.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface PendingOrderDao {
    @Query("SELECT * FROM pending_orders ORDER BY createdAt ASC")
    fun observePendingOrders(): Flow<List<PendingOrderEntity>>

    @Upsert
    suspend fun upsert(entity: PendingOrderEntity)

    @Query("DELETE FROM pending_orders WHERE clientRequestId = :clientRequestId")
    suspend fun delete(clientRequestId: String)
}
