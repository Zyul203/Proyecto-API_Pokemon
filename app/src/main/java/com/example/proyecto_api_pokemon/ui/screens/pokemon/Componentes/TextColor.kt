package com.example.proyecto_api_pokemon.ui.screens.pokemon.Componentes

import androidx.compose.ui.graphics.Color

fun colorDelTexto(tipo: String): Color {
    val tiposClaros = listOf(
        "eléctrico",
        "hielo",
        "tierra",
        "acero",
        "hada",
        "planta",
        "fuego",
        "normal",
        "psiquico",
        "fantasma",
        "lucha",
        "veneno",
        "siniestro",
        "roca",
        "dragon",
        "bicho",
        "volador",
        "agua"
    )
    if (tipo.lowercase() in tiposClaros) {
        return Color.Black
    } else {
        return Color.White
    }
}