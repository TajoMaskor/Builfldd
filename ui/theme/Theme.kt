package com.astra.chat.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val AstraDarkScheme = darkColorScheme(
    primary = AstraCyan,
    onPrimary = AstraBg,
    primaryContainer = AstraSurfaceHi,
    onPrimaryContainer = TextPrimary,
    secondary = AstraViolet,
    onSecondary = AstraBg,
    tertiary = AstraPink,
    background = AstraBg,
    onBackground = TextPrimary,
    surface = AstraSurface,
    onSurface = TextPrimary,
    surfaceVariant = AstraSurfaceHi,
    onSurfaceVariant = TextSecondary,
    outline = AstraStrokeStrong,
    outlineVariant = AstraStroke,
    error = Color_Error
)

private val Color_Error = androidx.compose.ui.graphics.Color(0xFFFF6B6B)

@Composable
fun AstraChatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.setDecorFitsSystemWindows(window, false)
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = AstraDarkScheme,
        typography = AstraTypography,
        content = content
    )
}
