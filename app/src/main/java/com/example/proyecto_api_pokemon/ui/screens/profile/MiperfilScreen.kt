package com.example.proyecto_api_pokemon.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyecto_api_pokemon.ui.components.BotonCerrarSesion
import com.example.proyecto_api_pokemon.ui.components.ConfirmDialog
import com.example.proyecto_api_pokemon.ui.components.EncabezadoPerfil
import com.example.proyecto_api_pokemon.ui.components.FormularioPerfil
import com.example.proyecto_api_pokemon.ui.components.PokeTrainerNavigationBar
import com.example.proyecto_api_pokemon.ui.components.RedButton
import com.example.proyecto_api_pokemon.ui.components.ZonaPeligro
import com.example.proyecto_api_pokemon.ui.navigation.TopLevelDestination
import kotlinx.coroutines.launch

data class PerfilEditable(
    val nombre: String,
    val email: String,
    val region: String
)

@Composable
fun MiPerfil() {
    var original by remember {
        mutableStateOf(
            PerfilEditable(
                nombre = "Ash Ketchum",
                email = "ash@example.com",
                region = "Kanto"
            )
        )
    }
    val totalPokemon = 6

    var nombre by remember { mutableStateOf(original.nombre) }
    var email by remember { mutableStateOf(original.email) }
    var region by remember { mutableStateOf(original.region) }

    val hayCambios = nombre != original.nombre ||
            email != original.email ||
            region != original.region

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    // Diálogos
    var mostrarCerrarSesion by remember { mutableStateOf(false) }
    var mostrarEliminar by remember { mutableStateOf(false) }
    var textoEliminar by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            BarraSuperior(onCerrarSesion = { mostrarCerrarSesion = true })

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .imePadding()
            ) {
                EncabezadoPerfil(
                    nombre = original.nombre,
                    email = original.email,
                    totalPokemon = totalPokemon
                )

                Spacer(Modifier.height(16.dp))

                FormularioPerfil(
                    nombre = nombre,
                    email = email,
                    region = region,
                    onNombreChange = { nombre = it },
                    onEmailChange = { email = it },
                    onRegionChange = { region = it }
                )

                Spacer(Modifier.height(16.dp))

                RedButton(
                    onClick = {
                        original = PerfilEditable(nombre, email, region)
                        scope.launch {
                            snackbarHostState.showSnackbar("Cambios guardados")
                        }
                    },
                    isLoading = false,
                    text = "Guardar cambios",
                    enabled = hayCambios,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                Spacer(Modifier.height(12.dp))

                BotonCerrarSesion(onClick = { mostrarCerrarSesion = true })

                Spacer(Modifier.height(24.dp))

                ZonaPeligro(onEliminar = { mostrarEliminar = true })

                Spacer(Modifier.height(24.dp))
            }


            PokeTrainerNavigationBar(
                selected = TopLevelDestination.PROFILE,
                onSelect = {}
            )
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
        )
    }


    if (mostrarCerrarSesion) {
        ConfirmDialog(
            titulo = "¿Cerrar sesión?",
            mensaje = "Tendrás que iniciar sesión de nuevo para ver tu equipo.",
            confirmarLabel = "Cerrar sesión",
            onConfirmar = {

                mostrarCerrarSesion = false
                scope.launch {
                    snackbarHostState.showSnackbar("Sesión cerrada")
                }
            },
            onDescartar = { mostrarCerrarSesion = false }
        )
    }

    // Confirmación para eliminar la cuenta: hay que escribir ELIMINAR
    if (mostrarEliminar) {
        ConfirmDialog(
            titulo = "¿Eliminar tu cuenta?",
            mensaje = "Se borrarán tu cuenta y todos tus Pokémon. Esta acción no se puede deshacer.",
            confirmarLabel = "Eliminar",

            confirmarActivo = textoEliminar == "ELIMINAR",
            onConfirmar = {

                mostrarEliminar = false
                textoEliminar = ""
                scope.launch {
                    snackbarHostState.showSnackbar("Cuenta eliminada")
                }
            },
            onDescartar = {
                mostrarEliminar = false
                textoEliminar = ""
            },
            extra = {
                OutlinedTextField(
                    value = textoEliminar,
                    onValueChange = { textoEliminar = it },
                    label = { Text("Escribe ELIMINAR") },
                    singleLine = true
                )
            }
        )
    }
}

@Composable
fun BarraSuperior(onCerrarSesion: () -> Unit) {
    TODO("Not yet implemented")
}