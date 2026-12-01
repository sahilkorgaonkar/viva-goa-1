package com.example.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// Core Brand Palette
val TerracottaPrimary = Color(0xFF8B4513)
val TerracottaDark = Color(0xFF632F0B)
val TerracottaContainer = Color(0xFFF3DDD0)
val OnTerracottaContainer = Color(0xFF3E1C04)

val SandBackground = Color(0xFFF5EFE6)
val WarmSandSurfaceVariant = Color(0xFFECE2D4)
val SandBorder = Color(0xFFDDD0BE)
val PureWhite = Color(0xFFFFFFFF)

// Secondary & Accents
val CoastalTeal = Color(0xFF2A9D8F)
val CoastalTealContainer = Color(0xFFD2F0EC)
val OnCoastalTealContainer = Color(0xFF0A3D37)

val MarigoldAccent = Color(0xFFE9A23B)
val MarigoldContainer = Color(0xFFFCE9C8)
val OnMarigoldContainer = Color(0xFF472B00)

// Ink & Neutrals
val EspressoInk = Color(0xFF2B1D14)
val WarmStone = Color(0xFF6F5C50)
val MutedSandInk = Color(0xFF968275)

// Semantic Status
val TerracottaError = Color(0xFFB83B2E)
val TerracottaErrorContainer = Color(0xFFFBE2DF)
val SoftShadowColor = Color(0x1F4E2912)
val ShimmerBase = Color(0xFFE8DDD0)
val ShimmerHighlight = Color(0xFFF7F2EB)

// Dark Sunset Palette (Splash & Hero overlays)
val SunsetDeep = Color(0xFF28120A)
val SunsetMid = Color(0xFF5A2310)
val SunsetWarm = Color(0xFF8B4513)
val SunsetGlow = Color(0xFFD47B35)

@Immutable
data class VivaGoaExtendedColors(
  val teal: Color = CoastalTeal,
  val tealContainer: Color = CoastalTealContainer,
  val onTealContainer: Color = OnCoastalTealContainer,
  val marigold: Color = MarigoldAccent,
  val marigoldContainer: Color = MarigoldContainer,
  val onMarigoldContainer: Color = OnMarigoldContainer,
  val cardSurface: Color = PureWhite,
  val subtleBorder: Color = SandBorder,
  val mutedText: Color = WarmStone,
  val softShadow: Color = SoftShadowColor,
  val shimmerBase: Color = ShimmerBase,
  val shimmerHighlight: Color = ShimmerHighlight,
  val sunsetDeep: Color = SunsetDeep,
  val sunsetMid: Color = SunsetMid,
  val sunsetWarm: Color = SunsetWarm,
  val sunsetGlow: Color = SunsetGlow,
)

val LocalVivaGoaColors = staticCompositionLocalOf { VivaGoaExtendedColors() }
