package com.example.finaltest.core.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finaltest.core.common.UiState
import com.example.finaltest.core.error.ErrorHandler
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

abstract class BaseViewModel(
    private val errorHandler: ErrorHandler
) : ViewModel() {

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    protected val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        onUnhandledError(throwable)
    }

    protected fun launchSafe(block: suspend CoroutineScope.() -> Unit) {
        viewModelScope.launch(exceptionHandler, block = block)
    }

    protected fun <T> MutableStateFlow<UiState<T>>.setError(throwable: Throwable) {
        value = UiState.Error(errorHandler.userMessage(throwable), throwable)
    }

    protected fun showMessage(message: String) {
        _message.value = message
    }

    fun consumeMessage() {
        _message.value = null
    }

    protected open fun onUnhandledError(throwable: Throwable) {
        _message.value = errorHandler.userMessage(throwable)
    }
}
