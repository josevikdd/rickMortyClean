package com.josevicentesanchez.rickymorti.presentation.characters

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.josevicentesanchez.rickymorti.AppContainer

@Composable
fun CharactersRoute() {

    val factory = remember {
        CharactersViewModelFactory(
            AppContainer.getCharactersUseCase
        )
    }

    val viewModel: CharactersViewModel =
        viewModel(factory = factory)

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    CharactersScreen(
        uiState = uiState,
        onRetry = { viewModel.loadCharacters() },
        onNextPage = viewModel::loadNextPage
    )
}