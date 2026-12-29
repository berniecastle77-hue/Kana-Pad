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

private val LightColorScheme = lightColorScheme(
    primary = VermilionPrimary,
    onPrimary = Color.White,
    primaryContainer = VermilionContainer,
    onPrimaryContainer = OnVermilionContainer,
    secondary = AizomeSecondary,
    onSecondary = Color.White,
    secondaryContainer = AizomeContainer,
    onSecondaryContainer = OnAizomeContainer,
    tertiary = MatchaTertiary,
    onTertiary = Color.White,
    tertiaryContainer = MatchaContainer,
    onTertiaryContainer = OnMatchaContainer,
    background = WashiBackground,
    onBackground = SumiInk,
    surface = WashiSurface,
    onSurface = SumiInk,
    surfaceVariant = WashiSurfaceVariant,
    onSurfaceVariant = StoneMuted,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = WashiSurface,
    surfaceContainer = WashiSurfaceVariant,
    surfaceContainerHigh = WashiSurfaceHigh,
    surfaceContainerHighest = Color(0xFFE3DACB),
    outline = WashiOutline,
    outlineVariant = WashiOutlineVariant,
    error = Color(0xFFB3261E),
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = VermilionDarkPrimary,
    onPrimary = Color(0xFF3E0B05),
    primaryContainer = VermilionDarkContainer,
    onPrimaryContainer = OnVermilionDarkContainer,
    secondary = AizomeDarkSecondary,
    onSecondary = Color(0xFF0A213A),
    secondaryContainer = AizomeDarkContainer,
    onSecondaryContainer = OnAizomeDarkContainer,
    tertiary = MatchaDarkTertiary,
    onTertiary = Color(0xFF0A2A15),
    tertiaryContainer = MatchaDarkContainer,
    onTertiaryContainer = OnMatchaDarkContainer,
    background = InkstoneBackground,
    onBackground = ParchmentInk,
    surface = InkstoneSurface,
    onSurface = ParchmentInk,
    surfaceVariant = InkstoneSurfaceVariant,
    onSurfaceVariant = ParchmentMuted,
    surfaceContainerLowest = Color(0xFF0E0D0B),
    surfaceContainerLow = InkstoneSurface,
    surfaceContainer = InkstoneSurfaceVariant,
    surfaceContainerHigh = InkstoneSurfaceHigh,
    surfaceContainerHighest = Color(0xFF3D3831),
    outline = InkstoneOutline,
    outlineVariant = InkstoneOutlineVariant,
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410)
)

val KanaPadShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KanaPadTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KanaPadTypography,
        shapes = KanaPadShapes,
        content = content
    )
}
