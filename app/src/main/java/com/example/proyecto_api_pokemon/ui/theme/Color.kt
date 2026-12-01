package com.example.proyecto_api_pokemon.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val pkRedLight_primary = Color(0xFFC62828)
val pkRedLight_primaryContainer = Color(0xFFFFDAD5)
val pkRedLight_onPrimaryContainer = Color(0xFF410001)
val pkBlueLight_secondary = Color(0xFF1E3A8A)
val pkBlueLight_secondaryContainer = Color(0xFFDCE1FF)
val pkBlueLight_onSecondaryContainer = Color(0xFF001550)
val pkAmberLight_tertiaryContainer = Color(0xFFFFE08A)
val pkAmberLight_onTertiaryContainer = Color(0xFF261A00)
val pkLight_surface = Color(0xFFFFF8F7)
val pkLight_surfaceContainerLow = Color(0xFFFCF1EF)
val pkLight_surfaceContainer = Color(0xFFF7EBE9)
val pkLight_outline = Color(0xFF857371)
val pkLight_outlineVariant = Color(0xFFD8C2BF)
val pkLight_error = Color(0xFFB3261E)
val pkLight_errorContainer = Color(0xFFF9DEDC)

val LightColorScheme = lightColorScheme(
    primary = pkRedLight_primary,
    onPrimary = Color.White,
    primaryContainer = pkRedLight_primaryContainer,
    onPrimaryContainer = pkRedLight_onPrimaryContainer,
    secondary = pkBlueLight_secondary,
    onSecondary = Color.White,
    secondaryContainer = pkBlueLight_secondaryContainer,
    onSecondaryContainer = pkBlueLight_onSecondaryContainer,
    tertiaryContainer = pkAmberLight_tertiaryContainer,
    onTertiaryContainer = pkAmberLight_onTertiaryContainer,
    background = pkLight_surface,
    surface = pkLight_surface,
    surfaceContainerLow = pkLight_surfaceContainerLow,
    surfaceContainer = pkLight_surfaceContainer,
    outline = pkLight_outline,
    outlineVariant = pkLight_outlineVariant,
    error = pkLight_error,
    errorContainer = pkLight_errorContainer
)

//DARK THEME

val pkRedDark_primary = Color(0xFFFFB4AB)
val pkRedDark_onPrimary = Color(0xFF690005)
val pkRedDark_primaryContainer = Color(0xFF93000A)
val pkRedDark_onPrimaryContainer = Color(0xFFFFDAD5)
val pkBlueDark_secondary = Color(0xFFB7C4FF)
val pkBlueDark_onSecondary = Color(0xFF00227A)
val pkBlueDark_secondaryContainer = Color(0xFF1E3A8A)
val pkBlueDark_onSecondaryContainer = Color(0xFFDCE1FF)
val pkAmberDark_tertiaryContainer = Color(0xFF5B4300)
val pkAmberDark_onTertiaryContainer = Color(0xFFFFE08A)
val pkDark_surface = Color(0xFF1A1110)
val pkDark_surfaceContainerLow = Color(0xFF231918)
val pkDark_surfaceContainer = Color(0xFF271D1C)
val pkDark_outline = Color(0xFFA08C8A)
val pkDark_outlineVariant = Color(0xFF534341)
val pkDark_error = Color(0xFFF2B8B5)
val pkDark_errorContainer = Color(0xFF8C1D18)

val DarkColorScheme = darkColorScheme(
    primary = pkRedDark_primary,
    onPrimary = pkRedDark_onPrimary,
    primaryContainer = pkRedDark_primaryContainer,
    onPrimaryContainer = pkRedDark_onPrimaryContainer,
    secondary = pkBlueDark_secondary,
    onSecondary = pkBlueDark_onSecondary,
    secondaryContainer = pkBlueDark_secondaryContainer,
    onSecondaryContainer = pkBlueDark_onSecondaryContainer,
    tertiaryContainer = pkAmberDark_tertiaryContainer,
    onTertiaryContainer = pkAmberDark_onTertiaryContainer,
    background = pkDark_surface,
    surface = pkDark_surface,
    surfaceContainerLow = pkDark_surfaceContainerLow,
    surfaceContainer = pkDark_surfaceContainer,
    outline = pkDark_outline,
    outlineVariant = pkDark_outlineVariant,
    error = pkDark_error,
    errorContainer = pkDark_errorContainer
)
