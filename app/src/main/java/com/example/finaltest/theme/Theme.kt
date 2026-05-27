package com.example.finaltest.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = RestaurantOrange,
    secondary = RestaurantGreen,
    background = RestaurantSurface,
    surface = RestaurantSurface,
    onBackground = RestaurantDark,
    onSurface = RestaurantDark
)

private val DarkColorScheme = darkColorScheme(
    primary = RestaurantOrange,
    secondary = RestaurantGreen,
    background = RestaurantDark,
    surface = RestaurantSurfaceDark
)

@Composable
fun RestaurantManagementTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppTypography,
        content = content
    )
}
