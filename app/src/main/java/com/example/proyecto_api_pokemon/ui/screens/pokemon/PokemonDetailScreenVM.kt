package com.example.proyecto_api_pokemon.ui.screens.pokemon


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.local.TokenManager
import com.example.proyecto_api_pokemon.data.remote.dto.PokemonDto
import com.example.proyecto_api_pokemon.data.repository.PokemonChange
import com.example.proyecto_api_pokemon.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class PokemonDetailViewModel(
    private val id: Int,
    private val repository: PokemonRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<PokemonDto>>(UiState.Loading)
    val uiState: StateFlow<UiState<PokemonDto>> = _uiState.asStateFlow()

    private val _isOwner = MutableStateFlow(false)
    val isOwner: StateFlow<Boolean> = _isOwner.asStateFlow()

    private val _released = MutableStateFlow(false)
    val released: StateFlow<Boolean> = _released.asStateFlow()

    private val _messages = MutableSharedFlow<String>()
    val messages: SharedFlow<String> = _messages.asSharedFlow()

    init {
        load()
        viewModelScope.launch {
            repository.changes.collect { change ->
                if (change == PokemonChange.Saved) {
                    load()
                    _messages.emit("Cambios guardados")
                }
            }
        }
    }

    fun load() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            when (val result = repository.getPokemon(id)) {
                is ApiResult.Success -> {
                    val myTrainerId = tokenManager.trainerId.firstOrNull()
                    _isOwner.value = myTrainerId != null && result.data.userId == myTrainerId
                    _uiState.value = UiState.Success(result.data)
                }

                is ApiResult.Error -> {
                    val mensaje = if (result.code == 404) {
                        "Este Pokémon ya no existe"
                    } else {
                        result.message
                    }
                    _uiState.value = UiState.Error(mensaje, result.code)
                }
            }
        }
    }

    fun release() {
        viewModelScope.launch {
            when (val result = repository.delete(id)) {
                is ApiResult.Success -> _released.value = true
                is ApiResult.Error -> _messages.emit(result.message)
            }
        }
    }

    companion object {
        fun factory(id: Int) = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                PokemonDetailViewModel(
                    id = id,
                    repository = app.container.pokemonRepository,
                    tokenManager = app.container.tokenManager
                )
            }
        }
    }
}