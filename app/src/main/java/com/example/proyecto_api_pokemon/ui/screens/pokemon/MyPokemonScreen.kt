package com.example.proyecto_api_pokemon.ui.screens.pokemon

import com.example.proyecto_api_pokemon.ui.screens.pokemon.Componentes.TarjetaConSwipe
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.data.remote.dto.PokemonDto
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.ui.components.CardPokemon
import com.example.proyecto_api_pokemon.ui.components.ConfirmDialog
import com.example.proyecto_api_pokemon.ui.components.EmptyView
import com.example.proyecto_api_pokemon.ui.components.ErrorView
import com.example.proyecto_api_pokemon.ui.components.LoadingView
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


data class Pokemon(
    val id: Int,
    val name: String,
    val level: Int,
    val types: List<String>
)@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun MyPokemonScreen(
    onPokemonClick: (Int) -> Unit = {},
    onCapturar: () -> Unit = {},
    vm: PokemonListViewModel = viewModel(factory = PokemonListViewModel.Factory)
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val estaRefrescando by vm.isRefreshing.collectAsStateWithLifecycle()
    val tipoSeleccionado by vm.selectedType.collectAsStateWithLifecycle()

    var pokemonALiberar by remember { mutableStateOf<PokemonDto?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    LaunchedEffect(Unit) {
        vm.messages.collect { mensaje ->
            snackbarHostState.showSnackbar(mensaje)
        }
    }

    val equipo = (state as? UiState.Success)?.data.orEmpty()
    val tiposDelEquipo = equipo.flatMap { it.tipos }.distinct()

    LaunchedEffect(tiposDelEquipo) {
        if (tipoSeleccionado != null && tipoSeleccionado !in tiposDelEquipo) {
            vm.selectType(null)
        }
    }

    val listaFiltrada = if (tipoSeleccionado == null) {
        equipo
    } else {
        equipo.filter { tipoSeleccionado in it.tipos }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            // Encabezado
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
                IconButton(onClick = vm::refresh, enabled = !estaRefrescando) {
                    Icon(Icons.Default.Refresh, contentDescription = "Refrescar")
                }
            }

            // Chips de filtro por tipo
            if (tiposDelEquipo.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = tipoSeleccionado == null,
                        onClick = { vm.selectType(null) },
                        label = { Text("Todos") }
                    )
                    for (tipo in tiposDelEquipo) {
                        FilterChip(
                            selected = tipoSeleccionado == tipo,
                            onClick = { vm.selectType(tipo) },
                            label = { Text(tipo) }
                        )
                    }
                }
            }

            // Contenido principal con Pull-to-Refresh
            PullToRefreshBox(
                isRefreshing = estaRefrescando,
                onRefresh = vm::refresh,
                modifier = Modifier.weight(1f)
            ) {
                when (val s = state) {
                    UiState.Loading -> LoadingView()

                    is UiState.Error -> ErrorView(
                        mensaje = s.message,
                        onRetry = vm::load //
                    )

                    is UiState.Success -> {
                        if (s.data.isEmpty()) {
                            EmptyView(
                                mensaje = "Aún no has capturado ningún Pokémon",
                                textoBoton = "Capturar mi primer Pokémon",
                                onAction = onCapturar
                            )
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
            }
        }

        // Botón flotante para capturar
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

        // Mensajes Snackbar (ej. "Pikachu fue liberado")
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }

    // Diálogo de confirmación antes de liberar
    pokemonALiberar?.let { pokemon ->
        ConfirmDialog(
            titulo = "¿Liberar a ${pokemon.nombre}?",
            mensaje = "Esta acción no se puede deshacer.",
            confirmarLabel = "Liberar",
            onConfirmar = {
                vm.release(pokemon)
                pokemonALiberar = null
            },
            onDescartar = { pokemonALiberar = null }
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TarjetaConSwipe(
    pokemon: PokemonDto,
    onClick: () -> Unit,
    onSwipe: () -> Unit
) {
    val dismissState =
        rememberSwipeToDismissBoxState(
            SwipeToDismissBoxValue.Settled,
            SwipeToDismissBoxDefaults.positionalThreshold
        )

    SwipeToDismissBox(
        state = dismissState,
        enableDismissFromStartToEnd = false,
        backgroundContent = {
            val esDeslizamientoValido = dismissState.targetValue == SwipeToDismissBoxValue.EndToStart
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (esDeslizamientoValido) MaterialTheme.colorScheme.error
                        else Color.Transparent
                    )
                    .padding(horizontal = 20.dp),
                contentAlignment = Alignment.CenterEnd
            ) {
                if (esDeslizamientoValido) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "Liberar",
                            color = MaterialTheme.colorScheme.onError,
                            style = MaterialTheme.typography.labelLarge
                        )
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Liberar",
                            tint = MaterialTheme.colorScheme.onError
                        )
                    }
                }
            }
        }
    ) {
        CardPokemon(
            pokemon = pokemon,
            onClick = onClick
        )
    }
}

