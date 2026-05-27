package com.example.finaltest.core.common

sealed interface UiState<out T> {
    data object Idle : UiState<Nothing>
    data object Loading : UiState<Nothing>
    data object Empty : UiState<Nothing>
    data object Offline : UiState<Nothing>
    data object Syncing : UiState<Nothing>
    data object PermissionDenied : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(
        val message: String,
        val throwable: Throwable? = null
    ) : UiState<Nothing>
}
