package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_api_pokemon.R
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme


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


@Composable
fun LevelBadge(level: Int, text1: String? = null, modifier: Modifier = Modifier)
{
    Surface(modifier = modifier, shape = CircleShape,
        color = MaterialTheme.colorScheme.onTertiaryContainer, contentColor = MaterialTheme.colorScheme.onTertiaryContainer)
    {
        Text(text = text1 ?: "Nv. $level",
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}


@Composable
fun PokemonSprite(spriteUrl: String?, contentDescription: String?, mpdifier: Modifier = Modifier)
{
    if (spriteUrl.isNullOrBlank())
    {
        Box(modifier.padding(6.dp))
    }
}





@Preview(name = "1. PokeballGraphic", showBackground = true)
@Composable
private fun PreviewPokeballGraphic()
{
    Row(modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        PokeballGraphic(modifier = Modifier.size(64.dp), isPlaceholder = false)
        PokeballGraphic(modifier = Modifier.size(64.dp), isPlaceholder = true)
    }
}

@Preview(name = "2. LevelBadge", showBackground = true)
@Composable
private fun PreviewLevelBadge()
{
    Row(modifier = Modifier.padding(16.dp))
    {
        LevelBadge(level = 1)
    }
}