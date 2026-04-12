@file:OptIn(ExperimentalMaterial3Api::class)

package com.yamazaki.recipebookapp.presentation.recipedetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.presentation.navigation.RecipeSource


@Composable
fun RecipeDetailsScreen(
    recipeId: String,
    onNavigateBack: () -> Unit,
    source: RecipeSource,
    viewModel: RecipeDetailsViewModel = hiltViewModel(
        creationCallback = { factory: RecipeDetailsViewModel.Factory ->
            factory.created(recipeId,source)
        }
    )
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            RecipeDetailsTopBar(
                onNavigateBack = onNavigateBack
            )
        },
        floatingActionButton = {
            if (state is RecipeDetailsState.Content) {
                val contentState = state as RecipeDetailsState.Content
                FavoriteFab(
                    isFavorite = contentState.isFavourite,
                    onClick = { viewModel.toggleFavourite() }
                )
            }
        }
    ) { paddingValues ->
        when (val currentState = state) {
            RecipeDetailsState.Loading -> {
                LoadingContent()
            }

            is RecipeDetailsState.Content -> {
                RecipeContent(
                    recipe = currentState.recipe,
                    paddingValues = paddingValues
                )
            }
        }
    }
}

@Composable
private fun RecipeContent(
    recipe: Recipe,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {
            RecipeHeader(recipe = recipe)
        }

        item {
            RecipeMetadataCard(
                category = recipe.category,
                area = recipe.area
            )
        }

        item {
            IngredientsSection(ingredients = recipe.ingredients)
        }

        item {
            InstructionsSection(instructions = recipe.instructions)
        }

        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}