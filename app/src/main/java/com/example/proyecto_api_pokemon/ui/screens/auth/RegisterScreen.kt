package com.example.proyecto_api_pokemon.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(modifier: Modifier) {
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmarPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val regiones = listOf("Kanto", "Johto", "Hoenn", "Sinnoh", "Unova", "Kalos", "Alola", "Galar", "Paldea")
    var regionSeleccionada by remember { mutableStateOf(regiones.first()) }
    var regionExpandida by remember { mutableStateOf(false) }
    val coinciden = confirmarPassword.isNotEmpty() && password == confirmarPassword
    val noCoinciden = confirmarPassword.isNotEmpty() && password != confirmarPassword
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        TopAppBar(
            title = { Text("Crear Cuenta") },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "regresar"
                    )
                }
            }
        )
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .imePadding()
        ) {
            Spacer(Modifier.padding(top = 10.dp))
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(start = 13.dp)
            ) {
                Text(
                    " todos los campos son obligatorios ",
                    fontSize = 15.sp
                )
            }
            Spacer(Modifier.padding(top = 4.dp))
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = ""
                    )
                },
                placeholder = { Text("Misty") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 13.dp)
            )
            Spacer(Modifier.padding(top = 10.dp))

            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("correo") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = ""
                    )
                },
                placeholder = { Text("misty@example.com") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 13.dp)
            )
            Spacer(Modifier.padding(top = 10.dp))
            ExposedDropdownMenuBox(
                expanded = regionExpandida,
                onExpandedChange = { regionExpandida = !regionExpandida },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 13.dp)
            ) {
                OutlinedTextField(
                    value = regionSeleccionada,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Región") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = ""
                        )
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = regionExpandida)
                    },
                    modifier = Modifier
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = regionExpandida,
                    onDismissRequest = { regionExpandida = false }
                ) {
                    regiones.forEach { region ->
                        DropdownMenuItem(
                            text = { Text(region) },
                            onClick = {
                                regionSeleccionada = region
                                regionExpandida = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.padding(top = 10.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("contrasena") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = ""
                    )
                },
                //esto es el boton para  el ojo
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            contentDescription = "Mostrar contraseña"
                        )
                    }
                },
                // esto es esto transforma los puntitos a letras y viseversa
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 13.dp)
            )
            Spacer(
                Modifier.padding(
                    horizontal = 10.dp,
                    vertical = 7.dp
                )
            )
            OutlinedTextField(
                value = confirmarPassword,
                onValueChange = { confirmarPassword = it },
                label = { Text("confirmar contrasena") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "null"
                    )
                },
                trailingIcon = {
                    if (coinciden) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = null,
                            tint = Color(0xFF2E7D32)
                        )
                    }
                },
                isError = noCoinciden,
                supportingText = {
                    if (noCoinciden) {
                        Text("Las contraseñas no coinciden")
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier
                    .padding(horizontal = 13.dp)
                    .fillMaxWidth()
            )
            Spacer(Modifier.padding(top = 30.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = {},
                    enabled = !isLoading,
                    colors = ButtonColors
                        (
                        containerColor = Color.Red,
                        contentColor = Color.White,
                        disabledContentColor = Color.Cyan,
                        disabledContainerColor = Color.Yellow
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp)
                        .height(56.dp)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.dp,
                            color = Color.White
                        )
                    } else {
                        Text(
                            "Crear cuenta",
                            fontSize = 18.sp
                        )
                    }
                }
            }
            Spacer(Modifier.padding(top = 15.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    "¿Ya tienes cuenta?",
                    fontSize = 17.sp
                )
                Spacer(Modifier.padding(horizontal = 5.dp))
                Text(
                    "Inicia sesion",
                    fontSize = 17.sp,
                    color = Color.Red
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

        RegisterScreen(modifier = Modifier)
    }
}