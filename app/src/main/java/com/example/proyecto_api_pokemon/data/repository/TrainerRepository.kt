package com.example.proyecto_api_pokemon.data.repository

import com.example.proyecto_api_pokemon.data.ApiResult
import com.example.proyecto_api_pokemon.data.local.TokenManager
import com.example.proyecto_api_pokemon.data.remote.PokeApiService
import com.example.proyecto_api_pokemon.data.remote.dto.UpdateTrainerRequest
import com.example.proyecto_api_pokemon.data.safeApiCall

class TrainerRepository(
    private val api: PokeApiService,
    private val tokenManager: TokenManager,
){
    suspend fun getTrainers(page: Int = 1) = safeApiCall { api.getTrainers(page) }
    suspend fun getTrainer(id: Int) = safeApiCall { api.getTrainers(id).data }
    suspend fun updateTrainer(id: Int, body: UpdateTrainerRequest) = safeApiCall { api.updateTrainer(id, body).data }
    suspend fun deleteTrainer(id: Int) = safeApiCall { api.deleteTrainer(id) }.also { if (it is ApiResult.Success) tokenManager.clear() }
}