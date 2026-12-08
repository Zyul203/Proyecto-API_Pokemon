package com.example.proyecto_api_pokemon.ui.screens.pokemon

import Screen_Miequipo.Componentes.TarjetaConSwipe
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


data class Pokemon(
    val id: Int,
    val name: String,
    val level: Int,
    val types: List<String>
)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiPokemonScreen(
    onPokemonClick: (Int) -> Unit = {},
    onCapturar: () -> Unit = {}
) {
    val scope = rememberCoroutineScope()

    val equipo = remember {
        mutableStateListOf(
            Pokemon(1, "Bulbasaur", 5, listOf("Planta", "Veneno")),
            Pokemon(25, "Pikachu", 12, listOf("Eléctrico")),
            Pokemon(999, "Fakemon", 1, listOf("dragon"))
        )
    }

    var tipoSeleccionado by remember { mutableStateOf<String?>(null) }
    var estaRefrescando by remember { mutableStateOf(false) }
    var pokemonALiberar by remember { mutableStateOf<Pokemon?>(null) }
    var pestanaActual by remember { mutableStateOf(0) }
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()
    val tiposDelEquipo = equipo.flatMap { it.types }.distinct()

    if (tipoSeleccionado != null && tipoSeleccionado !in tiposDelEquipo) {
        tipoSeleccionado = null
    }

    val listaFiltrada = if (tipoSeleccionado == null) {
        equipo
    } else {
        equipo.filter { tipoSeleccionado in it.types }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(modifier = Modifier.weight(1f)) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Mi equipo",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${equipo.size} Pokémon capturados",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    IconButton(onClick = {
                        scope.launch {
                            estaRefrescando = true
                            delay(1000)
                            estaRefrescando = false
                        }
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refrescar")
                    }
                }

                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = tipoSeleccionado == null,
                        onClick = { tipoSeleccionado = null },
                        label = { Text("Todos") }
                    )
                    for (tipo in tiposDelEquipo) {
                        FilterChip(
                            selected = tipoSeleccionado == tipo,
                            onClick = { tipoSeleccionado = tipo },
                            label = { Text(tipo) }
                        )
                    }
                }

                // Lista con pull to refresh
                PullToRefreshBox(
                    isRefreshing = estaRefrescando,
                    onRefresh = {
                        scope.launch {
                            estaRefrescando = true
                            delay(1000)
                            estaRefrescando = false
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    if (equipo.isEmpty()) {
                        // Si no hay pokemon mostramos un mensaje
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("Aún no has capturado ningún Pokémon")
                            Spacer(modifier = Modifier.height(16.dp))
                            Button(onClick = onCapturar) {
                                Text("Capturar mi primer Pokémon")
                            }
                        }
                    } else {
                        LazyColumn(
                            state = listState,
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(listaFiltrada, key = { it.id }) { pokemon ->
                                TarjetaConSwipe(
                                    pokemon = pokemon,
                                    onClick = { onPokemonClick(pokemon.id) },
                                    onSwipe = { pokemonALiberar = pokemon }
                                )
                            }
                        }
                    }
                }
            }

            ExtendedFloatingActionButton(
                onClick = onCapturar,
                expanded = listState.firstVisibleItemIndex == 0,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text("Capturar") },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp)
            )

            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }

        NavigationBar {
            NavigationBarItem(
                selected = pestanaActual == 0,
                onClick = { pestanaActual = 0 },
                icon = { Icon(Icons.Default.Home, contentDescription = "Mi equipo") },
                label = { Text("Mi equipo") }
            )
            NavigationBarItem(
                selected = pestanaActual == 1,
                onClick = { pestanaActual = 1 },
                icon = { Icon(Icons.Default.Star, contentDescription = "Entrenadores") },
                label = { Text("Entrenadores") }
            )
            NavigationBarItem(
                selected = pestanaActual == 2,
                onClick = { pestanaActual = 2 },
                icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                label = { Text("Perfil") }
            )
        }
    }


    if (pokemonALiberar != null) {
        val pokemon = pokemonALiberar!!
        AlertDialog(
            onDismissRequest = { pokemonALiberar = null },
            icon = { Icon(Icons.Default.Delete, contentDescription = null) },
            title = { Text("¿Liberar a ${pokemon.name}?") },
            text = { Text("Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        equipo.remove(pokemon)
                        pokemonALiberar = null
                        scope.launch {
                            snackbarHostState.showSnackbar("${pokemon.name} fue liberado")
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Liberar")
                }
            },
            dismissButton = {
                TextButton(onClick = { pokemonALiberar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MiEquipoPreview() {
    MiPokemonScreen()
}

