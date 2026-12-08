package com.example.proyecto_api_pokemon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.proyecto_api_pokemon.ui.navigation.PokeTrainerNavigation
import com.example.proyecto_api_pokemon.ui.theme.PokemonTheme

class MainActivity : ComponentActivity()
{
    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as PokeTrainerApp).container


        setContent {
            PokemonTheme{
                PokeTrainerNavigation(container = container)
            }
        }
    }
}



