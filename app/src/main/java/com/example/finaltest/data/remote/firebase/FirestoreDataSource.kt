package com.example.finaltest.data.remote.firebase

import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FirestoreDataSource @Inject constructor(
    val firestore: FirebaseFirestore
) {
    suspend fun set(collection: String, id: String, data: Any) {
        firestore.collection(collection).document(id).set(data).await()
    }

    suspend fun add(collection: String, data: Any): String {
        return firestore.collection(collection).add(data).await().id
    }

    suspend fun update(collection: String, id: String, data: Map<String, Any?>) {
        firestore.collection(collection).document(id).update(data).await()
    }

    suspend fun delete(collection: String, id: String) {
        firestore.collection(collection).document(id).delete().await()
    }

    suspend fun get(collection: String, id: String): DocumentSnapshot {
        return firestore.collection(collection).document(id).get().await()
    }

    fun listenDocument(collection: String, id: String): Flow<DocumentSnapshot?> = callbackFlow {
        val registration = firestore.collection(collection).document(id)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                trySend(snapshot)
            }
        awaitClose { registration.remove() }
    }

    fun listenQuery(query: Query): Flow<List<DocumentSnapshot>> = callbackFlow {
        val registration = query.addSnapshotListener { snapshot, error ->
            if (error != null) {
                close(error)
                return@addSnapshotListener
            }
            trySend(snapshot?.documents.orEmpty())
        }
        awaitClose { registration.remove() }
    }
}
