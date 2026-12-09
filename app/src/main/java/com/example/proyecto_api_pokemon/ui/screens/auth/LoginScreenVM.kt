package com.example.proyecto_api_pokemon.ui.screens.auth

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_api_pokemon.PokeTrainerApp
import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch


data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val fieldErrors: Map<String, String> = emptyMap(),
    val isLoggedIn: Boolean = false
)

class LoginViewModel(private val repositorio: AuthRepository): ViewModel()
{
    private val uiStatePrivate = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = uiStatePrivate.asStateFlow()

    fun onEmailChange(v: String) = uiStatePrivate.update{
        it.copy(email = v, fieldErrors = it.fieldErrors - "email", errorMessage = null)
    }

    fun onPasswordChange(v: String) = uiStatePrivate.update{
        it.copy(password = v, fieldErrors = it.fieldErrors - "password", errorMessage = null)
    }

    fun login()
    {
        val ss = uiStatePrivate.value
        if (ss.isLoading) return

        val errors = mutableMapOf<String, String>()
        if (!Patterns.EMAIL_ADDRESS.matcher(ss.email).matches())
        {
            errors["email"] = "Ingresa un email válido"
        }
        if (ss.password.isBlank())
        {
            errors["password"] = "Ingresa una contraseña"
        }
        if(errors.isNotEmpty())
        {
            uiStatePrivate.update{ it.copy(fieldErrors = errors, errorMessage = null) }
            return
        }

        viewModelScope.launch{
            uiStatePrivate.update{
                it.copy(isLoading = true, errorMessage = null, fieldErrors = emptyMap())
            }
            when(val result = repositorio.login(ss.email, ss.password))
            {
                is ApiResult.Success ->
                    uiStatePrivate.update { it.copy(isLoading = false, isLoggedIn = true) }

                is ApiResult.Error ->
                    uiStatePrivate.update { it.copy(isLoading = false, errorMessage = if(result.fieldErrors.isEmpty()) result.message else null,
                        fieldErrors = result.fieldErrors.mapValues { e -> e.value.firstOrNull().orEmpty() })
                    }
            }
        }
    }
    companion object{
        val Factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PokeTrainerApp
                LoginViewModel(app.container.authRepository)
            }
        }
    }
}