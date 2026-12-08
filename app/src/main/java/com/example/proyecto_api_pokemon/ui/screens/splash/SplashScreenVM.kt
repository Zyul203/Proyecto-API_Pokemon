package com.example.proyecto_api_pokemon.ui.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_api_pokemon.ui.UiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

class SplashViewModel(
    private val simulatedSessionFlow: Flow<Boolean> = flow {
        delay(1_000L)
        emit(false)
    },
) : ViewModel() {

    val uiState: StateFlow<UiState<Boolean>> = flow<UiState<Boolean>> {
        emit(UiState.Loading)
        simulatedSessionFlow.collect { loggedIn ->
            emit(UiState.Success(loggedIn))
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UiState.Loading,
    )
}