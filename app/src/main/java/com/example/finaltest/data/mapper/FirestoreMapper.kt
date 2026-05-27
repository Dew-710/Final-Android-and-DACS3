package com.example.finaltest.data.mapper

import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentSnapshot

inline fun <reified T : Any> DocumentSnapshot.toObjectWithId(idField: String = "id"): T? {
    val data = data?.toMutableMap() ?: return null
    data[idField] = id
    return reference.firestore.document(reference.path).let { toObject(T::class.java) }
}

fun serverTimestampMap(): Map<String, Any> = mapOf(
    "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
)

fun Timestamp?.toMillisOrZero(): Long = this?.toDate()?.time ?: 0L
