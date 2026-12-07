package com.example.proyecto_api_pokemon.ui.components

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.proyecto_api_pokemon.ui.navigation.TopLevelDestination
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme


@Composable
fun PokeTrainerNavigationBar(selected: TopLevelDestination, onSelect: (TopLevelDestination) -> Unit)
{
    NavigationBar {
        TopLevelDestination.entries.forEach { tab ->
            NavigationBarItem(
                selected = tab == selected,
                onClick = { if (tab != selected) onSelect(tab) },
                icon = { Icon(tab.icon, contentDescription = null) },
                label = { Text(stringResource(tab.label)) },
            )
        }
    }
}


// PREVIEW -----------------------------------------------------------------------------------------

@Preview(name = "PokeTrainerNavigationBar", showBackground = true)
@Composable
private fun PreviewPokeTrainerNavigationBar()
{
    var selectedTab by remember { mutableStateOf(TopLevelDestination.TEAM) }

    PokemonTheme {
        PokeTrainerNavigationBar(
            selected = selectedTab,
            onSelect = { selectedTab = it },
        )
    }
}