package com.example.proyecto_api_pokemon.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.data.repository.AuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn



class SplashViewModel(repositorio: AuthRepository): ViewModel()
{
    private val splashDelay = flow {
        delay(2500)
        emit(Unit)
    }

    val isLoggedIn: StateFlow<Boolean?> = combine(repositorio.isLoggedIn, splashDelay)
    { loggedIn, _ -> loggedIn
    }.stateIn(scope = viewModelScope, started = SharingStarted.WhileSubscribed(5000), initialValue = null)

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app =
                    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                SplashViewModel(app.container.authRepository)
            }
        }
    }
}