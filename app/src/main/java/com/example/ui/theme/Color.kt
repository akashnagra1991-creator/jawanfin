package com.example.ui.theme

import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.TextFieldColors
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun isDark() = LocalIsDarkTheme.current

// Modern Vibrant GenZ FinTech Color Palette
// Deep Navy Background (#07111F), High-Contrast Neon Accents (Electric Mint, Neon Cyan, Neon Amber, Neon Rose, Cyber Violet)

// Primary Surfaces & Backgrounds
val LightBackground: Color @Composable get() = if (isDark()) Color(0xFF07111F) else Color(0xFFF4F7FC)
val LightSurface: Color @Composable get() = if (isDark()) Color(0xFF0C192E) else Color(0xFFFFFFFF)
val LightSurfaceVariant: Color @Composable get() = if (isDark()) Color(0xFF142540) else Color(0xFFEEF3FA)
val LightSurfaceSubtle: Color @Composable get() = if (isDark()) Color(0xFF0F1E36) else Color(0xFFF8FAFD)

// Hairline Borders & High-Tech Subtle Dividers
val LightBorder: Color @Composable get() = if (isDark()) Color(0xFF1B3153) else Color(0xFFE2E8F0)
val LightBorderSubtle: Color @Composable get() = if (isDark()) Color(0xFF152843) else Color(0xFFEDF2F7)
val LightBorderStrong: Color @Composable get() = if (isDark()) Color(0xFF284877) else Color(0xFFCBD5E1)

// Crisp Slate Grayscale & High Contrast Typography
val Slate950: Color @Composable get() = if (isDark()) Color(0xFFFFFFFF) else Color(0xFF07111F)
val Slate900: Color @Composable get() = if (isDark()) Color(0xFFF8FAFC) else Color(0xFF0F172A)
val Slate800: Color @Composable get() = if (isDark()) Color(0xFFF1F5F9) else Color(0xFF1E293B)
val Slate700: Color @Composable get() = if (isDark()) Color(0xFFE2E8F0) else Color(0xFF334155)
val Slate600: Color @Composable get() = if (isDark()) Color(0xFFCBD5E1) else Color(0xFF475569)
val Slate500: Color @Composable get() = if (isDark()) Color(0xFF94A3B8) else Color(0xFF64748B)
val Slate400: Color @Composable get() = if (isDark()) Color(0xFF64748B) else Color(0xFF94A3B8)
val Slate300: Color @Composable get() = if (isDark()) Color(0xFF475569) else Color(0xFFCBD5E1)
val Slate200: Color @Composable get() = if (isDark()) Color(0xFF334155) else Color(0xFFE2E8F0)
val Slate100: Color @Composable get() = if (isDark()) Color(0xFF1E293B) else Color(0xFFF1F5F9)
val Slate50: Color @Composable get() = if (isDark()) Color(0xFF0C192E) else Color(0xFFF8FAFC)

// Primary Brand Color: Electric Cobalt / High-Energy GenZ Blue
val FinTechBlue: Color @Composable get() = if (isDark()) Color(0xFF388BFF) else Color(0xFF2563EB)
val FinTechBlueLight: Color @Composable get() = if (isDark()) Color(0xFF60A5FA) else Color(0xFF3B82F6)
val FinTechBlueContainer: Color @Composable get() = if (isDark()) Color(0xFF173264) else Color(0xFFEFF6FF)
val FinTechBlueDark: Color @Composable get() = if (isDark()) Color(0xFF93C5FD) else Color(0xFF1D4ED8)

// Neon Accent 1: Electric Mint / Cyber Emerald (#20E58A / #00F59B)
val FinTechGreen: Color @Composable get() = if (isDark()) Color(0xFF20E58A) else Color(0xFF059669)
val FinTechGreenLight: Color @Composable get() = if (isDark()) Color(0xFF34F5A1) else Color(0xFF10B981)
val FinTechGreenContainer: Color @Composable get() = if (isDark()) Color(0xFF0A3F2C) else Color(0xFFECFDF5)

// Neon Accent 2: Hot Coral / Neon Rose (#FF2E63 / #F43F5E)
val FinTechRose: Color @Composable get() = if (isDark()) Color(0xFFFF3366) else Color(0xFFE11D48)
val FinTechRoseLight: Color @Composable get() = if (isDark()) Color(0xFFFF6688) else Color(0xFFF43F5E)
val FinTechRoseContainer: Color @Composable get() = if (isDark()) Color(0xFF4A1020) else Color(0xFFFFF1F2)

// Neon Accent 3: Cyber Gold / Electric Amber (#FFB800 / #F59E0B)
val FinTechAmber: Color @Composable get() = if (isDark()) Color(0xFFFFB800) else Color(0xFFD97706)
val FinTechAmberLight: Color @Composable get() = if (isDark()) Color(0xFFFFC72C) else Color(0xFFF59E0B)
val FinTechAmberContainer: Color @Composable get() = if (isDark()) Color(0xFF422800) else Color(0xFFFFFBEB)

