package com.example.proyecto_api_pokemon.ui.screens.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.remote.dto.StorePokemonRequest
import com.example.proyecto_api_pokemon.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CreateUiState(
    val nombre: String = "",
    val tipo: String = "",
    val nivel: Int = 1,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val fieldErrors: Map<String, String> = emptyMap(),
    val savedPokemonId: Int? = null
)

class PokemonFormViewModel(private val repositorio: PokemonRepository) : ViewModel()
{
    private val uiStatePrivate = MutableStateFlow(CreateUiState())
    val uiState: StateFlow<CreateUiState> = uiStatePrivate.asStateFlow()

    fun onNombreChange(v: String) = uiStatePrivate.update {
        it.copy(nombre = v, fieldErrors = it.fieldErrors - "nombre", errorMessage = null)
    }

    fun onTipoChange(v: String) = uiStatePrivate.update {
        it.copy(tipo = v, fieldErrors = it.fieldErrors - "tipo", errorMessage = null)
    }

    fun onNivelChange(v: Int) = uiStatePrivate.update {
        it.copy(nivel = v, fieldErrors = it.fieldErrors - "nivel", errorMessage = null)
    }

    fun save()
    {
        val ss = uiStatePrivate.value
        if (ss.isLoading) return

        val errors = buildMap {
            if (ss.nombre.isBlank()) put("nombre", "Ingrese un nombre")
            else if (ss.nombre.length > 255) put("nombre", "Máximo 255 caracteres")
            if (ss.tipo.isBlank()) put("tipo", "Ingrese un tipo")
            if (ss.nivel !in 1..100) put("nivel", "El nivel debe estar entre 1 y 100")
        }

        if (errors.isNotEmpty()) {
            uiStatePrivate.update { it.copy(fieldErrors = errors, errorMessage = null) }
            return
        }

        viewModelScope.launch {
            uiStatePrivate.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                    fieldErrors = emptyMap()
                )
            }

            val body = StorePokemonRequest(
                nombre = ss.nombre.trim(),
                tipo = ss.tipo.trim().lowercase(),
                nivel = ss.nivel
            )

            when (val result = repositorio.create(body)) {
                is ApiResult.Success -> uiStatePrivate.update {
                    it.copy(isLoading = false, savedPokemonId = result.data.id)
                }

                is ApiResult.Error -> uiStatePrivate.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = if (result.fieldErrors.isEmpty()) result.message else null,
                        fieldErrors = result.fieldErrors.mapValues { entry ->
                            entry.value.firstOrNull().orEmpty()
                        }
                    )
                }
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                PokemonFormViewModel(app.container.pokemonRepository)
            }
        }
    }
}