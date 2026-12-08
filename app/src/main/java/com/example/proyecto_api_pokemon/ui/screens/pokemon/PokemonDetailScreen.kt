package com.example.proyecto_api_pokemon.ui.screens.pokemon

import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.example.proyecto_api_pokemon.ui.components.ConfirmDialog
import com.example.proyecto_api_pokemon.ui.components.chips
import com.example.proyecto_api_pokemon.ui.components.getPokemonTypeColor
import com.example.proyecto_api_pokemon.ui.components.supPokemon
import com.example.proyecto_api_pokemon.ui.components.tarjeta_Datos
import com.example.proyecto_api_pokemon.ui.components.tarjetalevel
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme
import kotlinx.coroutines.launch


data class Pokemondetalle(
    val id: Int,
    val nombre: String,
    val tipo: String,
    val nivel: Int,
    val imagenPokemon: String?,
    val IDUsuario: Int,
    val entredador: String,
    val region: String,
    val capturado: String
)

data class elemento(
    val etiqueta: String,
    val color: Color,
)

@Composable
fun DetallePokemon(modifier: Modifier) {

    val entredadoractual = 1

    val pokemon = Pokemondetalle(
        id = 1,
        nombre = "Bulbasaur",
        tipo = "grass,poison",
        nivel = 5,
        imagenPokemon = null,
        IDUsuario = 1,
        entredador = "Ash Ketchum",
        region = "Kanto",
        capturado = "24/11/2026"
    )


    val dueno = pokemon.IDUsuario == entredadoractual

    val tipos = pokemon.tipo.split(",").map { it.trim() }.filter { it.isNotEmpty() }

    val colorPrimerTipo = getPokemonTypeColor(tipos.firstOrNull() ?: "").color

    val snackbarHostState = remember { SnackbarHostState() }

    val scope = rememberCoroutineScope()

    var mostrarConfirmacion by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            supPokemon(
                URl = pokemon.imagenPokemon,
                nombre = pokemon.nombre,
                color = colorPrimerTipo,
                Dueño = dueno,
                Liberar = { mostrarConfirmacion= true }
            )
            Spacer(Modifier.height(16.dp))

            chips(
                nombre = pokemon.nombre,
                tipos = tipos
            )

            Spacer(modifier.padding(top = 12.dp))

            tarjetalevel(nivel = pokemon.nivel)

            Spacer(Modifier.padding(top = 12.dp))

            tarjeta_Datos(
                entrenador = pokemon.entredador,
                region = pokemon.region,
                capturado = pokemon.capturado
            )
        }
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
    if (mostrarConfirmacion) {
        ConfirmDialog(
            titulo = "¿Liberar a ${pokemon.nombre}?",
            mensaje = "Esta acción no se puede deshacer.",
            confirmarLabel = "Liberar",
            onConfirmar = {
                mostrarConfirmacion = false
                scope.launch {
                    snackbarHostState.showSnackbar("${pokemon.nombre} fue liberado")
                }
            },
            onDescartar = { mostrarConfirmacion = false }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun Prueba() {
    PokemonTheme {
        DetallePokemon(modifier = Modifier)
    }
}