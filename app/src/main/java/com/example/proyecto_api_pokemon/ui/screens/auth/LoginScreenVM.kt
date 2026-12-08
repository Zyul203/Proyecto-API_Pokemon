package com.example.proyecto_api_pokemon.ui.screens.auth

import androidx.lifecycle.ViewModel
import com.example.proyecto_api_pokemon.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class LoginUiState(
    val email: String= "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)

class LoginViewModel(private val repositorio: AuthRepository): ViewModel()
{
    private val uiStateOriginal = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()


}