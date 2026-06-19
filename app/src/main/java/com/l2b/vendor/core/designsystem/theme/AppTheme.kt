package com.l2b.vendor.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf

private val L2BLightColorScheme = lightColorScheme(
    primary = L2BColors.Primary1,
    onPrimary = L2BColors.Black,
    primaryContainer = L2BColors.Primary5,
    onPrimaryContainer = L2BColors.Neutral1,
    secondary = L2BColors.Auxiliary2,
    onSecondary = L2BColors.White,
    secondaryContainer = L2BColors.Auxiliary5,
    onSecondaryContainer = L2BColors.Auxiliary1,
    tertiary = L2BColors.Auxiliary3,
    onTertiary = L2BColors.White,
    tertiaryContainer = L2BColors.Auxiliary4,
    onTertiaryContainer = L2BColors.Auxiliary1,
    background = L2BColors.White,
    onBackground = L2BColors.Neutral1,
    surface = L2BColors.Neutral8,
    onSurface = L2BColors.Neutral1,
    surfaceVariant = L2BColors.Neutral7,
    onSurfaceVariant = L2BColors.Neutral2,
    outline = L2BColors.Neutral4,
    outlineVariant = L2BColors.Neutral5,
    error = L2BColors.Danger1,
    onError = L2BColors.White,
    errorContainer = L2BColors.Danger4,
    onErrorContainer = L2BColors.Danger1,
    inverseSurface = L2BColors.Neutral1,
    inverseOnSurface = L2BColors.Neutral8,
    inversePrimary = L2BColors.Primary3,
)

val LocalL2BSemantic = staticCompositionLocalOf { L2BSemantic }

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalL2BSemantic provides L2BSemantic,
        LocalL2BExtendedTypography provides L2BExtendedTypographyDefault,
    ) {
        MaterialTheme(
            colorScheme = L2BLightColorScheme,
            typography = l2bMaterialTypography(L2BExtendedTypographyDefault),
            shapes = L2BMaterialShapes,
            content = content,
        )
    }
}

object L2BTheme {
    val colors @Composable get() = MaterialTheme.colorScheme
    val semantic @Composable get() = LocalL2BSemantic.current
    val typography @Composable get() = LocalL2BExtendedTypography.current
}
