package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.proyecto_api_pokemon.R
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp


val POKEMON_REGION =
    listOf("Kanto", "Johto", "Hoenn", "Sinnoh", "Unova", "Kalos", "Alola", "Galar", "Paldea")

@Composable
fun PokeballGraphic(modifier: Modifier = Modifier, isPlaceholder: Boolean = false) {
    val pokeballDrawable =
        if (isPlaceholder) {
            R.drawable.ic_pokeball_bw
        } else {
            R.drawable.ic_pokeball_color
        }

    Image(
        painter = painterResource(id = pokeballDrawable),
        contentDescription = if (isPlaceholder) "Imagen sin Pokemon" else "Pokeball",
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}


@Composable
fun LevelBadge(level: Int, text1: String? = null, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = MaterialTheme.colorScheme.tertiaryContainer,
        contentColor = MaterialTheme.colorScheme.onTertiaryContainer
    )
    {
        Text(
            text = text1 ?: "Nv. $level",
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}


@Composable
fun PokemonSprite(spriteUrl: String?, contentDescription: String?, modifier: Modifier) {
    if (spriteUrl.isNullOrBlank()) {
        Box(modifier = modifier.padding(6.dp), contentAlignment = Alignment.Center) {
            PokeballGraphic(modifier = Modifier.fillMaxSize(), isPlaceholder = true)
        }
    } else {
        SubcomposeAsyncImage(
            model = spriteUrl, contentDescription = contentDescription,
            contentScale = ContentScale.Fit, modifier = Modifier,
            loading = {
                Box(Modifier
                    .fillMaxSize()
                    .padding(6.dp), contentAlignment = Alignment.Center)
                {
                    PokeballGraphic(modifier = Modifier.fillMaxSize(), isPlaceholder = true)
                }
            },
            error = {
                Box(Modifier
                    .fillMaxSize()
                    .padding(6.dp), contentAlignment = Alignment.Center)
                {
                    PokeballGraphic(modifier = Modifier.fillMaxSize(), isPlaceholder = true)
                }
            })
    }
}

@Composable
fun LoadingView(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center)
    {
        CircularProgressIndicator()
    }
}


@Composable
fun ErrorView(
    mensaje: String,
    textoBoton: String = "Reintentar",
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        Icon(
            imageVector = Icons.Default.ErrorOutline,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(64.dp)
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = mensaje,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        FilledTonalButton(onClick = onRetry) { Text(text = textoBoton) }
    }
}

@Composable
fun EmptyView(
    mensaje: String,
    textoBoton: String? = "Capturar pokemon",
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        Box(
            modifier = Modifier
                .size(96.dp)
                .background(MaterialTheme.colorScheme.surfaceContainerHigh, CircleShape),
            contentAlignment = Alignment.Center
        )
        {
            PokeballGraphic(modifier = Modifier.size(56.dp), isPlaceholder = true)
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = mensaje,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        if (textoBoton != null && onAction != null) {
            Spacer(Modifier.height(16.dp))
            Button(onClick = onAction) { Text(text = textoBoton) }
        }
    }
}

@Composable
fun PasswordField(
    value: String, onValueChange: (String) -> Unit, label: String = "Contraseña",
    errorText: String? = null, helperText: String? = null, modifier: Modifier = Modifier
) {
    var visible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
        trailingIcon = {
            IconButton(onClick = { visible = !visible })
            {
                Icon(
                    imageVector = if (visible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                    contentDescription = if (visible) "Ocultar contraseña" else "Mostrar contraseña"
                )
            }
        },
        visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
        isError = errorText != null,
        supportingText = {
            val text = errorText ?: helperText
            if (text != null) Text(text = text)
        },
        singleLine = true,
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun EmailField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String = "Email",
    errorText: String? = null,
    helperText: String? = null,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange, label = { Text(text = label) },
        leadingIcon = { Icon(imageVector = Icons.Default.Email, contentDescription = null) },
        isError = errorText != null,
        supportingText = {
            val text = errorText ?: helperText
            if (text != null) Text(text = text)
        },

        singleLine = true,
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
fun NameField(
    value: String, onValueChange: (String) -> Unit, label: String = "Nombre",
    errorText: String? = null, helperText: String? = null, modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value, onValueChange = onValueChange, label = { Text(text = label) },
        leadingIcon = {
            Icon(imageVector = Icons.Default.Person, contentDescription = null)
        },
        isError = errorText != null,
        supportingText = {
            val text = errorText ?: helperText
            if (text != null) Text(text = text)
        },

        singleLine = true,
        keyboardOptions = KeyboardOptions(
            capitalization = KeyboardCapitalization.Words,
            keyboardType = KeyboardType.Text
        ),
        modifier = modifier.fillMaxWidth()
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegionDropdown(
    regionSeleccionada: String,
    onRegionSeleccionada: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var expansionMenu by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expansionMenu,
        onExpandedChange = { expansionMenu = !expansionMenu },
        modifier = modifier.fillMaxWidth()
    )
    {
        OutlinedTextField(
            value = regionSeleccionada,
            onValueChange = {},
            readOnly = true,
            label = { Text(text = "Región") },
            leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expansionMenu) },
            shape = RoundedCornerShape(4.dp),
            modifier = Modifier
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expansionMenu,
            onDismissRequest = { expansionMenu = false },
        ) {
            POKEMON_REGION.forEach { region ->
                DropdownMenuItem(
                    text = { Text(text = region) },
                    onClick = {
                        onRegionSeleccionada(region)
                        expansionMenu = false
                    }
                )
            }
        }
    }
}


@Composable
fun ConfirmDialog(
    titulo: String, mensaje: String, confirmarLabel: String,
    onConfirmar: () -> Unit, onDescartar: () -> Unit, confirmarActivo: Boolean = true,
    extra: (@Composable () -> Unit)? = null
) {
    AlertDialog(
        onDismissRequest = onDescartar, shape = RoundedCornerShape(60.dp),
        title = { Text(text = titulo) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp))
            {
                Text(text = mensaje)
                extra?.invoke()
            }
        },
        confirmButton = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
            )
            {
                TextButton(onClick = onDescartar)
                {
                    Text("Cancelar")
                }
                TextButton(
                    onClick = onConfirmar,
                    enabled = confirmarActivo,
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                )
                {
                    Text(confirmarLabel)
                }
            }
        },
    )
}

