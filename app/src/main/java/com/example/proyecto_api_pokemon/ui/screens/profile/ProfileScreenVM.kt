package com.example.proyecto_api_pokemon.ui.screens.profile

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.local.TokenManager
import com.example.proyecto_api_pokemon.data.remote.dto.TrainerDto
import com.example.proyecto_api_pokemon.data.remote.dto.UpdateTrainerRequest
import com.example.proyecto_api_pokemon.data.repository.AuthRepository
import com.example.proyecto_api_pokemon.data.repository.TrainerRepository
import com.example.proyecto_api_pokemon.ui.components.POKEMON_REGION
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProfileUiState(
    val trainer: TrainerDto? = null,
    val name: String = "",
    val email: String = "",
    val region: String = POKEMON_REGION.first(),
    val isLoading: Boolean = true,
    val loadError: String? = null,
    val isSaving: Boolean = false,
    val fieldErrors: Map<String, String> = emptyMap(),
    val errorMessage: String? = null,
    val message: String? = null,
    val sessionClosed: Boolean = false,
    val toast: String? = null
) {
    val nameChanged get() = trainer != null && name.trim() != trainer.name
    val emailChanged get() = trainer != null && email.trim() != trainer.email
    val regionChanged get() = trainer != null && region != trainer.region
    val hasChanges get() = nameChanged || emailChanged || regionChanged
}

class ProfileViewModel(
    private val authRepository: AuthRepository,
    private val trainerRepository: TrainerRepository,
    private val tokenManager: TokenManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    private var myId: Int? = null

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, loadError = null) }
            val id = tokenManager.trainerId.firstOrNull()
            if (id == null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        loadError = "Vuelve a iniciar sesión para ver tu perfil"
                    )
                }
                return@launch
            }
            myId = id
            when (val result = trainerRepository.getTrainer(id)) {
                is ApiResult.Success -> {
                    val t = result.data
                    _uiState.update {
                        it.copy(
                            trainer = t,
                            name = t.name,
                            email = t.email,
                            region = t.region,
                            isLoading = false
                        )
                    }
                }

                is ApiResult.Error -> _uiState.update {
                    it.copy(isLoading = false, loadError = result.message)
                }
            }
        }
    }

    fun onNameChange(v: String) = _uiState.update {
        it.copy(name = v, fieldErrors = it.fieldErrors - "name", errorMessage = null)
    }

    fun onEmailChange(v: String) = _uiState.update {
        it.copy(email = v, fieldErrors = it.fieldErrors - "email", errorMessage = null)
    }

    fun onRegionChange(v: String) = _uiState.update {
        it.copy(region = v, errorMessage = null)
    }

    fun messageShown() = _uiState.update { it.copy(message = null) }

    fun save() {
        val s = _uiState.value
        val id = myId ?: return
        if (s.isSaving || !s.hasChanges) return

        val errors = buildMap {
            if (s.name.isBlank()) put("name", "El nombre es obligatorio")
            else if (s.name.length > 255) put("name", "Máximo 255 caracteres")
            if (!Patterns.EMAIL_ADDRESS.matcher(s.email.trim()).matches()) {
                put("email", "Correo no válido")
            }
        }

        if (errors.isNotEmpty()) {
            _uiState.update { it.copy(fieldErrors = errors, errorMessage = null) }
            return
        }

        val body = UpdateTrainerRequest(
            name = if (s.nameChanged) s.name.trim() else null,
            email = if (s.emailChanged) s.email.trim() else null,
            region = if (s.regionChanged) s.region else null
        )

        viewModelScope.launch {
            _uiState.update {
                it.copy(isSaving = true, errorMessage = null, fieldErrors = emptyMap())
            }
            when (val result = trainerRepository.updateTrainer(id, body)) {
                is ApiResult.Success -> {
                    val t = result.data
                    _uiState.update {
                        it.copy(
                            trainer = t.copy(
                                pokemon = it.trainer?.pokemon,
                                pokemonCount = it.trainer?.pokemonCount
                            ),
                            name = t.name,
                            email = t.email,
                            region = t.region,
                            isSaving = false,
                            message = "Perfil actualizado"
                        )
                    }
                }

                is ApiResult.Error -> _uiState.update {
                    it.copy(
                        isSaving = false,
                        errorMessage = if (result.fieldErrors.isEmpty()) result.message else null,
                        fieldErrors = result.fieldErrors.mapValues { e ->
                            e.value.firstOrNull().orEmpty()
                        }
                    )
                }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _uiState.update { it.copy(sessionClosed = true) }
        }
    }

    fun deleteAccount() {
        val id = myId ?: return
        viewModelScope.launch {
            when (val result = trainerRepository.deleteTrainer(id)) {
                is ApiResult.Success -> {
                    tokenManager.clear()
                    _uiState.update {
                        it.copy(
                            sessionClosed = true,
                            toast = "Tu cuenta y tus Pokémon fueron eliminados"
                        )
                    }
                }

                is ApiResult.Error -> _uiState.update {
                    it.copy(message = result.message)
                }
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                ProfileViewModel(
                    authRepository = app.container.authRepository,
                    trainerRepository = app.container.trainerRepository,
                    tokenManager = app.container.tokenManager
                )
            }
        }
    }
}