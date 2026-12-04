package com.example.mycity.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(primary = Color(0xFF216B70), primaryContainer = Color(0xFFBCEBE8), onPrimaryContainer = Color(0xFF002020))
private val DarkColors = darkColorScheme(primary = Color(0xFF91D3D2), primaryContainer = Color(0xFF164E51), onPrimaryContainer = Color(0xFFBCEBE8))

@Composable
fun CityTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = if (darkTheme) DarkColors else LightColors, content = content)
}
