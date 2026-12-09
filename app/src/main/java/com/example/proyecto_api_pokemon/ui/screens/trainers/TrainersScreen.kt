package com.example.proyecto_api_pokemon.ui.screens.trainers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proyecto_api_pokemon.ui.UiState
import com.example.proyecto_api_pokemon.ui.components.CardTrainer
import com.example.proyecto_api_pokemon.ui.components.EmptyView
import com.example.proyecto_api_pokemon.ui.components.ErrorView
import com.example.proyecto_api_pokemon.ui.components.LoadingView

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainersScreen(onTrainerClick: (Int) -> Unit = {}, vm: TrainersViewModel = viewModel(factory = TrainersViewModel.Factory))
{
    val state by vm.uiState.collectAsStateWithLifecycle()
    val isRefreshing by vm.isRefreshing.collectAsStateWithLifecycle()
    val myId by vm.myId.collectAsStateWithLifecycle()

    Scaffold(contentWindowInsets = WindowInsets(0),
        topBar = {
            TopAppBar(
                title = { Text("Entrenadores", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        PullToRefreshBox(isRefreshing = isRefreshing, onRefresh = vm::refresh, modifier = Modifier.fillMaxSize().padding(padding))
        {
            when (val s = state) {
                UiState.Loading -> LoadingView()

                is UiState.Error -> ErrorView(
                    mensaje = s.message,
                    onRetry = vm::load
                )

                is UiState.Success -> {
                    if (s.data.isEmpty()) {
                        EmptyView(mensaje = "No hay entrenadores registrados")
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(s.data, key = { it.id }) { trainer ->
                                val esMiUsuario = trainer.id == myId

                                CardTrainer(
                                    entrenador = trainer,
                                    onClick = { onTrainerClick(trainer.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}