package com.example.kwork.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Design colors are mapped onto MaterialTheme slots so the whole screen
// switches with a single ColorScheme — the theme is "only colors".
//   background            -> screen background
//   onBackground          -> logo + CONTOUR wordmark
//   surfaceVariant        -> text field background
//   onSurface             -> text typed into fields
//   onSurfaceVariant      -> field labels / placeholders
//   primary / onPrimary   -> "Log-in" button
//   secondaryContainer /
//   onSecondaryContainer  -> "Continue with Google" button

private val DarkColorScheme = darkColorScheme(
    background = DarkBackground,
    onBackground = DarkBrand,
    surfaceVariant = DarkField,
    onSurface = DarkFieldText,
    onSurfaceVariant = DarkLabel,
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    secondaryContainer = DarkGoogle,
    onSecondaryContainer = DarkOnGoogle,
)

private val LightColorScheme = lightColorScheme(
    background = LightBackground,
    onBackground = LightBrand,
    surfaceVariant = LightField,
    onSurface = LightFieldText,
    onSurfaceVariant = LightLabel,
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    secondaryContainer = LightGoogle,
    onSecondaryContainer = LightOnGoogle,
)

@Composable
fun KworkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = Typography,
        content = content
    )
}
