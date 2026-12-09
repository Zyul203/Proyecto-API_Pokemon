package com.example.proyecto_api_pokemon.ui.screens.pokemon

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.components.PokeballGraphic
import com.example.proyecto_api_pokemon.ui.components.PokemonLevelSlider
import com.example.proyecto_api_pokemon.ui.components.RedButton

private val tiposSugeridos = listOf(
    "fire", "water", "grass", "electric", "normal", "psychic", "ghost", "dragon",
    "fighting", "poison", "ground", "flying", "bug", "rock", "ice", "dark", "steel", "fairy"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePokemonScreen(
    onBack: () -> Unit = {},
    onSaved: (Int) -> Unit = {},
    vm: PokemonFormViewModel = viewModel(factory = PokemonFormViewModel.Factory)
) {
    val state by vm.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.savedPokemonId) {
        state.savedPokemonId?.let(onSaved)
    }

    val tiposEscogidos = state.tipo
        .split(",")
        .map { it.trim().lowercase() }
        .filter { it.isNotEmpty() }

    Scaffold(
        contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = { Text("Capturar Pokémon") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Descartar"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFBE4E0)),
                        contentAlignment = Alignment.Center
                    ) {
                        PokeballGraphic(
                            modifier = Modifier.size(36.dp),
                            isPlaceholder = false
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = state.nombre.ifBlank { "Tu Pokémon" },
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Text(
                            text = "Vista previa · Nv. ${state.nivel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            OutlinedTextField(
                value = state.nombre,
                onValueChange = { if (it.length <= 255) vm.onNombreChange(it) },
                label = { Text("Nombre del Pokémon") },
                isError = state.fieldErrors["nombre"] != null,
                supportingText = state.fieldErrors["nombre"]?.let { { Text(it) } },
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

            OutlinedTextField(
                value = state.tipo,
                onValueChange = vm::onTipoChange,
                label = { Text("Tipo(s) (ej. grass, poison)") },
                isError = state.fieldErrors["tipo"] != null,
                supportingText = state.fieldErrors["tipo"]?.let { { Text(it) } },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.horizontalScroll(rememberScrollState())
            ) {
                tiposSugeridos.forEach { sugerido ->
                    val seleccionado = sugerido in tiposEscogidos
                    SuggestionChip(
                        onClick = {
                            val nuevosTipos = if (seleccionado) {
                                tiposEscogidos - sugerido
                            } else {
                                tiposEscogidos + sugerido
                            }
                            vm.onTipoChange(nuevosTipos.joinToString(", "))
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

            Spacer(Modifier.height(4.dp))

            PokemonLevelSlider(
                nivel = state.nivel,
                onNivelChange = vm::onNivelChange,
            )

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
                isLoading = state.isLoading,
                text = "Capturar"
            )
        }
    }
}