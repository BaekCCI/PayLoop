package com.hunnit.payloop.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val LightColorScheme =
    lightColorScheme(
        primary = Primary,
        onPrimary = OnPrimary,
        surfaceTint = Primary,
        background = Surface,
        onBackground = OnSurface,
        surface = Surface,
        onSurface = OnSurface,
        surfaceVariant = SurfaceContainerHighest,
        onSurfaceVariant = OnSurfaceVariant,
        surfaceContainerLowest = SurfaceContainerLow,
        surfaceContainerLow = SurfaceContainerLow,
        surfaceContainer = SurfaceContainerLow,
        surfaceContainerHigh = SurfaceContainerLow,
        surfaceContainerHighest = SurfaceContainerHighest,
        surfaceBright = SurfaceContainerLow,
        surfaceDim = Surface,
        outline = Outline,
        outlineVariant = OutlineVariant,
        inverseSurface = InverseSurface,
        inverseOnSurface = InverseOnSurface,
        error = Expense,
        onError = OnPrimary,
        errorContainer = ExpenseContainer,
        onErrorContainer = Expense,
        scrim = Scrim,
    )

private val DarkColorScheme =
    darkColorScheme(
        primary = Primary,
        onPrimary = OnPrimary,
    )

@Composable
fun PayLoopTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalPayLoopExtendedColors provides DefaultExtendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = PayLoopShapes,
            content = content,
        )
    }
}

object PayLoopTheme {
    val extendedColors: PayLoopExtendedColors
        @Composable
        get() = LocalPayLoopExtendedColors.current
}
