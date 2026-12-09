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

class TrainersViewModel(
    private val repository: TrainerRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<TrainerDto>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<TrainerDto>>> = _uiState.asStateFlow()

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing: StateFlow<Boolean> = _isRefreshing.asStateFlow()

    private val _myId = MutableStateFlow<Int?>(null)
    val myId: StateFlow<Int?> = _myId.asStateFlow()

    init {
        viewModelScope.launch {
            _myId.value = tokenManager.trainerId.firstOrNull()
        }
        load()
    }

    fun load() = fetch(refresh = false)
    fun refresh() = fetch(refresh = true)

    private fun fetch(refresh: Boolean) {
        viewModelScope.launch {
            if (refresh) _isRefreshing.value = true else _uiState.value = UiState.Loading

            val todos = mutableListOf<TrainerDto>()
            var page = 1
            var error: ApiResult.Error? = null

            while (page <= 5) {
                when (val result = repository.getTrainers(page)) {
                    is ApiResult.Success -> {
                        todos += result.data.data
                        if (page >= result.data.meta.lastPage) break
                        page++
                    }
                    is ApiResult.Error -> {
                        error = result
                        break
                    }
                }
            }

            _uiState.value = if (error != null) UiState.Error(error.message, error.code)
            else UiState.Success(todos)
            _isRefreshing.value = false
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                TrainersViewModel(app.container.trainerRepository, app.container.tokenManager)
            }
        }
    }
}