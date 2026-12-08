package com.example.proyecto_api_pokemon.ui.screens.pokemon.Componentes

import androidx.compose.ui.graphics.Color

fun colorDelTipo(tipo: String): Color {
    return when (tipo.lowercase()) {
        "fuego", "fire" -> Color(0xFFF08030)
        "agua", "water" -> Color(0xFF6890F0)
        "planta", "grass" -> Color(0xFF78C850)
        "eléctrico", "electrico", "electric" -> Color(0xFFF8D030)
        "veneno", "poison" -> Color(0xFFA040A0)
        "normal" -> Color(0xFFA8A878)
        "psíquico", "psiquico", "psychic" -> Color(0xFFF85888)
        "hielo", "ice" -> Color(0xFF98D8D8)
        "lucha", "fighting" -> Color(0xFFC03028)
        "tierra", "ground" -> Color(0xFFE0C068)
        "volador", "flying" -> Color(0xFFA890F0)
        "bicho", "bug" -> Color(0xFFA8B820)
        "roca", "rock" -> Color(0xFFB8A038)
        "fantasma", "ghost" -> Color(0xFF705898)
        "dragón", "dragon" -> Color(0xFF7038F8)
        "siniestro", "dark" -> Color(0xFF705848)
        "acero", "steel" -> Color(0xFFB8B8D0)
        "hada", "fairy" -> Color(0xFFEE99AC)
        else -> Color(0xFF9E9E9E)
    }
}