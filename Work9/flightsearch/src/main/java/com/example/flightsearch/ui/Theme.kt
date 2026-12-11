package com.example.flightsearch.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun FlightTheme(content: @Composable () -> Unit) {
    val scheme = if (isSystemInDarkTheme()) darkColorScheme(primary = Color(0xFFA9C7FF))
        else lightColorScheme(primary = Color(0xFF315C9B))
    MaterialTheme(colorScheme = scheme, content = content)
}
