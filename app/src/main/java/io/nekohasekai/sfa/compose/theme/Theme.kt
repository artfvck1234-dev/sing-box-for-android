package io.nekohasekai.sfa.compose.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import io.nekohasekai.sfa.database.Settings

private val DarkColorScheme =
    darkColorScheme(
        primary = SingBoxPrimary,
        onPrimary = Color(0xFF071326),
        secondary = SingBoxPrimaryLight,
        tertiary = Color(0xFF55D6B0),
        background = Color(0xFF080E19),
        onBackground = Color(0xFFEAF1FC),
        surface = Color(0xFF101A2A),
        onSurface = Color(0xFFEAF1FC),
        surfaceVariant = Color(0xFF1A2940),
        onSurfaceVariant = Color(0xFFB5C4D9),
    )

private val LightColorScheme =
    lightColorScheme(
        primary = SingBoxPrimaryDark,
        secondary = SingBoxPrimary,
        tertiary = Color(0xFF168A70),
        background = Color(0xFFF4F7FC),
        onBackground = Color(0xFF101B2D),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF101B2D),
        surfaceVariant = Color(0xFFE8EEF8),
        onSurfaceVariant = Color(0xFF52627A),
    )

@Immutable
data class StatusColors(
    val good: Color,
    val medium: Color,
    val bad: Color,
    val info: Color,
)

private val DarkStatusColors =
    StatusColors(
        good = Color(0xFF65D6AE),
        medium = Color(0xFFF2C36B),
        bad = Color(0xFFFF8B83),
        info = Color(0xFF83B8FF),
    )

private val LightStatusColors =
    StatusColors(
        good = Color(0xFF238568),
        medium = Color(0xFFA8742F),
        bad = Color(0xFFC25E5E),
        info = Color(0xFF2868D8),
    )

val LocalStatusColors = staticCompositionLocalOf { LightStatusColors }

@Composable
fun Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Keep LikiVpn's own palette consistent across Android versions.
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val accent = when (Settings.appThemeMode) {
        "blue" -> Color(0xFF5794FF)
        "emerald" -> Color(0xFF45C6A0)
        "rose" -> Color(0xFFFF7195)
        else -> Color(0xFF9A82FF)
    }
    val colorScheme = (if (darkTheme) DarkColorScheme else LightColorScheme).copy(
        primary = accent,
        secondary = accent.copy(alpha = 0.82f),
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
        }
    }

    CompositionLocalProvider(LocalStatusColors provides if (darkTheme) DarkStatusColors else LightStatusColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content,
        )
    }
}
