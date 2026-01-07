@file:OptIn(ExperimentalMaterial3Api::class)

package com.yamazaki.recipebookapp.presentation.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun SearchScreen1(
    modifier: Modifier = Modifier,
    onNavigateToSettings: () -> Unit,
    onNavigateToRecipeDetail: (String) -> Unit,
    viewModel: SearchViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }


//    LaunchedEffect(Unit) {
//        viewModel.errorEvent.collect { message ->
//            snackbarHostState.showSnackbar(message)
//        }
//    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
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
        },
        bottomBar = {

        },
        snackbarHost = {
            SnackbarHost(snackbarHostState) { snackbarData ->
                Snackbar(
                    snackbarData = snackbarData,
                    containerColor = MaterialTheme.colorScheme.errorContainer,
                    contentColor = MaterialTheme.colorScheme.onErrorContainer,
                    actionColor = MaterialTheme.colorScheme.primary
                )
            }
        }
    ) { paddingValues ->

        when (val currentState = state) {
            SearchState.Initial -> {
                // Пустой экран при инициализации
            }

            SearchState.Loading -> {
                LoadingScreen()
            }

            is SearchState.Content -> {
                SearchScreenContent(
                    paddingValues = paddingValues,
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
    paddingValues: PaddingValues,
    contentState: SearchState.Content,
    onRefreshRandom: () -> Unit,
    onCategoryClick: (String) -> Unit,
    onRecipeClick: (String) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        contentState.randomRecipe?.let { recipe ->
            item {
                RandomRecipeSection(
                    randomRecipe = recipe,
                    onClickRefresh = onRefreshRandom,
                    onClickRecipe = {
                        onRecipeClick(recipe.id)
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
                        onClick = { onRecipeClick(recipe.id) }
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
                        onClick = { onRecipeClick(recipe.id) }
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




