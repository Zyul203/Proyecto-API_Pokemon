package com.example.proyecto_api_pokemon.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Pk_Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),   // Campos de texto
    small = RoundedCornerShape(8.dp),        // TypeChip
    medium = RoundedCornerShape(12.dp),      // Tarjetas
    large = RoundedCornerShape(16.dp),       // FAB
    extraLarge = CircleShape,                // Botones píldora y LevelBadge
)