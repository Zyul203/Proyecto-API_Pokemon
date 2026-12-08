package com.example.proyecto_api_pokemon.ui.screens.splash


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.ui.components.PokeballGraphic
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme


@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onResult: (Boolean) -> Unit = {},
    viewModel: SplashViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        val currentState = state
        if (currentState is UiState.Success) {
            onResult(currentState.data)
        }
    }

    SplashContent(
        state = state,
        modifier = modifier,
    )
}

@Composable
private fun SplashContent(
    state: UiState<Boolean>,
    modifier: Modifier = Modifier,
) {
    val colorScheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    val statusText = when (state) {
        UiState.Loading -> "Revisando tu sesión…"
        is UiState.Success -> if (state.data) "Sesión activa, entrando…" else "Redirigiendo a inicio de sesión…"
        is UiState.Error -> state.message
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(colorScheme.primary, Color(0xFF690005)),
                ),
            )
            .padding(horizontal = 32.dp, vertical = 48.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(modifier = Modifier.weight(1f))

            Column(horizontalAlignment = Alignment.CenterHorizontally)
            {
                Surface(
                    modifier = Modifier.size(132.dp),
                    shape = CircleShape,
                    color = Color.White,
                    shadowElevation = 8.dp,
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.padding(20.dp),
                    ) {
                        PokeballGraphic(isPlaceholder = false)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "PokéTrainer",
                    style = typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.onPrimary,
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Atrápalos, entrénalos, compártelos",
                    style = typography.bodyMedium,
                    color = colorScheme.onPrimary.copy(alpha = 0.9f),
                    textAlign = TextAlign.Center,
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            if (state is UiState.Loading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(0.5f),
                    color = colorScheme.onPrimary,
                    trackColor = colorScheme.onPrimary.copy(alpha = 0.3f),
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            Text(
                text = statusText,
                style = typography.bodySmall,
                color = colorScheme.onPrimary.copy(alpha = 0.85f),
                textAlign = TextAlign.Center,
            )
        }
    }
}





@Preview(showBackground = true)
@Composable
private fun prueba() {
    PokemonTheme {
        SplashScreen(modifier = Modifier)
    }
}