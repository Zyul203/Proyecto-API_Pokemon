package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.ui.graphics.Color

data class PokemonTypeColor(val label: String, val color: Color)

fun getPokemonTypeColor(apiType: String): PokemonTypeColor = when (apiType.lowercase().trim())
{
    "fire" -> PokemonTypeColor("Fuego", Color(0xFFF08030))
    "grass" -> PokemonTypeColor("Planta", Color(0xFF78C850))
    "poison" -> PokemonTypeColor("Veneno", Color(0xFFA040A0))
    "psychic" -> PokemonTypeColor("Psiquico", Color(0xFFF85888))
    "fighting" -> PokemonTypeColor("Lucha", Color(0xFFC03028))
    "flying" -> PokemonTypeColor("Volador", Color(0xFFA890F0))

    "water" -> PokemonTypeColor("Agua", Color(0xFF6890F0))
    "electric" -> PokemonTypeColor("Electrico", Color(0xFFF8D030))
    "normal" -> PokemonTypeColor("Normal", Color(0xFFA8A878))
    "ice" -> PokemonTypeColor("Hielo", Color(0xFF98D8D8))
    "ground" -> PokemonTypeColor("Tierra", Color(0xFFE0C068))
    "bug" -> PokemonTypeColor("Bicho", Color(0xFFA8B820))

    "rock" -> PokemonTypeColor("Roca", Color(0xFFB8A038))
    "dragon" -> PokemonTypeColor("Dragon", Color(0xFF7038F8))
    "steel" -> PokemonTypeColor("Acero", Color(0xFFB8B8D0))
    "ghost" -> PokemonTypeColor("Fantasma", Color(0xFF705898))
    "dark" -> PokemonTypeColor("Siniestro", Color(0xFF705848))
    "fairy" -> PokemonTypeColor("Hada", Color(0xFFEE99AC))

    else -> PokemonTypeColor(apiType, Color(0xFFFFFFFF))
}
