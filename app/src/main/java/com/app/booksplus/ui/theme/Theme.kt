package com.app.booksplus.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ── Palette ──────────────────────────────────────────────────────────────────

object FolioColors {
    // Neutrals
    val Charcoal900 = Color(0xFF2C2C2A)
    val Charcoal800 = Color(0xFF444441)
    val Charcoal600 = Color(0xFF5F5E5A)
    val Charcoal400 = Color(0xFF888780)
    val Charcoal200 = Color(0xFFB4B2A9)
    val Charcoal100 = Color(0xFFD3D1C7)
    val Charcoal50  = Color(0xFFF1EFE8)
    val White       = Color(0xFFFFFFFF)

    // Accent covers (used for auto-generated book covers)
    val CoverPurple = Color(0xFF534AB7)
    val CoverTeal   = Color(0xFF1D9E75)
    val CoverCoral  = Color(0xFFD85A30)
    val CoverPink   = Color(0xFFD4537E)
    val CoverBlue   = Color(0xFF378ADD)

    // Highlight
    val Amber400 = Color(0xFFFAC775)
}

private val LightColorScheme = lightColorScheme(
    primary            = FolioColors.Charcoal900,
    onPrimary          = FolioColors.Charcoal50,
    secondary          = FolioColors.Charcoal600,
    onSecondary        = FolioColors.White,
    background         = FolioColors.White,
    onBackground       = FolioColors.Charcoal900,
    surface            = FolioColors.White,
    onSurface          = FolioColors.Charcoal900,
    surfaceVariant     = FolioColors.Charcoal50,
    onSurfaceVariant   = FolioColors.Charcoal600,
    outline            = FolioColors.Charcoal100,
    outlineVariant     = FolioColors.Charcoal50,
)

private val DarkColorScheme = darkColorScheme(
    primary            = FolioColors.Charcoal50,
    onPrimary          = FolioColors.Charcoal900,
    secondary          = FolioColors.Charcoal200,
    onSecondary        = FolioColors.Charcoal900,
    background         = FolioColors.Charcoal900,
    onBackground       = FolioColors.Charcoal50,
    surface            = FolioColors.Charcoal800,
    onSurface          = FolioColors.Charcoal50,
    surfaceVariant     = FolioColors.Charcoal800,
    onSurfaceVariant   = FolioColors.Charcoal200,
    outline            = FolioColors.Charcoal600,
    outlineVariant     = FolioColors.Charcoal800,
)

// ── Typography ────────────────────────────────────────────────────────────────
// Using system default; swap Font() refs once you add a custom font to res/font/

val FolioTypography = Typography(
    headlineLarge = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize   = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineMedium = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize   = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize   = 15.sp,
        lineHeight = 20.sp
    ),
    titleSmall = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize   = 13.sp,
        lineHeight = 18.sp
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize   = 14.sp,
        lineHeight = 22.sp
    ),
    bodySmall = TextStyle(
        fontWeight = FontWeight.W400,
        fontSize   = 12.sp,
        lineHeight = 18.sp
    ),
    labelSmall = TextStyle(
        fontWeight = FontWeight.W500,
        fontSize   = 10.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.05.sp
    ),
)

// ── Theme entry point ─────────────────────────────────────────────────────────

@Composable
fun FolioTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography  = FolioTypography,
        content     = content
    )
}
