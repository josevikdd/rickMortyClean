package com.josevicentesanchez.rickmortyclean.presentation.characters

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.josevicentesanchez.rickmortyclean.AppContainer
import com.josevicentesanchez.rickmortyclean.presentation.detail.DetailViewModel

@Composable
fun CharactersRoute() {

    var selectedId by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val factory = remember {
        CharactersViewModelFactory(
            AppContainer.getCharactersUseCase
        )
    }

    val viewModel: CharactersViewModel =
        viewModel(factory = factory)

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    val id = selectedId

    if (id == null) {

        CharactersScreen(
            uiState = uiState,
            onRetry = { viewModel.loadCharacters() },
            onNextPage = viewModel::loadNextPage,
            onCharacterClick = { selectedId = it }
        )

    } else {

        val detailFactory = remember {
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(
                    modelClass: Class<T>
                ): T {
                    @Suppress("UNCHECKED_CAST")
                    return DetailViewModel(
                        AppContainer.getCharacterUseCase
                    ) as T
                }
            }
        }

        val detailViewModel: DetailViewModel =
            viewModel(
                key = "detail_$id",
                factory = detailFactory
            )

        val detailState by detailViewModel.uiState
            .collectAsStateWithLifecycle()

        LaunchedEffect(id) {
            detailViewModel.loadCharacter(id)
        }

        BackHandler {
            selectedId = null
        }

        Column {
            when {
                detailState.isLoading -> {
                    CircularProgressIndicator()
                }

                detailState.errorMessage != null -> {
                    Text(detailState.errorMessage!!)
                }

                else -> {
                    detailState.character?.let { character ->
                        Text("Nombre: ${character.name}")
                        Text("Estado: ${character.status}")
                        Text("Especie: ${character.species}")
                        Text("Localización: ${character.location.name}")
                    }
                }
            }

            Button(onClick = { selectedId = null }) {
                Text("Volver")
            }
        }
    }
}