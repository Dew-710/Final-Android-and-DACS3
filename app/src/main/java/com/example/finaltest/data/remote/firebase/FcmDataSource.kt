package com.example.finaltest.data.remote.firebase

import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FcmDataSource @Inject constructor(
    private val messaging: FirebaseMessaging
) {
    suspend fun getToken(): String = messaging.token.await()

    suspend fun subscribe(topic: String) {
        messaging.subscribeToTopic(topic).await()
    }

    suspend fun unsubscribe(topic: String) {
        messaging.unsubscribeFromTopic(topic).await()
    }
}
