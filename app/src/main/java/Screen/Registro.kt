package Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.proyecto_api_pokemon.R


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Registro() {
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

    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            Modifier
                .padding(top = 40.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                Image(
                    modifier = Modifier.size(35.dp),
                    painter = painterResource(R.drawable.pngtree_vector_back_icon_png_image_927284),
                    contentDescription = "<-"
                )
            }
            Spacer(Modifier.padding(end = 10.dp))
            Text("Crear Cuenta", fontSize = 25.sp)
        }
        Spacer(Modifier.padding(top = 10.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .padding(start = 13.dp)
        ) {
            Text(
                "Paso unico  todos los campos son obligatorios ",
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
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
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
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 13.dp)
        )
        Spacer(Modifier.padding(10.dp))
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
            modifier = Modifier
                .padding(horizontal = 13.dp)
                .fillMaxWidth()
        )
        Spacer(Modifier.padding(top = 30.dp))
        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = {},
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
                    .height(60.dp)
            ) {
                Text(
                    "Crear cuenta",
                    fontSize = 18.sp
                )
            }
        }
        Spacer(Modifier.padding(top = 15.dp))
        Row(Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center) {
            Text("¿Ya tienes cuenta?",
                fontSize = 17.sp)
            Spacer(Modifier.padding(horizontal = 5.dp))
            Text("Inicia sesion",
                fontSize = 17.sp,
                color = Color.Red)

        }
    }
}


@Preview(showBackground = true)
@Composable
fun registropreview() {
    Registro()
}