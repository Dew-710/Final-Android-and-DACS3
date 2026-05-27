package com.example.finaltest.core.error

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.firestore.FirebaseFirestoreException
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ErrorHandler @Inject constructor() {

    fun map(throwable: Throwable): AppException {
        return when (throwable) {
            is AppException -> throwable
            is FirebaseAuthException -> mapAuthException(throwable)
            is FirebaseFirestoreException -> mapFirestoreException(throwable)
            is FirebaseNetworkException,
            is IOException -> AppException.Network(cause = throwable)
            else -> AppException.Unknown(
                message = throwable.message ?: "Something went wrong",
                cause = throwable
            )
        }
    }

    fun userMessage(throwable: Throwable): String = map(throwable).message

    private fun mapAuthException(exception: FirebaseAuthException): AppException {
        val message = when (exception.errorCode) {
            "ERROR_INVALID_EMAIL" -> "Invalid email address"
            "ERROR_USER_NOT_FOUND" -> "Account does not exist"
            "ERROR_WRONG_PASSWORD" -> "Incorrect password"
            "ERROR_EMAIL_ALREADY_IN_USE" -> "Email is already registered"
            "ERROR_WEAK_PASSWORD" -> "Password is too weak"
            "ERROR_USER_DISABLED" -> "Account has been disabled"
            else -> exception.message ?: "Authentication failed"
        }
        return AppException.Auth(message, exception)
    }

    private fun mapFirestoreException(exception: FirebaseFirestoreException): AppException {
        return when (exception.code) {
            FirebaseFirestoreException.Code.PERMISSION_DENIED ->
                AppException.PermissionDenied(cause = exception)
            FirebaseFirestoreException.Code.NOT_FOUND ->
                AppException.NotFound("Requested data was not found", exception)
            FirebaseFirestoreException.Code.UNAVAILABLE ->
                AppException.Network(cause = exception)
            else -> AppException.Unknown(
                message = exception.message ?: "Firestore operation failed",
                cause = exception
            )
        }
    }
}
