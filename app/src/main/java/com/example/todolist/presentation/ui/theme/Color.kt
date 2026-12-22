package com.example.todolist.presentation.ui.theme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal val LightColors = lightColorScheme(
    primary = Color(0xFF176B61), onPrimary = Color.White,
    primaryContainer = Color(0xFFB4EFE3), onPrimaryContainer = Color(0xFF00201C),
    secondary = Color(0xFF4A635E), tertiary = Color(0xFF486383),
    background = Color(0xFFF5FAF8), surface = Color(0xFFF5FAF8),
    onBackground = Color(0xFF172321), onSurface = Color(0xFF172321),
    surfaceVariant = Color(0xFFDCE5E1), onSurfaceVariant = Color(0xFF414D49)
)
internal val DarkColors = darkColorScheme(
    primary = Color(0xFF98D6C9), onPrimary = Color(0xFF00382F),
    primaryContainer = Color(0xFF005048), onPrimaryContainer = Color(0xFFB4EFE3),
    secondary = Color(0xFFB2CCC6), tertiary = Color(0xFFAFC8EF),
    background = Color(0xFF101D1A), surface = Color(0xFF101D1A),
    onBackground = Color(0xFFD8E5E1), onSurface = Color(0xFFD8E5E1),
    surfaceVariant = Color(0xFF414D49), onSurfaceVariant = Color(0xFFC0CBC6)
)
