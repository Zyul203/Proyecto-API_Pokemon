package com.example.proyecto_api_pokemon.ui.screens.pokemon

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_api_pokemon.ui.components.Botonguardar
import com.example.proyecto_api_pokemon.ui.components.ConfirmDialog
import com.example.proyecto_api_pokemon.ui.components.barrasup
import com.example.proyecto_api_pokemon.ui.components.cammponombre
import com.example.proyecto_api_pokemon.ui.components.editarSprite
import com.example.proyecto_api_pokemon.ui.components.getPokemonTypeColor
import com.example.proyecto_api_pokemon.ui.components.tarjetalevel
import kotlinx.coroutines.launch

data class configuracionPokemo(
    val id: Int,
    val nombre: String,
    val tipo: String,
    val nivel: Int,
    val Url: String?
)

@Composable
fun CreateAndEditPokemonScreen() {
    var original by remember {
        mutableStateOf(
            configuracionPokemo(
                id = 1,
                nombre = "bulbasaur",
                tipo = "grass",
                nivel = 11,
                Url = null
            )
        )
    }
    var nombre by remember { mutableStateOf(original.nombre) }
    var tipo by remember { mutableStateOf(original.tipo) }
    var nivel by remember { mutableStateOf(original.nivel) }

    val nombreCambio = nombre != original.nombre
    val tipoCambio = tipo != original.tipo
    val nivelCambio = nivel != original.nivel
    val cambios = listOf(nombreCambio, tipoCambio, nivelCambio).count { it }
    val tiene_cambios = cambios > 0

    val puedeGuardar = tiene_cambios && nombre.isNotBlank() && tipo.isNotBlank()

    val primerTipo = tipo.split(",").firstOrNull()?.trim().orEmpty()
    val colorTipo = getPokemonTypeColor(primerTipo).color

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var mostrarDescartar by remember { mutableStateOf(false) }

    BackHandler(enabled = tiene_cambios) {
        mostrarDescartar = true

    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            barrasup(
                titulo = "Editar ${original.nombre}",
                cerrar = {
                    if (tiene_cambios) {
                        mostrarDescartar = true
                    }
                }
            )
            editarSprite(
                spriteUrl = original.Url,
                nombre = original.nombre,
                color = colorTipo
            )
            Spacer(Modifier.height(16.dp))

            cammponombre(
                nombre = nombre,
                cambios = nombreCambio,
                onNombreChange = { if (it.length <= 255) nombre = it })

            Spacer(Modifier.height(16.dp))

            tarjetalevel(
                nivelOriginal = original.nivel,
                nivel = nivel,
                onnivelcharge = { nivel = it }
            )
            Spacer(Modifier.height(24.dp))

            Botonguardar(
                habilitado = puedeGuardar,
                cambios = cambios,
                onClick = {
                    original = original.copy(nombre = nombre, tipo = tipo, nivel = nivel)
                    scope.launch {
                        snackbarHostState.showSnackbar("cambios guardados")
                    }
                }
            )
        }
        SnackbarHost(
            hostState = SnackbarHostState(),
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
    if (mostrarDescartar) {
        ConfirmDialog(
            titulo = "Descartar cambios?",
            mensaje = "perderas los cambios que no hayas guardado.",
            confirmarLabel = "descartar",
            onConfirmar = {
                nombre = original.nombre
                tipo = original.tipo
                nivel = original.nivel
                mostrarDescartar = false
            },
            onDescartar = { mostrarDescartar = false }
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CreateAndEditPokemonScreenPreview() {
    MaterialTheme {
        CreateAndEditPokemonScreen()
    }
}
