package com.example.signlanguageapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(

    primary = Navy,

    secondary = Teal,

    background = WhiteCustom,

    surface = Beige,

    onPrimary = WhiteCustom,

    onSecondary = WhiteCustom,

    onBackground = Navy,

    onSurface = Navy
)

@Composable
fun SignLanguageAppTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}