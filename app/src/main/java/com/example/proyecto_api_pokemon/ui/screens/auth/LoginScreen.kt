package com.example.proyecto_api_pokemon.ui.screens.auth

import android.util.Patterns
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_api_pokemon.R
import com.example.proyecto_api_pokemon.ui.components.EmailField
import com.example.proyecto_api_pokemon.ui.components.PasswordField
import com.example.proyecto_api_pokemon.ui.components.PokeballGraphic
import com.example.proyecto_api_pokemon.ui.components.RedButton
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit = {}, onRegisterClick: () -> Unit = {})
{
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    fun validar(): Boolean {
        emailError = if (Patterns.EMAIL_ADDRESS.matcher(email).matches()) null
        else "Ingresa un email válido"
        passwordError = if (password.isNotBlank()) null
        else "Ingresa tu contraseña"
        return emailError == null && passwordError == null
    }

    fun iniciarSesion() {
        if (isLoading) return
        errorMessage = null
        if (!validar()) return
        scope.launch {
            isLoading = true
            delay(1500)
            isLoading = false
            onLoginSuccess()
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp),
            color = Color.Red,
            shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
        ) {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(top = 36.dp, bottom = 44.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White,
                    modifier = Modifier.size(80.dp),
                ) {
                    PokeballGraphic(modifier = Modifier.padding(15.dp).size(50.dp), isPlaceholder = false)
                }
                Spacer(Modifier.height(16.dp))
                Text(
                    text = "¡Bienvenido, entrenador!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Inicia sesión para ver tu equipo",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )
            }
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(top = 230.dp, start = 20.dp, end = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ElevatedCard(
                Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    EmailField(value = email, onValueChange =
                        {email = it
                        emailError = null},
                        errorText = emailError, imeAction = ImeAction.Next
                    )

                    Spacer(Modifier.padding(top = 15.dp))

                    PasswordField(value = password, onValueChange = {
                        password = it
                        passwordError = null
                    },
                        errorText = passwordError, imeAction = ImeAction.Done, onImeAction = {iniciarSesion()}
                    )

                    errorMessage?.let { mensaje ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = mensaje,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    RedButton(onClick = {iniciarSesion()},
                        isLoading = isLoading, text = "Iniciar Sesion")
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = onRegisterClick) {
                Text(
                    text = "¿No tienes cuenta? ",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Regístrate",
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewLoginScreen()
{
    PokemonTheme {

        LoginScreen()
    }
}