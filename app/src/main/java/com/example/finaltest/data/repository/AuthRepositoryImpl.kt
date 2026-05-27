package com.example.finaltest.data.repository

import com.example.finaltest.core.common.Constants
import com.example.finaltest.core.error.AppException
import com.example.finaltest.core.model.Role
import com.example.finaltest.data.dto.UserDto
import com.example.finaltest.data.mapper.toDomain
import com.example.finaltest.data.remote.firebase.AuthDataSource
import com.example.finaltest.data.remote.firebase.FirebaseCollections
import com.example.finaltest.data.remote.firebase.FirestoreDataSource
import com.example.finaltest.domain.model.AppUser
import com.example.finaltest.domain.repository.AuthRepository
import com.example.finaltest.utils.DateTimeUtils
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authDataSource: AuthDataSource,
    private val firestoreDataSource: FirestoreDataSource
) : AuthRepository {

    override val currentUser: Flow<AppUser?> = callbackFlow {
        val auth = com.google.firebase.auth.FirebaseAuth.getInstance()
        val listener = com.google.firebase.auth.FirebaseAuth.AuthStateListener { firebaseAuth ->
            val firebaseUser = firebaseAuth.currentUser
            if (firebaseUser == null) {
                trySend(null)
            } else {
                kotlinx.coroutines.CoroutineScope(kotlinx.coroutines.Dispatchers.IO).launch {
                    runCatching { getUserProfile(firebaseUser.uid) }
                        .onSuccess { trySend(it) }
                        .onFailure { trySend(null) }
                }
            }
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    override suspend fun login(email: String, password: String): AppUser {
        authDataSource.login(email.trim(), password)
        return getCurrentUser() ?: throw AppException.Auth("User profile not found")
    }

    override suspend fun register(name: String, email: String, password: String): AppUser {
        if (password.length < Constants.MIN_PASSWORD_LENGTH) {
            throw AppException.Validation("Password must be at least ${Constants.MIN_PASSWORD_LENGTH} characters")
        }
        val firebaseUser = authDataSource.register(email.trim(), password)
        val now = DateTimeUtils.nowMillis()
        val user = UserDto(
            id = firebaseUser.uid,
            email = firebaseUser.email.orEmpty(),
            name = name.trim(),
            role = Role.CUSTOMER.code,
            emailVerified = firebaseUser.isEmailVerified,
            createdAt = now,
            updatedAt = now
        )
        firestoreDataSource.set(FirebaseCollections.USERS, firebaseUser.uid, user)
        authDataSource.sendEmailVerification()
        return user.toDomain()
    }

    override suspend fun sendEmailVerification() {
        authDataSource.sendEmailVerification()
    }

    override suspend fun forgotPassword(email: String) {
        authDataSource.sendPasswordReset(email.trim())
    }

    override suspend fun logout() {
        authDataSource.logout()
    }

    override suspend fun getCurrentUser(): AppUser? {
        val firebaseUser = authDataSource.currentUser ?: return null
        return getUserProfile(firebaseUser.uid).copy(emailVerified = firebaseUser.isEmailVerified)
    }

    private suspend fun getUserProfile(uid: String): AppUser {
        val snapshot = firestoreDataSource.get(FirebaseCollections.USERS, uid)
        val dto = snapshot.toObject(UserDto::class.java)?.copy(id = snapshot.id)
            ?: throw AppException.NotFound("User profile not found")
        return dto.toDomain()
    }
}
