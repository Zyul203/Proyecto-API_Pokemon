package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun cammponombre(
    nombre: String,
    cambios: Boolean,
    onNombreChange: (String) -> Unit
) {
    OutlinedTextField(
        value = nombre,
        onValueChange = onNombreChange,
        label = { Text("nombre") },
        supportingText = { if (cambios) Text("cambios") },
        trailingIcon = {
            if (nombre.isNotEmpty()) {
                IconButton(onClick = { onNombreChange("") }) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = ""
                    )
                }
            }
        },
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words
        ),
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}

@Composable
fun campotipo(
    tipo: String,
    cambios: Boolean,
    ontipochange: (String) -> Unit
) {
    OutlinedTextField(
        value = tipo,
        onValueChange = ontipochange,
        label = { Text("tipo") },
        supportingText = { if (cambios) Text("cambios") },
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}

@Composable
fun tarjetalevel(
    nivelOriginal: Int,
    nivel: Int,
    onnivelcharge: (Int) -> Unit
) {
    val saltosnivel = listOf(-1, 1, 5)
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Nivel",
                    fontSize = 16.sp,
                    modifier = Modifier.weight(1f)
                )
                LevelBadge(
                    level = nivel,
                    text1 = if (nivel != nivelOriginal) "$nivelOriginal ->  $nivel" else null
                )
            }
            Slider(
                value = nivel.toFloat(),
                onValueChange = { onnivelcharge(it.roundToInt()) },
                valueRange = 1f..100f,
                steps = 98
            )
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                saltosnivel.forEachIndexed { indice, salto ->
                    SegmentedButton(
                        selected = false,
                        onClick = { onnivelcharge((nivel + salto).coerceIn(1, 100)) },
                        enabled = if (salto < 0) nivel > 1 else nivel < 100,
                        shape = SegmentedButtonDefaults.itemShape(
                            index = indice,
                            count = saltosnivel.size
                        ),
                        label = { Text(if (salto > 0) "+$salto" else "−${-salto}") }
                    )
                }
            }
        }
    }
}

@Composable
fun Botonguardar(habilitado: Boolean, cambios: Int,onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onClick,
            enabled = habilitado,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Guardar cambios", fontSize = 18.sp)
        }

        if (cambios > 0) {
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (cambios == 1) "1 cambio sin guardar" else "$cambios cambios sin guardar",
                fontSize = 13.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}