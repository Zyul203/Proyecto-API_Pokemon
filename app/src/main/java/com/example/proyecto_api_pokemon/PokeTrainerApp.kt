package com.example.proyecto_api_pokemon

import android.app.Application
import com.example.proyecto_api_pokemon.di.AppContainer

class PokeTrainerApp : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}