@Composable
fun RedButton(
    onClick: () -> Unit,
    isLoading: Boolean,
    modifier: Modifier = Modifier,
    text: String? = null,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            disabledContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.7f),
            disabledContentColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.onPrimary
            )
        } else {
            if (text != null) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}


@Composable
fun TrainerAvatar(
    nombre: String, tamano: Dp = 44.dp,
    colorContenedor: Color = MaterialTheme.colorScheme.secondaryContainer,
    colorContenido: Color = MaterialTheme.colorScheme.onSecondaryContainer,
    modifier: Modifier = Modifier
) {
    val iniciales = nombre
        .trim()
        .split("\\s+".toRegex())
        .filter { it.isNotEmpty() }
        .take(2)
        .joinToString("") { it.first().uppercase() }
        .ifEmpty { "?" }

    Surface(
        modifier = modifier.size(tamano),
        shape = CircleShape,
        color = colorContenedor,
        contentColor = colorContenido,
    ) {
        Box(contentAlignment = Alignment.Center)
        {
            Text(
                text = iniciales,
                style = if (tamano >= 64.dp) {
                    MaterialTheme.typography.headlineSmall
                } else {
                    MaterialTheme.typography.titleMedium
                },
                fontWeight = FontWeight.Bold,
            )
        }
    }
}


//PREVIEWS -----------------------------------------------------------------------------------------
@Preview(name = "PokeballGraphic", showBackground = true)
@Composable
private fun PreviewPokeballGraphic() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PokeballGraphic(modifier = Modifier.size(64.dp), isPlaceholder = false)
        PokeballGraphic(modifier = Modifier.size(64.dp), isPlaceholder = true)
    }
}

@Preview(name = "LevelBadge", showBackground = true)
@Composable
private fun PreviewLevelBadge() {
    LevelBadge(level = 5)
}

@Preview(name = "PokemonSprite", showBackground = true)
@Composable
private fun PreviewPokemonSprite() {
    Box(modifier = Modifier.padding(16.dp)) {
        PokemonSprite(
            spriteUrl = null,
            contentDescription = "Bulbasaur",
            modifier = Modifier.size(22.dp)
        )
    }
}

@Preview(name = "LoadingView", showBackground = true, heightDp = 300)
@Composable
private fun PreviewLoadingView() {
    PokemonTheme {
        LoadingView()
    }
}

@Preview(name = "ErrorView", showBackground = true, heightDp = 300)
@Composable
private fun PreviewErrorView() {
    PokemonTheme {
        ErrorView(mensaje = "Sin conexión con el servidor. Revisa tu red.", onRetry = {})
    }
}

