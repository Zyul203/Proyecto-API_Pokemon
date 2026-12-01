package Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.proyecto_api_pokemon.ui.theme.pkDark_error
import com.example.proyecto_api_pokemon.ui.theme.pkRedDark_onPrimary

@Composable
fun Screen1(modifier : Modifier = Modifier)
{
    val colorScheme = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    Box(modifier = Modifier.fillMaxSize()
        .background(brush = Brush.verticalGradient(colors = listOf(colorScheme.primary, Color(0xFF690005))))
        .statusBarsPadding().padding(horizontal = 32.dp, vertical = 48.dp), contentAlignment = Alignment.Center

    )
    {

    }



}