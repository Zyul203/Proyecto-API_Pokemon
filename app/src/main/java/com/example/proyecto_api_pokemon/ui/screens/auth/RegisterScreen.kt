package com.example.proyecto_api_pokemon.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.components.EmailField
import com.example.proyecto_api_pokemon.ui.components.NameField
import com.example.proyecto_api_pokemon.ui.components.POKEMON_REGION
import com.example.proyecto_api_pokemon.ui.components.PasswordField
import com.example.proyecto_api_pokemon.ui.components.RedButton
import com.example.proyecto_api_pokemon.ui.components.RegionDropdown
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(onRegistered: () -> Unit = {}, onLogin:() ->Unit = {}, vm: RegisterViewModel = viewModel(factory = RegisterViewModel.Factory))
{
    val state by vm.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(state.isRegistered)
    {
        if (state.isRegistered) onRegistered()
    }


    Scaffold(topBar = { TopAppBar(title = { Text("Crear cuenta") })
    }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(horizontal = 24.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            NameField(
                value = state.name,
                onValueChange = vm::onNameChange,
                label = "Nombre",
                errorText = state.fieldErrors["name"]
            )

            EmailField(
                value = state.email,
                onValueChange = vm::onEmailChange,
                label = "Email",
                errorText = state.fieldErrors["email"]
            )

            RegionDropdown(
                regionSeleccionada = state.region,
                onRegionSeleccionada = vm::onRegionChange
            )

            PasswordField(
                value = state.password,
                onValueChange = vm::onPasswordChange,
                label = "Contraseña",
                errorText = state.fieldErrors["password"],
                helperText = "Mínimo 8 caracteres",
            )

            PasswordField(
                value = state.passwordConfirmation,
                onValueChange = vm::onPasswordConfirmationChange,
                label = "Confirmar contraseña",
                errorText = state.fieldErrors["password_confirmation"]
            )

            Spacer(modifier = Modifier.height(8.dp))

            RedButton(
                onClick = vm::register,
                isLoading = state.isLoading,
                text = "Crear cuenta"
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "¿Ya tienes cuenta?",
                    style = MaterialTheme.typography.bodyMedium
                )
                TextButton(onClick = onLogin ) {
                    Text(
                        text = "Inicia sesión",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

