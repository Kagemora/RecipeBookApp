package com.yamazaki.recipebookapp.presentation.favourites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.domain.usecase.local.GetFavoriteRecipesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class FavouritesViewModel @Inject constructor(
    private val getFavoriteRecipesUseCase: GetFavoriteRecipesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow<FavoritesState>(FavoritesState.Loading)
    val state = _state.asStateFlow()

    init {
        observeFavorites()
    }

    private fun observeFavorites() {
        getFavoriteRecipesUseCase()
            .onEach { recipes ->
                _state.update {
                    if (recipes.isEmpty()) {
                        FavoritesState.Empty
                    } else {
                        FavoritesState.Success(recipes)
                    }
                }
            }
            .launchIn(viewModelScope)
    }
}

sealed interface FavoritesState {
    data object Loading : FavoritesState
    data object Empty : FavoritesState
    data class Success(val recipes: List<RecipePreview>) : FavoritesState
}