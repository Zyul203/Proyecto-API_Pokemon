package com.example.proyecto_api_pokemon.di

import android.content.Context
import com.example.proyecto_api_pokemon.data.local.TokenManager
import com.example.proyecto_api_pokemon.data.remote.NetworkModule
import com.example.proyecto_api_pokemon.data.repository.AuthRepository
import com.example.proyecto_api_pokemon.data.repository.PokemonRepository
import com.example.proyecto_api_pokemon.data.repository.TrainerRepository

class AppContainer(context: Context) {
    val tokenManager = TokenManager(context)
    private val api = NetworkModule.createApi(tokenManager)
    val authRepository = AuthRepository(api, tokenManager)
    val trainerRepository = TrainerRepository(api, tokenManager)
    val pokemonRepository = PokemonRepository(api)
}