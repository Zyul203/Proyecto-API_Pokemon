package com.example.proyecto_api_pokemon.ui.screens.trainers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.data.remote.dto.TrainerDto
import com.example.proyecto_api_pokemon.ui.components.EmptyView
import com.example.proyecto_api_pokemon.ui.components.ErrorView
import com.example.proyecto_api_pokemon.ui.components.LevelBadge
import com.example.proyecto_api_pokemon.ui.components.LoadingView
import com.example.proyecto_api_pokemon.ui.components.PokemonSprite
import com.example.proyecto_api_pokemon.ui.components.TrainerAvatar
import com.example.proyecto_api_pokemon.ui.components.getPokemonTypeColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainerDetailScreen(
    id: Int,
    onBack: () -> Unit = {},
    onPokemonClick: (Int) -> Unit = {},
    onEditProfile: () -> Unit = {},
    vm: TrainerDetailViewModel = viewModel(factory = TrainerDetailViewModel.factory(id))
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val isMe by vm.isMe.collectAsStateWithLifecycle()

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = (state as? UiState.Success)?.data?.name ?: "Entrenador",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (val s = state) {
                UiState.Loading -> LoadingView()

                is UiState.Error -> ErrorView(
                    mensaje = s.message,
                    onRetry = vm::load
                )

                is UiState.Success -> TrainerContent(
                    trainer = s.data,
                    isMe = isMe,
                    onPokemonClick = onPokemonClick,
                    onEditProfile = onEditProfile
                )
            }
        }
    }
}

@Composable
private fun TrainerContent(
    trainer: TrainerDto,
    isMe: Boolean,
    onPokemonClick: (Int) -> Unit,
    onEditProfile: () -> Unit
) {
    val equipo = trainer.pokemon.orEmpty()
    val desde = trainer.createdAt?.takeIf { it.length >= 7 }
        ?.let { "${it.substring(5, 7)}/${it.substring(0, 4)}" }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Cabecera completa (ocupa las 2 columnas)
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TrainerAvatar(nombre = trainer.name, tamano = 88.dp)

                Text(
                    text = trainer.name,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                AssistChip(
                    onClick = {},
                    label = { Text(trainer.region) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                )

                // Tarjeta de estadísticas
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${equipo.size}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Pokémon",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        VerticalDivider(modifier = Modifier.height(32.dp))

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = desde ?: "-",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Entrenador desde",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // Cuadrícula de Pokémon
        if (equipo.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                EmptyView(mensaje = "Este entrenador aún no tiene Pokémon")
            }
        } else {
            items(equipo, key = { it.id }) { poke ->
                val colorTipo = getPokemonTypeColor(poke.tipos.firstOrNull().orEmpty()).color

                ElevatedCard(
                    onClick = { onPokemonClick(poke.id) },
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(96.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = colorTipo.copy(alpha = 0.22f)
                        ) {
                            PokemonSprite(
                                spriteUrl = poke.spriteUrl,
                                contentDescription = poke.nombre,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(8.dp)
                            )
                        }

                        Text(
                            text = poke.nombre,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        LevelBadge(level = poke.nivel)
                    }
                }
            }
        }
    }
}