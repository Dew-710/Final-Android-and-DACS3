package com.example.finaltest.presentation.auth

import androidx.lifecycle.viewModelScope
import com.example.finaltest.core.base.BaseViewModel
import com.example.finaltest.core.common.UiState
import com.example.finaltest.core.error.ErrorHandler
import com.example.finaltest.core.model.Role
import com.example.finaltest.domain.model.AppUser
import com.example.finaltest.domain.usecase.auth.ForgotPasswordUseCase
import com.example.finaltest.domain.usecase.auth.GetCurrentUserUseCase
import com.example.finaltest.domain.usecase.auth.LoginUseCase
import com.example.finaltest.domain.usecase.auth.LogoutUseCase
import com.example.finaltest.domain.usecase.auth.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    errorHandler: com.example.finaltest.core.error.ErrorHandler,
    private val loginUseCase: com.example.finaltest.domain.usecase.auth.LoginUseCase,
    private val registerUseCase: com.example.finaltest.domain.usecase.auth.RegisterUseCase,
    private val forgotPasswordUseCase: com.example.finaltest.domain.usecase.auth.ForgotPasswordUseCase,
    private val logoutUseCase: com.example.finaltest.domain.usecase.auth.LogoutUseCase,
    private val getCurrentUserUseCase: com.example.finaltest.domain.usecase.auth.GetCurrentUserUseCase,
    private val appStartupSeeder: com.example.finaltest.data.service.AppStartupSeeder,
    private val demoSeeder: com.example.finaltest.data.service.DemoSeeder
) : BaseViewModel(errorHandler) {

    fun forceCloudSeed() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            runCatching { appStartupSeeder.forceSeed() }
                .onSuccess {
                    showMessage("Cloud Database Seed Successful!")
                    _state.value = UiState.Idle
                }
                .onFailure {
                    showMessage("Cloud Seed Failed. Trying Client-side collection seed...")
                    forceClientSeed()
                }
        }
    }

    fun forceClientSeed() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            runCatching { demoSeeder.seed() }
                .onSuccess {
                    showMessage("Client Database Seed Successful!")
                    _state.value = UiState.Idle
                }
                .onFailure { _state.setError(it) }
        }
    }


    private val _state = MutableStateFlow<UiState<AppUser?>>(UiState.Idle)
    val state: StateFlow<UiState<AppUser?>> = _state.asStateFlow()

    fun autoLogin() {
        viewModelScope.launch {
            _state.value = UiState.Loading
            runCatching { getCurrentUserUseCase() }
                .onSuccess { _state.value = UiState.Success(it) }
                .onFailure { _state.setError(it) }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            runCatching { loginUseCase(email, password) }
                .onSuccess { _state.value = UiState.Success(it) }
                .onFailure { _state.setError(it) }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            runCatching { registerUseCase(name, email, password) }
                .onSuccess {
                    showMessage("Verification email sent")
                    _state.value = UiState.Success(it)
                }
                .onFailure { _state.setError(it) }
        }
    }

    fun forgotPassword(email: String) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            runCatching { forgotPasswordUseCase(email) }
                .onSuccess {
                    showMessage("Password reset email sent")
                    _state.value = UiState.Idle
                }
                .onFailure { _state.setError(it) }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            _state.value = UiState.Success(null)
        }
    }

    fun routeFor(role: Role): String = when (role) {
        Role.ADMIN -> com.example.finaltest.navigation.Routes.ADMIN_HOME
        Role.MANAGER -> com.example.finaltest.navigation.Routes.MANAGER_HOME
        Role.WAITER -> com.example.finaltest.navigation.Routes.WAITER_HOME
        Role.CASHIER -> com.example.finaltest.navigation.Routes.CASHIER_HOME
        Role.KITCHEN_STAFF -> com.example.finaltest.navigation.Routes.KITCHEN_HOME
        Role.CUSTOMER -> com.example.finaltest.navigation.Routes.CUSTOMER_HOME
    }

    fun updateProfile(userId: String, name: String, phone: String, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            runCatching {
                com.google.firebase.firestore.FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(userId)
                    .update(mapOf("name" to name, "phone" to phone))
                    .await()
            }.onSuccess {
                showMessage("Profile updated successfully")
                autoLogin()
                onSuccess()
            }.onFailure {
                showMessage("Failed to update profile: ${it.message}")
            }
        }
    }
}

