package com.yamazaki.recipebookapp.presentation.favourites

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavouritesScreen(
    modifier: Modifier = Modifier,
    onNavigateToRecipeDetails: (String) -> Unit,
    onNavigateToSearch: () -> Unit,
    viewModel: FavouritesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Избранное",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { paddingValues ->
        when (val currentState = state) {
            FavoritesState.Loading -> {
                FavouritesLoadingContent()
            }

            FavoritesState.Empty -> {
                FavouritesEmptyContent(
                    onNavigateToSearch = onNavigateToSearch
                )
            }

            is FavoritesState.Success -> {
                FavouritesSuccessContent(
                    paddingValues = paddingValues,
                    recipes = currentState.recipes,
                    onRecipeClick = onNavigateToRecipeDetails
                )
            }

        }
    }
}