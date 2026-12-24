
package com.encore.nvql4prep.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = EncoreGold,
    onPrimary = EncoreCharcoal,

    secondary = EncoreEmerald,
    onSecondary = EncoreWhite,

    tertiary = EncorePurple,
    onTertiary = EncoreWhite,

    background = EncoreWhite,
    onBackground = EncoreCharcoal,

    surface = EncoreWhite,
    onSurface = EncoreCharcoal,

    surfaceVariant = EncoreIvory,
    onSurfaceVariant = EncoreCharcoal,

    error = IncorrectRed,
    onError = EncoreWhite
)

private val DarkColorScheme = darkColorScheme(
    primary = EncoreGoldLight,
    onPrimary = EncoreCharcoal,

    secondary = EncoreEmerald,
    onSecondary = EncoreWhite,

    tertiary = EncorePurple,
    onTertiary = EncoreWhite,

    background = EncoreCharcoal,
    onBackground = EncoreWhite,

    surface = EncoreCharcoal,
    onSurface = EncoreWhite,

    surfaceVariant = Color(0xFF30302E),
    onSurfaceVariant = EncoreWhite,

    error = IncorrectRed,
    onError = EncoreWhite
)

@Composable
fun NVQL4PrepTheme(
    darkTheme: Boolean = false,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
