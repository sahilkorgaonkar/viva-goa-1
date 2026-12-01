package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

private val VivaGoaLightColorScheme =
  lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = PureWhite,
    primaryContainer = TerracottaContainer,
    onPrimaryContainer = OnTerracottaContainer,
    secondary = CoastalTeal,
    onSecondary = PureWhite,
    secondaryContainer = CoastalTealContainer,
    onSecondaryContainer = OnCoastalTealContainer,
    tertiary = MarigoldAccent,
    onTertiary = EspressoInk,
    tertiaryContainer = MarigoldContainer,
    onTertiaryContainer = OnMarigoldContainer,
    background = SandBackground,
    onBackground = EspressoInk,
    surface = PureWhite,
    onSurface = EspressoInk,
    surfaceVariant = WarmSandSurfaceVariant,
    onSurfaceVariant = WarmStone,
    surfaceContainerLowest = PureWhite,
    surfaceContainerLow = SandBackground,
    surfaceContainer = WarmSandSurfaceVariant,
    surfaceContainerHigh = SandBorder,
    outline = SandBorder,
    outlineVariant = MutedSandInk,
    error = TerracottaError,
    onError = PureWhite,
    errorContainer = TerracottaErrorContainer,
    onErrorContainer = EspressoInk,
  )

object VivaGoaTheme {
  val extendedColors: VivaGoaExtendedColors
    @Composable @ReadOnlyComposable get() = LocalVivaGoaColors.current
}

@Composable
fun VivaGoaTheme(content: @Composable () -> Unit) {
  val extendedColors = VivaGoaExtendedColors()
  CompositionLocalProvider(LocalVivaGoaColors provides extendedColors) {
    MaterialTheme(
      colorScheme = VivaGoaLightColorScheme,
      typography = VivaGoaTypography,
      shapes = VivaGoaShapes,
      content = content,
    )
  }
}