@Preview(name = "EmptyView", showBackground = true, heightDp = 300)
@Composable
private fun PreviewEmptyView() {
    PokemonTheme {
        EmptyView("ERROR", onAction = {})
    }
}

@Preview(name = "PasswordField ", showBackground = true)
@Composable
private fun PreviewPasswordField() {
    PokemonTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PasswordField(value = "pikachu123", onValueChange = {})
            PasswordField(
                value = "123",
                onValueChange = {},
                errorText = "La contraseña debe tener al menos 8 caracteres"
            )
        }
    }
}

@Preview(name = "RegionDropdown", showBackground = true)
@Composable
 fun PreviewRegionDropdown() {
    PokemonTheme {
        Box(modifier = Modifier.padding(16.dp))
        {
            RegionDropdown(regionSeleccionada = "Kanto", onRegionSeleccionada = {})
        }
    }
}

@Preview(name = "ConfirmDialog", showBackground = true, widthDp = 360, heightDp = 360)
@Composable
 fun PreviewConfirmDialog() {
    PokemonTheme {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            ConfirmDialog(
                titulo = "¿Liberar a Bulbasaur?",
                mensaje = "¿Seguro que lo quieres liberar?",
                confirmarLabel = "Liberar",
                onConfirmar = {},
                onDescartar = {}
            )
        }
    }
}

@Preview(name = "TrainerAvatar", showBackground = true)
@Composable
 fun PreviewTrainerAvatar() {
    PokemonTheme {
        Box(modifier = Modifier.padding(16.dp))
        {
            TrainerAvatar(
                nombre = "Ash Ketchump",
                colorContenedor = MaterialTheme.colorScheme.primary,
                colorContenido = MaterialTheme.colorScheme.onPrimary,
            )
        }
    }
}


@Preview(name = "Email", showBackground = true)
@Composable
 fun EmailFieldPreview() {
    PokemonTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            EmailField(value = "ash@gmail.com", onValueChange = {})
        }
    }
}

@Preview(name = "Boton", showBackground = true)
@Composable
 fun LoginButtonPreview() {
    PokemonTheme {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        )
        {
            RedButton(onClick = {}, isLoading = false, text = "Iniciar")
        }
    }
}

@Preview(name = "NameField", showBackground = true)
@Composable
 fun NameFieldPreview() {
    PokemonTheme {
        Column(
            modifier = Modifier.padding(16.dp),
        ) {
            NameField(
                value = "Ash",
                onValueChange = {}
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
 fun BarraSuperior(onCerrarSesion: () -> Unit) {
    TopAppBar(
        title = { Text("Mi perfil") },
        actions = {
            IconButton(onClick = onCerrarSesion) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = "Cerrar sesión"
                )
            }
        }
    )
}


@Composable
 fun EncabezadoPerfil(nombre: String, email: String, totalPokemon: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TrainerAvatar(
            nombre = nombre,
            tamano = 64.dp,
            colorContenedor = MaterialTheme.colorScheme.primary,
            colorContenido = MaterialTheme.colorScheme.onPrimary
        )

        Spacer(Modifier.width(16.dp))

        Column {
            Text(
                text = nombre,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "$email · $totalPokemon Pokémon",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
 fun FormularioPerfil(
    nombre: String,
    email: String,
    region: String,
    onNombreChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onRegionChange: (String) -> Unit
) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = "Datos del entrenador",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.height(12.dp))

        NameField(
            value = nombre,
            onValueChange = onNombreChange
        )

        Spacer(Modifier.height(12.dp))

        EmailField(
            value = email,
            onValueChange = onEmailChange
        )

        Spacer(Modifier.height(12.dp))

        RegionDropdown(
            regionSeleccionada = region,
            onRegionSeleccionada = onRegionChange
        )
    }
}

@Composable
 fun BotonCerrarSesion(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        shape = CircleShape,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(56.dp)
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
            contentDescription = null,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text("Cerrar sesión")
    }
}


@Composable
 fun ZonaPeligro(onEliminar: () -> Unit) {
    OutlinedCard(
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error),
        colors = CardDefaults.outlinedCardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Warning,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Zona de peligro",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(Modifier.height(4.dp))

            Text(
                text = "Se borrarán tu cuenta y todos tus Pokémon.",
                style = MaterialTheme.typography.bodySmall
            )

            TextButton(onClick = onEliminar) {
                Text(
                    text = "Eliminar mi cuenta",
                    color = MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

