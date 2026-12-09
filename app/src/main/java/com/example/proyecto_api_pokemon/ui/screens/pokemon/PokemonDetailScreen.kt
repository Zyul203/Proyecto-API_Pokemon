package com.example.proyecto_api_pokemon.ui.screens.pokemon
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.ui.components.ConfirmDialog
import com.example.proyecto_api_pokemon.ui.components.ErrorView
import com.example.proyecto_api_pokemon.ui.components.LoadingView
import com.example.proyecto_api_pokemon.ui.components.PokemonInfoCard
import com.example.proyecto_api_pokemon.ui.components.PokemonLevelCard
import com.example.proyecto_api_pokemon.ui.components.PokemonSprite
import com.example.proyecto_api_pokemon.ui.components.TypeChip
import com.example.proyecto_api_pokemon.ui.components.getPokemonTypeColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDetailScreen(
    id: Int,
    onBack: () -> Unit = {},
    onEdit: (Int) -> Unit = {},
    onTrainerClick: (Int) -> Unit = {},
    vm: PokemonDetailViewModel = viewModel(factory = PokemonDetailViewModel.factory(id))
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val isOwner by vm.isOwner.collectAsStateWithLifecycle()
    val released by vm.released.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var confirmarLiberar by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        vm.messages.collect { snackbarHostState.showSnackbar(it) }
    }

    LaunchedEffect(released) {
        if (released) onBack()
    }

    val pokemonActual = (state as? UiState.Success)?.data
    val colorTipo = getPokemonTypeColor(pokemonActual?.tipos?.firstOrNull().orEmpty()).color

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                actions = {
                    if (isOwner && pokemonActual != null) {
                        IconButton(onClick = { onEdit(pokemonActual.id) }) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = "Editar Pokémon"
                            )
                        }
                        IconButton(onClick = { confirmarLiberar = true }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Liberar Pokémon"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            when (val s = state) {
                UiState.Loading -> LoadingView()

                is UiState.Error -> ErrorView(
                    mensaje = s.message,
                    onRetry = vm::load
                )

                is UiState.Success -> {
                    val p = s.data
                    val fechaFormateada = p.createdAt?.take(10)?.split("-")?.let { partes ->
                        if (partes.size == 3) "${partes[2]}/${partes[1]}/${partes[0]}" else p.createdAt
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Encabezado con degradado según el primer tipo
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            colorTipo.copy(alpha = 0.25f),
                                            colorTipo.copy(alpha = 0.12f)
                                        )
                                    )
                                )
                                .statusBarsPadding()
                                .padding(top = 56.dp, bottom = 28.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Surface(
                                modifier = Modifier.size(168.dp),
                                shape = CircleShape,
                                color = colorTipo.copy(alpha = 0.22f)
                            ) {
                                PokemonSprite(
                                    spriteUrl = p.spriteUrl,
                                    contentDescription = p.nombre,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(20.dp)
                                )
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Text(
                                text = p.nombre,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                p.tipos.forEach { tipo ->
                                    TypeChip(apiType = tipo)
                                }
                            }

                            Spacer(Modifier.height(4.dp))

                            // Nuevo componente: Cuadro de Nivel
                            PokemonLevelCard(nivel = p.nivel)

                            // Nuevo componente: Cuadro de Información
                            PokemonInfoCard(
                                trainerName = p.trainer?.name,
                                region = p.trainer?.region,
                                capturedDate = fechaFormateada,
                                onTrainerClick = p.trainer?.id?.let { trainerId ->
                                    { onTrainerClick(trainerId) }
                                }
                            )
                        }
                    }

                    if (confirmarLiberar) {
                        ConfirmDialog(
                            titulo = "¿Liberar a ${p.nombre}?",
                            mensaje = "Esta acción no se puede deshacer.",
                            confirmarLabel = "Liberar",
                            onConfirmar = {
                                confirmarLiberar = false
                                vm.release()
                            },
                            onDescartar = { confirmarLiberar = false }
                        )
                    }
                }
            }
        }
    }
}