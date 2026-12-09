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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.components.PokeballGraphic


@Composable
fun SplashScreen(modifier: Modifier = Modifier, onResult: (Boolean) -> Unit = {}, vm: SplashViewModel = viewModel(factory = SplashViewModel.Factory))
{
    val isLoggedIn by vm.isLoggedIn.collectAsStateWithLifecycle()

    LaunchedEffect(isLoggedIn)
    {
        isLoggedIn?.let { logged ->
            onResult(logged)
        }
    }


    Box(modifier =  Modifier.fillMaxSize()
        .background(brush = Brush.verticalGradient(colors = listOf(MaterialTheme.colorScheme.primary, Color(0xFF690005))))
        .padding(horizontal = 32.dp, vertical = 48.dp), contentAlignment = Alignment.Center,
    )
    {
        Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween)
        {
            Spacer(modifier = Modifier.weight(1f))

            Column(horizontalAlignment = Alignment.CenterHorizontally)
            {
                Surface(modifier = Modifier.size(132.dp), shape = CircleShape, color = Color.White, shadowElevation = 8.dp)
                {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(20.dp))
                    {
                        PokeballGraphic(isPlaceholder = false)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text(text = "PokéTrainer", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimary,)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Atrápalos, entrénalos, compártelos", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f))
            }

            Spacer(modifier = Modifier.weight(1f))

            if (isLoggedIn == null) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth(0.5f),
                    color = MaterialTheme.colorScheme.onPrimary,
                    trackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.3f),
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

        }
    }
}