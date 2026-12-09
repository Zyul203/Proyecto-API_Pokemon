package com.example.proyecto_api_pokemon.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.components.EmailField
import com.example.proyecto_api_pokemon.ui.components.PasswordField
import com.example.proyecto_api_pokemon.ui.components.PokeballGraphic
import com.example.proyecto_api_pokemon.ui.components.RedButton


@Composable
fun LoginScreen(onLoggedIn: () -> Unit = {}, onRegisterClick: () -> Unit = {}, VM: LoginViewModel = viewModel(factory = LoginViewModel.Factory))
{
    val state by VM.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isLoggedIn)
    {
        if (state.isLoggedIn) onLoggedIn
    }


    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background))
    {
        Surface(modifier = Modifier.fillMaxWidth().height(260.dp), color = MaterialTheme.colorScheme.primary)
        {
            Column(Modifier.fillMaxSize().padding(top = 36.dp, bottom = 44.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center)
            {
                Surface(shape = RoundedCornerShape(50), modifier = Modifier.size(80.dp))
                {
                    PokeballGraphic(modifier = Modifier.padding(15.dp).size(50.dp), isPlaceholder = false)
                }

                Spacer(Modifier.height(16.dp))
                Text(text = "¡Bienvenido, entrenador!", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Inicia sesión para ver tu equipo", style = MaterialTheme.typography.bodyMedium)
            }
        }
        Column(modifier = Modifier.fillMaxSize().padding(top = 230.dp, start = 20.dp, end = 20.dp), horizontalAlignment = Alignment.CenterHorizontally)
        {
            ElevatedCard(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp))
            {
                Column(modifier = Modifier.fillMaxWidth().padding(20.dp))
                {
                    EmailField(
                        value = state.email,
                        onValueChange = VM::onEmailChange,
                        errorText = state.fieldErrors["email"]
                    )

                    PasswordField(
                        value = state.password,
                        onValueChange = VM::onPasswordChange,
                        errorText = state.fieldErrors["password"]
                    )

                    state.errorMessage?.let { mensaje ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = mensaje,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    RedButton(onClick = VM::login, isLoading = state.isLoading, text = "Iniciar Sesion")
                }
            }
            Spacer(modifier = Modifier.height(15.dp))

            TextButton(onClick = onRegisterClick)
            {
                Text(text = "¿No tienes cuenta? ", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(text = "Regístrate", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}