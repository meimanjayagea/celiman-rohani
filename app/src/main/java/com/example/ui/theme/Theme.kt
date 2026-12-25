package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val SabdaLightColorScheme = lightColorScheme(
    primary = ElectricBlueLight,
    onPrimary = OnElectricBlueLight,
    primaryContainer = IceBlueContainerLight,
    onPrimaryContainer = OnIceBlueContainerLight,
    secondary = CyanAccentLight,
    onSecondary = OnCyanAccentLight,
    secondaryContainer = CyanContainerLight,
    onSecondaryContainer = OnCyanContainerLight,
    tertiary = IndigoLight,
    onTertiary = OnIndigoLight,
    tertiaryContainer = IndigoContainerLight,
    onTertiaryContainer = OnIndigoContainerLight,
    background = IceBgLight,
    onBackground = DeepNavyInkLight,
    surface = IceBgLight,
    onSurface = DeepNavyInkLight,
    surfaceVariant = IceSurfaceLight,
    onSurfaceVariant = SlateMutedLight,
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = IceSurfaceLowLight,
    surfaceContainer = IceSurfaceLight,
    surfaceContainerHigh = IceSurfaceHighLight,
    surfaceContainerHighest = IceSurfaceHighestLight,
    outline = BlueOutlineLight,
    outlineVariant = IceDividerLight,
    error = ErrorLight,
    onError = Color.White
)

private val SabdaDarkColorScheme = darkColorScheme(
    primary = NeonCyanDark,
    onPrimary = OnNeonCyanDark,
    primaryContainer = DeepElectricContainerDark,
    onPrimaryContainer = OnDeepElectricContainerDark,
    secondary = RoyalBlueDark,
    onSecondary = OnRoyalBlueDark,
    secondaryContainer = RoyalBlueContainerDark,
    onSecondaryContainer = OnRoyalBlueContainerDark,
    tertiary = ElectricVioletDark,
    onTertiary = OnElectricVioletDark,
    tertiaryContainer = ElectricVioletContainerDark,
    onTertiaryContainer = OnElectricVioletContainerDark,
    background = ObsidianBgDark,
    onBackground = IceInkDark,
    surface = ObsidianBgDark,
    onSurface = IceInkDark,
    surfaceVariant = ObsidianSurfaceDark,
    onSurfaceVariant = SilverBlueMutedDark,
    surfaceContainerLowest = ObsidianSurfaceLowestDark,
    surfaceContainerLow = ObsidianSurfaceLowDark,
    surfaceContainer = ObsidianSurfaceDark,
    surfaceContainerHigh = ObsidianSurfaceHighDark,
    surfaceContainerHighest = ObsidianSurfaceHighestDark,
    outline = NeonBorderDark,
    outlineVariant = SubtleBlueDividerDark,
    error = ErrorDark,
    onError = Color(0xFF3E0812)
)

val SabdaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

@Composable
fun SabdaTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (darkTheme) SabdaDarkColorScheme else SabdaLightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).apply {
                    isAppearanceLightStatusBars = !darkTheme
                    isAppearanceLightNavigationBars = !darkTheme
                }
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = SabdaTypography,
        shapes = SabdaShapes,
        content = content
    )
}
