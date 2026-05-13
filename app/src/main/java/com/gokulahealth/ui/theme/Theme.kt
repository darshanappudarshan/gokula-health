package com.gokulahealth.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val GokulaColorScheme = darkColorScheme(
    primary = IceBlue,
    onPrimary = Color.Black,
    primaryContainer = IceBlueDark,
    onPrimaryContainer = Color.White,
    secondary = HealthGreen,
    onSecondary = Color.Black,
    secondaryContainer = HealthGreenDark,
    onSecondaryContainer = Color.White,
    tertiary = AlertAmber,
    onTertiary = Color.Black,
    tertiaryContainer = AlertAmberDark,
    onTertiaryContainer = Color.White,
    error = DangerRed,
    onError = Color.White,
    errorContainer = DangerRedDark,
    onErrorContainer = Color.White,
    background = BackgroundDark,
    onBackground = TextPrimary,
    surface = SurfaceCard,
    onSurface = TextPrimary,
    surfaceVariant = GlassSurface,
    onSurfaceVariant = TextSecondary,
    outline = GlassBorder,
    outlineVariant = GlassBorder.copy(alpha = 0.08f)
)

@Composable
fun GokulaHealthTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = BackgroundDark.toArgb()
            window.navigationBarColor = BackgroundDark.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = GokulaColorScheme,
        typography = GokulaTypography,
        content = content
    )
}
