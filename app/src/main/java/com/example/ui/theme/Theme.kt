package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

val LocalIsDarkTheme = staticCompositionLocalOf { false }

// Modern GenZ Aesthetics Color Palette:
// Base background: #07111F (Deep Navy)
// Vibrant neon accents: #20E58A (Electric Green) and #2563EB (Primary Blue)
val GenZNavyBackground = Color(0xFF07111F)
val GenZElectricGreen = Color(0xFF20E58A)
val GenZPrimaryBlue = Color(0xFF2563EB)
val GenZElectricBlue = Color(0xFF388BFF)

private val DarkColorScheme =
  darkColorScheme(
    primary = GenZPrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF173264),
    onPrimaryContainer = Color.White,
    secondary = GenZElectricGreen,
    onSecondary = GenZNavyBackground,
    secondaryContainer = Color(0xFF0A3F2C),
    onSecondaryContainer = Color(0xFF34F5A1),
    tertiary = Color(0xFF00E5FF),
    onTertiary = GenZNavyBackground,
    tertiaryContainer = Color(0xFF00384D),
    onTertiaryContainer = Color(0xFFE0F2FE),
    background = GenZNavyBackground,
    onBackground = Color.White,
    surface = Color(0xFF0C192E),
    onSurface = Color.White,
    surfaceVariant = Color(0xFF142540),
    onSurfaceVariant = Color(0xFFE2E8F0),
    outline = Color(0xFF1B3153)
  )

private val LightColorScheme =
  lightColorScheme(
    primary = GenZPrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEFF6FF),
    onPrimaryContainer = Color(0xFF0F172A),
    secondary = GenZElectricGreen,
    onSecondary = GenZNavyBackground,
    secondaryContainer = Color(0xFFECFDF5),
    onSecondaryContainer = Color(0xFF064E3B),
    tertiary = Color(0xFF00E5FF),
    onTertiary = GenZNavyBackground,
    tertiaryContainer = Color(0xFFE0F2FE),
    onTertiaryContainer = Color(0xFF0369A1),
    background = Color(0xFFF4F7FC),
    onBackground = Color(0xFF0F172A),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF0F172A),
    surfaceVariant = Color(0xFFEEF3FA),
    onSurfaceVariant = Color(0xFF475569),
    outline = Color(0xFFE2E8F0)
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme =
    when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
        val context = LocalContext.current
        if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      darkTheme -> DarkColorScheme
      else -> LightColorScheme
    }

  CompositionLocalProvider(LocalIsDarkTheme provides darkTheme) {
      MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
  }
}
