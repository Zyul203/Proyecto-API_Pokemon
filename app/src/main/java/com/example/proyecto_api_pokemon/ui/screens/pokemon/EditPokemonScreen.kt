package com.example.proyecto_api_pokemon.ui.screens.pokemon

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.components.ConfirmDialog
import com.example.proyecto_api_pokemon.ui.components.ErrorView
import com.example.proyecto_api_pokemon.ui.components.LevelBadge
import com.example.proyecto_api_pokemon.ui.components.LoadingView
import com.example.proyecto_api_pokemon.ui.components.PokemonLevelCard
import com.example.proyecto_api_pokemon.ui.components.PokemonLevelSlider
import com.example.proyecto_api_pokemon.ui.components.PokemonSprite
import com.example.proyecto_api_pokemon.ui.components.RedButton
import com.example.proyecto_api_pokemon.ui.components.getPokemonTypeColor

private val tiposRapidosEdit = listOf(
    "fire", "water", "grass", "electric", "normal", "psychic", "ghost", "dragon",
    "fighting", "poison", "ground", "flying", "bug", "rock", "ice", "dark", "steel", "fairy"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPokemonScreen(
    id: Int,
    onBack: () -> Unit = {},
    vm: EditPokemonViewModel = viewModel(factory = EditPokemonViewModel.factory(id))
) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var mostrarDescartar by remember { mutableStateOf(false) }

    LaunchedEffect(state.done) {
        if (state.done) {
            state.toast?.let { Toast.makeText(context, it, Toast.LENGTH_LONG).show() }
            onBack()
        }
    }

    BackHandler(enabled = state.hasChanges) {
        mostrarDescartar = true
    }

    val intentarSalir = {
        if (state.hasChanges) mostrarDescartar = true else onBack()
    }

    val primerTipo = state.tipo.split(",").firstOrNull()?.trim().orEmpty()
    val colorTipo = getPokemonTypeColor(primerTipo).color

    val tiposEscogidos = state.tipo
        .split(",")
        .map { it.trim().lowercase() }
        .filter { it.isNotEmpty() }

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = { Text("Editar ${state.original?.nombre.orEmpty()}") },
                navigationIcon = {
                    IconButton(onClick = intentarSalir) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
        ) {
            when {
                state.isLoading -> LoadingView()

                state.loadError != null -> ErrorView(
                    mensaje = state.loadError!!,
                    onRetry = vm::load
                )

                else -> Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .imePadding()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Cabecera con el sprite actual
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            modifier = Modifier.size(110.dp),
                            shape = CircleShape,
                            color = colorTipo.copy(alpha = 0.20f)
                        ) {
                            PokemonSprite(
                                spriteUrl = state.original?.spriteUrl,
                                contentDescription = state.original?.nombre,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(14.dp)
                            )
                        }
                    }

                    // Campo Nombre
                    OutlinedTextField(
                        value = state.nombre,
                        onValueChange = { if (it.length <= 255) vm.onNombreChange(it) },
                        label = { Text("Nombre") },
                        isError = state.fieldErrors["nombre"] != null,
                        supportingText = {
                            val texto = state.fieldErrors["nombre"]
                                ?: if (state.nombreChanged) "Modificado" else ""
                            if (texto.isNotEmpty()) Text(texto)
                        },
                        trailingIcon = {
                            if (state.nombre.isNotEmpty()) {
                                IconButton(onClick = { vm.onNombreChange("") }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Borrar"
                                    )
                                }
                            }
                        },
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words
                        ),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Campo Tipo(s)
                    OutlinedTextField(
                        value = state.tipo,
                        onValueChange = vm::onTipoChange,
                        label = { Text("Tipo(s)") },
                        isError = state.fieldErrors["tipo"] != null,
                        supportingText = {
                            val texto = state.fieldErrors["tipo"]
                                ?: if (state.tipoChanged) "Modificado" else ""
                            if (texto.isNotEmpty()) Text(texto)
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Chips rápidos de tipos
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.horizontalScroll(rememberScrollState())
                    ) {
                        tiposRapidosEdit.forEach { sugerido ->
                            val seleccionado = sugerido in tiposEscogidos
                            SuggestionChip(
                                onClick = {
                                    val nuevos = if (seleccionado) {
                                        tiposEscogidos - sugerido
                                    } else {
                                        tiposEscogidos + sugerido
                                    }
                                    vm.onTipoChange(nuevos.joinToString(","))
                                },
                                label = { Text(sugerido) },
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = if (seleccionado) {
                                        MaterialTheme.colorScheme.primaryContainer
                                    } else {
                                        Color.Transparent
                                    }
                                )
                            )
                        }
                    }

                    EditPokemonLevelCard(
                        nivelOriginal = state.original?.nivel ?: state.nivel,
                        nivelActual = state.nivel,
                        onNivelChange = vm::onNivelChange,
                        onAddNivel = vm::addNivel
                    )

                    state.fieldErrors["nivel"]?.let { error ->
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    state.errorMessage?.let { mensaje ->
                        Text(
                            text = mensaje,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    RedButton(
                        onClick = vm::save,
                        isLoading = state.isSaving,
                        enabled = state.hasChanges &&
                                state.nombre.isNotBlank() &&
                                state.tipo.isNotBlank(),
                        text = "Guardar cambios"
                    )
                }
            }
        }
    }

    if (mostrarDescartar) {
        ConfirmDialog(
            titulo = "¿Descartar cambios?",
            mensaje = "Perderás los cambios que no hayas guardado.",
            confirmarLabel = "Descartar",
            onConfirmar = {
                mostrarDescartar = false
                onBack()
            },
            onDescartar = { mostrarDescartar = false }
        )
    }
}

@Composable
private fun EditPokemonLevelCard(
    nivelOriginal: Int,
    nivelActual: Int,
    onNivelChange: (Int) -> Unit,
    onAddNivel: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val textoBadge = if (nivelOriginal != nivelActual) {
        "$nivelOriginal → $nivelActual"
    } else {
        "$nivelActual"
    }

    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Nivel",
                    style = MaterialTheme.typography.titleMedium
                )
                LevelBadge(
                    level = nivelActual,
                    text1 = textoBadge
                )
            }

            Slider(
                value = nivelActual.toFloat(),
                onValueChange = { onNivelChange(it.toInt()) },
                valueRange = 1f..100f,
                steps = 98,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { onAddNivel(-1) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("-1")
                }
                OutlinedButton(
                    onClick = { onAddNivel(1) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("+1")
                }
                OutlinedButton(
                    onClick = { onAddNivel(5) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("+5")
                }
            }
        }
    }
}