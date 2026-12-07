package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_api_pokemon.data.remote.dto.PokemonDto
import com.example.proyecto_api_pokemon.data.remote.dto.TrainerDto
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme

@Composable
fun CardPokemon(pokemon: PokemonDto, onClick: () -> Unit, modifier: Modifier = Modifier)
{
    val primerTipoColor = getPokemonTypeColor(pokemon.tipos.firstOrNull().orEmpty()).color

    ElevatedCard(onClick = onClick, shape = RoundedCornerShape(12.dp), modifier = modifier.fillMaxWidth())
    {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Surface(
                modifier = Modifier.size(72.dp),
                shape = RoundedCornerShape(12.dp),
                color = primerTipoColor.copy(alpha = 0.20f),
            ) {
                PokemonSprite(
                    spriteUrl = pokemon.spriteUrl,
                    contentDescription = pokemon.nombre,
                    modifier = Modifier.fillMaxSize().padding(6.dp),
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = pokemon.nombre,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f, fill = false),
                    )
                    Spacer(Modifier.width(8.dp))
                    LevelBadge(level = pokemon.nivel)
                }

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    pokemon.tipos.forEach { tipo -> TypeChip(apiType = tipo) }
                }

                LinearProgressIndicator(
                    progress = { (pokemon.nivel.coerceIn(1, 100)) / 100f },
                    modifier = Modifier.fillMaxWidth().height(4.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.primaryContainer,
                )
            }
        }
    }
}

@Composable
fun CardTrainer(entrenador : TrainerDto, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val equipo = entrenador.pokemon.orEmpty()
    val totalPokemon = entrenador.pokemonCount ?: equipo.size

    OutlinedCard(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.fillMaxWidth()
    )
    {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            TrainerAvatar(nombre = entrenador.name, tamano = 44.dp)

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp))
            {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                )
                {
                    Text(
                        text = entrenador.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = "${entrenador.region} · $totalPokemon Pokémon",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )

                if (totalPokemon == 0 && equipo.isEmpty()) {
                    Text(
                        text = "Aún sin Pokémon",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                } else if (equipo.isNotEmpty())
                {
                    Spacer(Modifier.height(2.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp))
                    {
                        equipo.take(6).forEach { poke ->
                            val tinte = getPokemonTypeColor(poke.tipos.firstOrNull().orEmpty()).color
                            Surface(modifier = Modifier.size(26.dp), shape = CircleShape, color = tinte.copy(alpha = 0.40f))
                            {
                                PokemonSprite(
                                    spriteUrl = poke.spriteUrl,
                                    contentDescription = poke.nombre,
                                    modifier = Modifier.fillMaxSize().padding(2.5.dp)
                                )
                            }
                        }
                    }
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Ver entrenador",
                tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

// PREVIEWS ----------------------------------------------------------------------------------------

@Preview(name = "1. CardPokemon", showBackground = true)
@Composable
private fun PreviewCardPokemon()
{
    PokemonTheme {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp))
        {
            CardPokemon(
                pokemon = PokemonDto(id = 1, userId = 1,
                    nombre = "Bulbasaur",
                    tipo = "grass,poison",
                    nivel = 53,
                    spriteUrl = null),
                onClick = {},
            )
        }
    }
}

@Preview(name = "2. CardTrainer", showBackground = true)
@Composable
private fun PreviewCardTrainer()
{
    val muestraEquipo = listOf(
        PokemonDto(1, 1, "Pikachu", "electric", 25, null),
        PokemonDto(2, 1, "Charizard", "fire,flying", 36, null),
        PokemonDto(3, 1, "Bulbasaur", "grass,poison", 18, null),
        PokemonDto(4, 1, "Squirtle", "water", 14, null),
        PokemonDto(5, 1, "Gengar", "ghost,poison", 30, null),
        PokemonDto(6, 1, "Snorlax", "normal", 40, null),
    )

    PokemonTheme {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp))
        {
            CardTrainer(
                entrenador = TrainerDto(
                    id = 1,
                    name = "Ash Ketchup",
                    email = "ash@gmail.com",
                    region = "Kanto",
                    pokemonCount = 6,
                    pokemon = muestraEquipo,
                ), onClick = {}
            )
            CardTrainer(
                entrenador = TrainerDto(
                    id = 2,
                    name = "Brock",
                    email = "brock@gmail.com",
                    region = "Johto",
                    pokemonCount = 0,
                    pokemon = emptyList(),
                ), onClick = {}
            )
        }
    }
}