@file:OptIn(ExperimentalMaterial3Api::class)

package com.yamazaki.recipebookapp.presentation.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.yamazaki.recipebookapp.presentation.navigation.RecipeSource

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    onNavigateToSettings: () -> Unit,
    onNavigateToRecipeDetail: (String, RecipeSource) -> Unit,
    viewModel: SearchViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    when (val currentState = state) {
                        is SearchState.Content -> {
                            SearchTextField(
                                value = currentState.searchQuery,
                                onValueChange = {
                                    viewModel.processCommand(SearchCommand.InputSearchQuery(it))
                                },
                                onClear = {
                                    viewModel.processCommand(SearchCommand.ClearSearch)
                                },
                                isClearVisible = currentState.isClearButtonVisible
                            )
                        }

                        else -> {

                        }
                    }
                },
                actions = {
                    when (state) {
                        is SearchState.Content -> {
                            IconButton(
                                modifier = modifier
                                    .clip(CircleShape),
                                onClick = {
                                    onNavigateToSettings()
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Settings,
                                    contentDescription = "Настройки"
                                )
                            }
                        }

                        else -> {}
                    }

                }
            )
        }
    ) { innerPadding ->

        when (val currentState = state) {
            SearchState.Initial -> {
                // Пустой экран при инициализации
            }

            SearchState.Loading -> {
                LoadingScreen()
            }

            is SearchState.Content -> {
                SearchScreenContent(
                    innerPadding = innerPadding,
                    contentState = currentState,
                    onRefreshRandom = { viewModel.processCommand(SearchCommand.RefreshRandomRecipe) },
                    onCategoryClick = { category ->
                        viewModel.processCommand(SearchCommand.SelectCategory(category))
                    },
                    onRecipeClick = onNavigateToRecipeDetail
                )
            }
        }

    }
}

@Composable
fun SearchScreenContent(
    modifier: Modifier = Modifier,
    innerPadding: PaddingValues,
    contentState: SearchState.Content,
    onRefreshRandom: () -> Unit,
    onCategoryClick: (String) -> Unit,
    onRecipeClick: (String, RecipeSource) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(innerPadding),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        contentState.randomRecipe?.let { recipe ->
            item {
                RandomRecipeSection(
                    randomRecipe = recipe,
                    onClickRefresh = onRefreshRandom,
                    onClickRecipe = {
                        onRecipeClick(recipe.id, RecipeSource.RANDOM)
                    }
                )
            }
        }

        item {
            SearchCategorySection(
                categories = contentState.categories,
                selectedCategory = contentState.selectedCategory,
                onCategoryClick = onCategoryClick
            )
        }

        when {
            contentState.shouldShowSearchResults -> {
                items(
                    items = contentState.searchResults,
                    key = { it.id }
                ) { recipe ->
                    SearchRecipePreviewCard(
                        recipe = recipe,
                        onClick = { onRecipeClick(recipe.id, RecipeSource.SEARCH) }
                    )
                }
            }

            contentState.shouldShowCategoryResults -> {
                items(
                    items = contentState.categoryRecipes,
                    key = { it.id }
                ) { recipe ->
                    SearchRecipePreviewCard(
                        recipe = recipe,
                        onClick = { onRecipeClick(recipe.id, RecipeSource.CATEGORY) }
                    )
                }
            }
        }
    }
}

@Composable
private fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}