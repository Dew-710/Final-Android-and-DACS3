package com.example.finaltest.domain.repository

import com.example.finaltest.domain.model.AppUser
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<AppUser?>
    suspend fun login(email: String, password: String): AppUser
    suspend fun register(name: String, email: String, password: String): AppUser
    suspend fun sendEmailVerification()
    suspend fun forgotPassword(email: String)
    suspend fun logout()
    suspend fun getCurrentUser(): AppUser?
}
