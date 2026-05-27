package com.example.finaltest.presentation.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.finaltest.core.common.UiState
import com.example.finaltest.navigation.Routes

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.autoLogin()
    }

    LaunchedEffect(state) {
        val value = state
        if (value is UiState.Success) {
            val user = value.data
            val route = user?.let { viewModel.routeFor(it.role) } ?: Routes.LOGIN
            navController.navigate(route) {
                popUpTo(Routes.SPLASH) { inclusive = true }
            }
        }
    }

    AuthContainer(title = "Restaurant Management", subtitle = "Loading session") {
        CircularProgressIndicator()
    }
}

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    LaunchedEffect(state) {
        val value = state
        if (value is UiState.Success && value.data != null) {
            navController.navigate(viewModel.routeFor(value.data.role)) {
                popUpTo(Routes.LOGIN) { inclusive = true }
            }
        }
    }

    AuthContainer(title = "Login", subtitle = "Sign in to continue") {
        OutlinedTextField(email, { email = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Email") })
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { viewModel.login(email, password) }
        ) { Text("Login") }
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = { navController.navigate(Routes.REGISTER) }
        ) { Text("Create account") }
        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = { navController.navigate(Routes.FORGOT_PASSWORD) }
        ) { Text("Forgot password") }
        Spacer(Modifier.height(16.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = androidx.compose.ui.graphics.Color(0xFF0F766E)
            ),
            onClick = { viewModel.forceCloudSeed() }
        ) { Text("Seed Demo Database") }
        AuthStateText(state)

    }
}

@Composable
fun RegisterScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    AuthContainer(title = "Register", subtitle = "Create customer account") {
        OutlinedTextField(name, { name = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Name") })
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(email, { email = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Email") })
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(16.dp))
        Button(modifier = Modifier.fillMaxWidth(), onClick = { viewModel.register(name, email, password) }) {
            Text("Register")
        }
        OutlinedButton(modifier = Modifier.fillMaxWidth(), onClick = { navController.popBackStack() }) {
            Text("Back to login")
        }
        AuthStateText(state)
    }
}

@Composable
fun ForgotPasswordScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var email by remember { mutableStateOf("") }

    AuthContainer(title = "Reset password", subtitle = "Receive reset link by email") {
        OutlinedTextField(email, { email = it }, modifier = Modifier.fillMaxWidth(), label = { Text("Email") })
        Spacer(Modifier.height(16.dp))
        Button(modifier = Modifier.fillMaxWidth(), onClick = { viewModel.forgotPassword(email) }) {
            Text("Send reset email")
        }
        OutlinedButton(modifier = Modifier.fillMaxWidth(), onClick = { navController.popBackStack() }) {
            Text("Back")
        }
        AuthStateText(state)
    }
}

@Composable
private fun AuthContainer(
    title: String,
    subtitle: String,
    content: @Composable ColumnScopeMarker.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(24.dp))
        ColumnScopeMarker.content()
    }
}

private object ColumnScopeMarker

@Composable
private fun AuthStateText(state: UiState<*>) {
    when (state) {
        UiState.Loading -> {
            Spacer(Modifier.height(12.dp))
            CircularProgressIndicator()
        }
        is UiState.Error -> {
            Spacer(Modifier.height(12.dp))
            Text(state.message, color = MaterialTheme.colorScheme.error)
        }
        else -> Unit
    }
}
