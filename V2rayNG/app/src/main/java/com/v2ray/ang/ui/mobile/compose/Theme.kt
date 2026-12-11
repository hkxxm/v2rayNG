package com.v2ray.ang.ui.mobile.compose

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.v2ray.ang.AppConfig
import com.v2ray.ang.handler.AppNotificationManager
import com.v2ray.ang.handler.MmkvManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// Black-gold （黑金） palette for 可乐加速. Dark is the default theme.
private val LightColor = lightColorScheme(
    primary = Color(0xFF8A6D1F), // Deep Gold
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFF6E27A), // Champagne Gold
    onPrimaryContainer = Color(0xFF241A00),
    secondary = Color(0xFFD4AF37), // Gold
    onSecondary = Color(0xFF241A00),
    secondaryContainer = Color(0xFFFFF3C4),
    onSecondaryContainer = Color(0xFF241A00),
    tertiary = Color(0xFF009966),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFA0F2D0),
    onTertiaryContainer = Color(0xFF00201A),
    error = Color(0xFFBA1A1A),
    errorContainer = Color(0xFFFFDAD6),
    onError = Color(0xFFFFFFFF),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFFFFBF0),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFFFFBF0),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFEDE3C8),
    onSurfaceVariant = Color(0xFF4A4230),
    outline = Color(0xFF8A7D5A),
    outlineVariant = Color(0xFFD8CBA6),
    inverseSurface = Color(0xFF141310),
    inverseOnSurface = Color(0xFFF6E27A),
    inversePrimary = Color(0xFFD4AF37),
    scrim = Color(0xFF000000),
    surfaceTint = Color(0xFFD4AF37),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFBF5E2),
    surfaceContainer = Color(0xFFF7EFD2),
    surfaceContainerHigh = Color(0xFFF1E5BE),
    surfaceContainerHighest = Color(0xFFEAD9A8),
)

private val DarkColor = darkColorScheme(
    primary = Color(0xFFD4AF37), // Champagne Gold
    onPrimary = Color(0xFF1A1400), // Near Black
    primaryContainer = Color(0xFF4A3A08), // Dark Gold
    onPrimaryContainer = Color(0xFFF6E27A), // Light Gold
    secondary = Color(0xFFF6E27A), // Light Gold
    onSecondary = Color(0xFF241A00),
    secondaryContainer = Color(0xFF3A2E0A),
    onSecondaryContainer = Color(0xFFFFF3C4),
    tertiary = Color(0xFF83D6B5),
    onTertiary = Color(0xFF00382E),
    tertiaryContainer = Color(0xFF005143),
    onTertiaryContainer = Color(0xFFA0F2D0),
    error = Color(0xFFFFB4AB),
    errorContainer = Color(0xFF93000A),
    onError = Color(0xFF690005),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF0A0A0A), // Near Black
    onBackground = Color(0xFFF3EAD0), // Warm White
    surface = Color(0xFF141310), // Warm Black
    onSurface = Color(0xFFF3EAD0),
    surfaceVariant = Color(0xFF2A2519),
    onSurfaceVariant = Color(0xFFD8CBA6),
    outline = Color(0xFF8A7D5A),
    outlineVariant = Color(0xFF3A3320),
    inverseSurface = Color(0xFFF6E27A),
    inverseOnSurface = Color(0xFF141310),
    inversePrimary = Color(0xFF8A6D1F),
    scrim = Color(0xFF000000),
    surfaceTint = Color(0xFFD4AF37),
    surfaceContainerLowest = Color(0xFF050505),
    surfaceContainerLow = Color(0xFF100E0A),
    surfaceContainer = Color(0xFF171410),
    surfaceContainerHigh = Color(0xFF201B12),
    surfaceContainerHighest = Color(0xFF2A2314),
)

// Semantic Colors
val colorPing = Color(0xFF009966) // Green
val colorPingRed = Color(0xFFFF0099) // Pink Red
val colorConfigType = Color(0xFFD4AF37) // Gold
val colorFabActive = Color(0xFFD4AF37) // Gold
val colorFabInactiveLight = Color(0xFF9C9C9C) // Gray
val colorFabInactiveDark = Color(0xFF646464) // Dark Gray
val dividerColorLight = Color(0xFFE0E0E0) // Light Gray
val dividerColorDark = Color(0xFF424242) // Dark Gray

object ThemeManager {
    private val _themeMode = MutableStateFlow(
        MmkvManager.decodeSettingsString(AppConfig.PREF_UI_MODE_NIGHT, "2") ?: "2"
    )
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _dynamicColorEnabled = MutableStateFlow(
        MmkvManager.decodeSettingsBool(AppConfig.PREF_DYNAMIC_COLOR, false)
    )
    val dynamicColorEnabled: StateFlow<Boolean> = _dynamicColorEnabled.asStateFlow()

    fun setThemeMode(mode: String) {
        MmkvManager.encodeSettings(AppConfig.PREF_UI_MODE_NIGHT, mode)
        _themeMode.value = mode
    }

    fun setDynamicColorEnabled(enabled: Boolean) {
        MmkvManager.encodeSettings(AppConfig.PREF_DYNAMIC_COLOR, enabled)
        _dynamicColorEnabled.value = enabled
    }

    fun refresh() {
        _themeMode.value =
            MmkvManager.decodeSettingsString(AppConfig.PREF_UI_MODE_NIGHT, "2") ?: "2"
        _dynamicColorEnabled.value =
            MmkvManager.decodeSettingsBool(AppConfig.PREF_DYNAMIC_COLOR, false)
    }
}

@Composable
fun resolveDarkTheme(): Boolean {
    val mode by ThemeManager.themeMode.collectAsState()
    return when (mode) {
        "1" -> false
        "2" -> true
        else -> isSystemInDarkTheme()
    }
}

val LocalDarkTheme = compositionLocalOf { false }

@Composable
fun AppTheme(
    darkTheme: Boolean = resolveDarkTheme(),
    content: @Composable () -> Unit
) {
    val dynamicColor by ThemeManager.dynamicColorEnabled.collectAsState()
    val context = LocalContext.current
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColor
        else -> LightColor
    }
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val activity = view.context as? Activity ?: return@SideEffect
            val window = activity.window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalDarkTheme provides darkTheme,
        LocalAppNotification provides AppNotificationManager
    ) {
        MaterialTheme(
            colorScheme = colorScheme
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AppNotificationBridge()
                content()
            }
        }
    }
}