// Neon Accent 4: Cyber Cyan / Hyper Blue (#00E5FF)
val NeonCyan: Color @Composable get() = if (isDark()) Color(0xFF00E5FF) else Color(0xFF0284C7)
val NeonCyanContainer: Color @Composable get() = if (isDark()) Color(0xFF00384D) else Color(0xFFE0F2FE)

// Neon Accent 5: Digital Violet / Ultraviolet (#A855F7 / #8B5CF6)
val CyberViolet: Color @Composable get() = if (isDark()) Color(0xFFC084FC) else Color(0xFF7C3AED)
val CyberVioletContainer: Color @Composable get() = if (isDark()) Color(0xFF38125C) else Color(0xFFF3E8FF)

// Aliases for compatibility with legacy and sub-components
val TacticalNavy: Color @Composable get() = FinTechBlue
val TacticalNavyLight: Color @Composable get() = FinTechBlueLight
val TacticalNavyUltraLight: Color @Composable get() = FinTechBlueContainer
val TacticalObsidian: Color @Composable get() = Slate900
val TacticalNavyDark: Color @Composable get() = FinTechBlueDark
val Navy900: Color @Composable get() = FinTechBlue
val Navy800: Color @Composable get() = if (isDark()) Color(0xFFBFDBFE) else Color(0xFF1E3A8A)
val Navy700: Color @Composable get() = FinTechBlueLight
val Navy600: Color @Composable get() = FinTechBlueLight
val Navy100: Color @Composable get() = FinTechBlueContainer
val Navy100_Color: Color @Composable get() = FinTechBlueContainer
val Navy50: Color @Composable get() = if (isDark()) Color(0xFF172554) else Color(0xFFF0F4F9)

val RoyalIndigo: Color @Composable get() = if (isDark()) Color(0xFFA5B4FC) else Color(0xFF4338CA)
val RoyalIndigoLight: Color @Composable get() = if (isDark()) Color(0xFFC7D2FE) else Color(0xFF4F46E5)
val Indigo50: Color @Composable get() = if (isDark()) Color(0xFF1E1B4B) else Color(0xFFEEF2FF)
val Indigo100: Color @Composable get() = if (isDark()) Color(0xFF312E81) else Color(0xFFE0E7FF)
val Indigo600: Color @Composable get() = RoyalIndigo

val ElectricCyan: Color @Composable get() = if (isDark()) Color(0xFF38BDF8) else Color(0xFF0369A1)
val ElectricCyanContainer: Color @Composable get() = if (isDark()) Color(0xFF0C4A6E) else Color(0xFFF0F9FF)

val GoldMetallic: Color @Composable get() = FinTechAmber
val GoldLight: Color @Composable get() = FinTechAmberLight
val GoldDark: Color @Composable get() = FinTechAmber
val GoldContainer: Color @Composable get() = FinTechAmberContainer

val CyberEmerald: Color @Composable get() = FinTechGreen
val CyberEmeraldBright: Color @Composable get() = FinTechGreenLight
val CyberEmeraldContainer: Color @Composable get() = FinTechGreenContainer
val Emerald50: Color @Composable get() = FinTechGreenContainer
val Emerald100: Color @Composable get() = FinTechGreenContainer
val Emerald500: Color @Composable get() = FinTechGreen
val Emerald600: Color @Composable get() = FinTechGreen

val SignalRose: Color @Composable get() = FinTechRose
val SignalRoseBright: Color @Composable get() = FinTechRoseLight
val SignalRoseContainer: Color @Composable get() = FinTechRoseContainer
val Rose50: Color @Composable get() = FinTechRoseContainer
val Rose100: Color @Composable get() = FinTechRoseContainer
val Rose500: Color @Composable get() = FinTechRose

val Amber50: Color @Composable get() = FinTechAmberContainer
val Amber100: Color @Composable get() = FinTechAmberContainer
val Amber500: Color @Composable get() = FinTechAmber

val BackgroundLight: Color @Composable get() = LightBackground
val SurfaceLight: Color @Composable get() = LightSurface
val SurfaceVariantLight: Color @Composable get() = LightSurfaceVariant
val BorderLight: Color @Composable get() = LightBorder
val TacticalCardBg: Color @Composable get() = LightSurface
val TacticalCardBorder: Color @Composable get() = LightBorder

@Composable
fun jawanTextFieldColors(
    accentBorderColor: Color = FinTechBlue
): TextFieldColors = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Slate900,
    unfocusedTextColor = Slate900,
    focusedContainerColor = LightSurface,
    unfocusedContainerColor = LightSurface,
    focusedBorderColor = accentBorderColor,
    unfocusedBorderColor = LightBorder,
    focusedLabelColor = accentBorderColor,
    unfocusedLabelColor = Slate500,
    focusedPlaceholderColor = Slate400,
    unfocusedPlaceholderColor = Slate400,
    focusedLeadingIconColor = accentBorderColor,
    unfocusedLeadingIconColor = Slate500,
    focusedTrailingIconColor = accentBorderColor,
    unfocusedTrailingIconColor = Slate500,
    cursorColor = accentBorderColor
)
