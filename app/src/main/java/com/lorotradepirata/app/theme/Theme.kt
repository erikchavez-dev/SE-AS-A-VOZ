package com.lorotradepirata.app.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val BluePrimary = Color(0xFF1A3FBF)
val BlueDark = Color(0xFF0D2A8A)
val GreenAccent = Color(0xFF4DFFA0)
val GreenLight = Color(0xFF6EE7B7)
val GreenMint = Color(0xFF8CF5C8)
val BackgroundLight = Color(0xFFF0F4FF)
val CardWhite = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF0D1B4B)
val TextSecondary = Color(0xFF6B7280)
val TextGreen = Color(0xFF059669)

private val LightColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = Color.White,
    secondary = GreenAccent,
    onSecondary = TextPrimary,
    background = BackgroundLight,
    surface = CardWhite,
    onBackground = TextPrimary,
    onSurface = TextPrimary,
)

@Composable
fun LoroTradePirataTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
