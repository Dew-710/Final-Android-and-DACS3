package com.example.finaltest.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finaltest.presentation.auth.ForgotPasswordScreen
import com.example.finaltest.presentation.auth.LoginScreen
import com.example.finaltest.presentation.auth.RegisterScreen
import com.example.finaltest.presentation.auth.SplashScreen
import com.example.finaltest.presentation.home.AdminHomeScreen
import com.example.finaltest.presentation.home.CashierHomeScreen
import com.example.finaltest.presentation.home.CustomerHomeScreen
import com.example.finaltest.presentation.home.Esp32PreviewScreen
import com.example.finaltest.presentation.home.KitchenHomeScreen
import com.example.finaltest.presentation.home.ManagerHomeScreen
import com.example.finaltest.presentation.home.SettingsScreen
import com.example.finaltest.presentation.home.WaiterHomeScreen
import com.example.finaltest.presentation.management.MenuScreen
import com.example.finaltest.presentation.management.RestaurantProfileScreen
import com.example.finaltest.presentation.management.StaffScreen
import com.example.finaltest.presentation.management.TableMapScreen
import com.example.finaltest.presentation.operations.AiAssistantScreen
import com.example.finaltest.presentation.operations.InventoryScreen
import com.example.finaltest.presentation.operations.IotDeviceScreen
import com.example.finaltest.presentation.operations.KitchenBoardScreen
import com.example.finaltest.presentation.operations.NotificationScreen
import com.example.finaltest.presentation.operations.OrderScreen
import com.example.finaltest.presentation.operations.PaymentScreen
import com.example.finaltest.presentation.operations.ReportScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(navController)
        }
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }
        composable(Routes.REGISTER) {
            RegisterScreen(navController)
        }
        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(navController)
        }
        composable(Routes.MANAGER_HOME) {
            ManagerHomeScreen(navController)
        }
        composable(Routes.WAITER_HOME) {
            WaiterHomeScreen(navController)
        }
        composable(Routes.KITCHEN_HOME) {
            KitchenHomeScreen(navController)
        }
        composable(Routes.CASHIER_HOME) {
            CashierHomeScreen(navController)
        }
        composable(Routes.CUSTOMER_HOME) {
            CustomerHomeScreen(navController)
        }
        composable(Routes.ADMIN_HOME) {
            AdminHomeScreen(navController)
        }
        composable("${Routes.STAFF}/{restaurantId}") {
            StaffScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.RESTAURANT}/{restaurantId}/{ownerId}") {
            RestaurantProfileScreen(
                restaurantId = it.arguments?.getString("restaurantId").orEmpty(),
                ownerId = it.arguments?.getString("ownerId").orEmpty()
            )
        }
        composable("${Routes.MENU}/{restaurantId}") {
            MenuScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.TABLES}/{restaurantId}") {
            TableMapScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.ORDERS}/{restaurantId}") {
            OrderScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.KITCHEN_BOARD}/{restaurantId}") {
            KitchenBoardScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.PAYMENTS}/{restaurantId}") {
            PaymentScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.INVENTORY}/{restaurantId}") {
            InventoryScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.NOTIFICATIONS}/{restaurantId}/{userId}") {
            NotificationScreen(
                restaurantId = it.arguments?.getString("restaurantId").orEmpty(),
                userId = it.arguments?.getString("userId").orEmpty()
            )
        }
        composable("${Routes.REPORTS}/{restaurantId}") {
            ReportScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable("${Routes.AI}/{restaurantId}/{userId}") {
            AiAssistantScreen(
                restaurantId = it.arguments?.getString("restaurantId").orEmpty(),
                userId = it.arguments?.getString("userId").orEmpty()
            )
        }
        composable("${Routes.IOT}/{restaurantId}") {
            IotDeviceScreen(it.arguments?.getString("restaurantId").orEmpty())
        }
        composable(Routes.SETTINGS) {
            SettingsScreen()
        }
        composable(Routes.ESP32_PREVIEW) {
            Esp32PreviewScreen()
        }
    }
}

@Composable
private fun PhaseOnePlaceholderScreen(
    title: String,
    subtitle: String
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                modifier = Modifier.padding(top = 8.dp),
                text = subtitle,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
