package com.pik.core.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Bold, expressive, high-contrast palette (no generic SaaS blue or purple-card tropes)
private val PikCoral = Color(0xFFFF4D6D)
private val PikAmber = Color(0xFFFFB703)
private val PikMint = Color(0xFF06D6A0)
private val PikObsidian = Color(0xFF0D0F14)
private val PikObsidianSurface = Color(0xFF161922)
private val PikWarmPaper = Color(0xFFFFFBF7)
private val PikWarmSurface = Color(0xFFF5EFE8)

private val PikDarkColors = darkColorScheme(
    primary = PikCoral,
    onPrimary = Color.White,
    secondary = PikAmber,
    onSecondary = PikObsidian,
    tertiary = PikMint,
    background = PikObsidian,
    onBackground = Color(0xFFF6F7FB),
    surface = PikObsidianSurface,
    onSurface = Color(0xFFF6F7FB),
)

private val PikLightColors = lightColorScheme(
    primary = Color(0xFFD9264E),
    onPrimary = Color.White,
    secondary = Color(0xFFD98200),
    onSecondary = Color.White,
    tertiary = Color(0xFF008763),
    background = PikWarmPaper,
    onBackground = Color(0xFF16181E),
    surface = PikWarmSurface,
    onSurface = Color(0xFF16181E),
)

private val PikTypography = Typography(
    headlineSmall = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        letterSpacing = (-0.25).sp,
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        letterSpacing = (-0.15).sp,
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
    ),
    labelLarge = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
        letterSpacing = 0.1.sp,
    ),
)

private val PikShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
)

@Composable
fun PikTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) PikDarkColors else PikLightColors,
        typography = PikTypography,
        shapes = PikShapes,
        content = content,
    )
}
