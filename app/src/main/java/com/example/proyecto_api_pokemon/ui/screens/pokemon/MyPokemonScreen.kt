package com.example.proyecto_api_pokemon.ui.screens.pokemon

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.ui.components.CardPokemon
import com.example.proyecto_api_pokemon.ui.components.EmptyView
import com.example.proyecto_api_pokemon.ui.components.ErrorView
import com.example.proyecto_api_pokemon.ui.components.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun MyPokemonScreen(
    onPokemonClick: (Int) -> Unit = {},
    onCapturar: () -> Unit = {},
    vm: PokemonListViewModel = viewModel(factory = PokemonListViewModel.Factory)
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val estaRefrescando by vm.isRefreshing.collectAsStateWithLifecycle()
    val tipoSeleccionado by vm.selectedType.collectAsStateWithLifecycle()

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
                                    CardPokemon(
                                        pokemon = pokemon,
                                        onClick = { onPokemonClick(pokemon.id) }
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
}