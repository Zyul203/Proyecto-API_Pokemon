package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.Placeholder
import com.example.proyecto_api_pokemon.R

val POKEMON_REGION = listOf("Kanto", "Johto", "Hoenn", "Sinnoh", "Unova", "Kalos", "Alola", "Galar")

@Composable
fun PokeballGraphic(modifier: Modifier = Modifier, isPlaceholder: Boolean = false)
{
    val pokeballDrawable =
        if (isPlaceholder) { R.drawable.ic_pokeball_bw }
        else { R.drawable.ic_pokeball_color }

    Image(painter = painterResource(id = pokeballDrawable),
        contentDescription = if (isPlaceholder) "Image without Pokemon" else "Pokeball", contentScale = ContentScale.Fit,
        modifier = modifier)
}