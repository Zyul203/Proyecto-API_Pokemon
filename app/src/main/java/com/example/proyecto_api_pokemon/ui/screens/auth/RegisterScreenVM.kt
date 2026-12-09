package com.example.proyecto_api_pokemon.ui.screens.auth

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.repository.AuthRepository
import com.example.proyecto_api_pokemon.ui.components.POKEMON_REGION
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.data.remote.dto.RegisterRequest


data class RegisterUiState(
    val name: String = "",
    val email: String = "",
    val region: String = POKEMON_REGION.first(),
    val password: String = "",
    val passwordConfirmation: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String?=null,
    val fieldErrors: Map<String, String> = emptyMap(),
    val isRegistered: Boolean = false
)

class RegisterViewModel(private val repositorio: AuthRepository) : ViewModel()
{
    private val uiStatePrivate = MutableStateFlow(RegisterUiState())
    val uiState: StateFlow<RegisterUiState> = uiStatePrivate.asStateFlow()

    fun onNameChange(v: String) = uiStatePrivate.update {
        it.copy(name = v, fieldErrors = it.fieldErrors - "name", errorMessage = null)
    }

    fun onEmailChange(v: String) = uiStatePrivate.update{
        it.copy(email = v, fieldErrors = it.fieldErrors - "email", errorMessage = null)
    }

    fun onRegionChange(v: String) = uiStatePrivate.update{
        it.copy(region = v, fieldErrors = it.fieldErrors - "region", errorMessage = null)
    }

    fun onPasswordChange(v: String) = uiStatePrivate.update{
        it.copy(password = v, fieldErrors = it.fieldErrors - "password", errorMessage = null)
    }
    fun onPasswordConfirmationChange(v: String) = uiStatePrivate.update{
        it.copy(passwordConfirmation = v, fieldErrors = it.fieldErrors - "password_confirmation", errorMessage = null)
    }


    fun register()
    {
        val ss = uiStatePrivate.value
        if (ss.isLoading) return

        val errors = validate(ss)
        if (errors.isNotEmpty()) {
            uiStatePrivate.update { it.copy(fieldErrors = errors, errorMessage = null) }
            return
        }

        viewModelScope.launch{
            uiStatePrivate.update{
                it.copy(isLoading = true, errorMessage = null, fieldErrors = emptyMap())
            }

            when(val result = repositorio.register(
                RegisterRequest(
                    name = ss.name,
                    email = ss.email,
                    password = ss.password,
                    passwordConfirmation = ss.passwordConfirmation,
                    region = ss.region
                )
            ))
            {
                is ApiResult.Success -> uiStatePrivate.update {
                    it.copy(isLoading = false, isRegistered = true)
                }
                is ApiResult.Error -> uiStatePrivate.update {
                    it.copy(isLoading = false, errorMessage = if (result.fieldErrors.isEmpty()) result.message else null,
                        fieldErrors = result.fieldErrors.mapValues{ entry -> entry.value.firstOrNull().orEmpty() })
                }
            }
        }
    }


    private fun validate(ss: RegisterUiState): Map<String, String>
    {
        val errors = mutableMapOf<String, String>()
        if (ss.name.isBlank())
        {
            errors["name"] = "Ingrese un Nombre"
        } else if (ss.name.length > 255)
        {
            errors["name"] = "El nombre puede tener como máximo 255 caracteres"
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(ss.email).matches())
        {
            errors["email"] = "Ingresa un email válido"
        }
        if (ss.password.length < 8)
        {
            errors["password"] = "La contraseña debe tener al menos 8 caracteres"
        }
        if (ss.password != ss.passwordConfirmation)
        {
            errors["password_confirmation"] = "Las contraseñas no coinciden"
        }

        return errors
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                RegisterViewModel(app.container.authRepository)
            }
        }
    }



}