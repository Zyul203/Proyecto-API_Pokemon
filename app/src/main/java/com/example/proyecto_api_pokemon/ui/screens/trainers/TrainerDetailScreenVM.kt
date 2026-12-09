package com.example.proyecto_api_pokemon.ui.screens.trainers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.local.TokenManager
import com.example.proyecto_api_pokemon.data.remote.dto.TrainerDto
import com.example.proyecto_api_pokemon.data.repository.TrainerRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class TrainerDetailViewModel(
    private val id: Int,
    private val repository: TrainerRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<TrainerDto>>(UiState.Loading)
    val uiState: StateFlow<UiState<TrainerDto>> = _uiState.asStateFlow()

    private val _isMe = MutableStateFlow(false)
    val isMe: StateFlow<Boolean> = _isMe.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _isMe.value = tokenManager.trainerId.firstOrNull() == id

            when (val result = repository.getTrainer(id)) {
                is ApiResult.Success -> _uiState.value = UiState.Success(result.data)
                is ApiResult.Error -> {
                    val mensaje = if (result.code == 404) {
                        "Entrenador no encontrado"
                    } else {
                        result.message
                    }
                    _uiState.value = UiState.Error(mensaje, result.code)
                }
            }
        }
    }

    companion object {
        fun factory(id: Int) = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                TrainerDetailViewModel(
                    id = id,
                    repository = app.container.trainerRepository,
                    tokenManager = app.container.tokenManager
                )
            }
        }
    }
}