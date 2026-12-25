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
    primary = ForestPrimaryLight,
    onPrimary = OnForestPrimaryLight,
    primaryContainer = SageContainerLight,
    onPrimaryContainer = OnSageContainerLight,
    secondary = BurnishedGoldLight,
    onSecondary = OnBurnishedGoldLight,
    secondaryContainer = GoldContainerLight,
    onSecondaryContainer = OnGoldContainerLight,
    tertiary = TerracottaLight,
    onTertiary = OnTerracottaLight,
    tertiaryContainer = TerracottaContainerLight,
    onTertiaryContainer = OnTerracottaContainerLight,
    background = ParchmentBgLight,
    onBackground = EspressoInkLight,
    surface = ParchmentBgLight,
    onSurface = EspressoInkLight,
    surfaceVariant = ParchmentSurfaceLight,
    onSurfaceVariant = MutedInkLight,
    surfaceContainerLowest = Color(0xFFFFFDF9),
    surfaceContainerLow = ParchmentSurfaceLowLight,
    surfaceContainer = ParchmentSurfaceLight,
    surfaceContainerHigh = ParchmentSurfaceHighLight,
    surfaceContainerHighest = ParchmentSurfaceHighestLight,
    outline = WarmOutlineLight,
    outlineVariant = SoftDividerLight,
    error = ErrorLight,
    onError = Color.White
)

private val SabdaDarkColorScheme = darkColorScheme(
    primary = SagePrimaryDark,
    onPrimary = OnSagePrimaryDark,
    primaryContainer = ForestContainerDark,
    onPrimaryContainer = OnForestContainerDark,
    secondary = CandleGoldDark,
    onSecondary = OnCandleGoldDark,
    secondaryContainer = GoldContainerDark,
    onSecondaryContainer = OnGoldContainerDark,
    tertiary = SoftTerracottaDark,
    onTertiary = OnSoftTerracottaDark,
    tertiaryContainer = TerracottaContainerDark,
    onTertiaryContainer = OnTerracottaContainerDark,
    background = NightBgDark,
    onBackground = CreamInkDark,
    surface = NightBgDark,
    onSurface = CreamInkDark,
    surfaceVariant = NightSurfaceDark,
    onSurfaceVariant = MutedInkDark,
    surfaceContainerLowest = Color(0xFF0E1310),
    surfaceContainerLow = NightSurfaceLowDark,
    surfaceContainer = NightSurfaceDark,
    surfaceContainerHigh = NightSurfaceHighDark,
    surfaceContainerHighest = NightSurfaceHighestDark,
    outline = NightOutlineDark,
    outlineVariant = NightDividerDark,
    error = ErrorDark,
    onError = Color(0xFF420E0A)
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
    themeMode: ThemeMode = ThemeMode.SYSTEM,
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
