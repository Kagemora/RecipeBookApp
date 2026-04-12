package com.yamazaki.recipebookapp.presentation.recipedetails

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.usecase.local.AddToFavoritesRecipeUseCase
import com.yamazaki.recipebookapp.domain.usecase.local.GetFavoriteRecipeByIdUseCase
import com.yamazaki.recipebookapp.domain.usecase.local.IsFavoriteRecipeUseCase
import com.yamazaki.recipebookapp.domain.usecase.local.RemoveFromFavoritesRecipeUseCase
import com.yamazaki.recipebookapp.domain.usecase.remote.GetRecipeByIdUseCase
import com.yamazaki.recipebookapp.presentation.navigation.RecipeSource
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = RecipeDetailsViewModel.Factory::class)
class RecipeDetailsViewModel @AssistedInject constructor(
    private val getRecipeByIdUseCase: GetRecipeByIdUseCase,
    private val getFavoriteRecipeByIdUseCase: GetFavoriteRecipeByIdUseCase,
    private val addToFavoritesRecipeUseCase: AddToFavoritesRecipeUseCase,
    private val removeFromFavoritesRecipeUseCase: RemoveFromFavoritesRecipeUseCase,
    private val isFavoriteRecipeUseCase: IsFavoriteRecipeUseCase,
    @Assisted(RECIPE_ID_KEY) private val recipeId: String,
    @Assisted(SOURCE_KEY) private val source: RecipeSource
) : ViewModel() {

    private val _recipeState = MutableStateFlow<Recipe?>(null)
    private val _isFavouriteState = isFavoriteRecipeUseCase(recipeId)

    val state = combine(_recipeState, _isFavouriteState) { recipe, isFavourite ->
        if (recipe == null) {
            RecipeDetailsState.Loading
        } else {
            RecipeDetailsState.Content(recipe = recipe, isFavourite = isFavourite)
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = RecipeDetailsState.Loading
    )

    init {
        loadRecipe()
    }

    private fun loadRecipe() {
        viewModelScope.launch {
            val recipe = when (source) {
                RecipeSource.FAVORITES -> {
                    getFavoriteRecipeByIdUseCase(recipeId)
                }
                else -> {
                    getFavoriteRecipeByIdUseCase(recipeId)
                        ?: getRecipeByIdUseCase(recipeId)
                }
            }
            _recipeState.update { recipe }
        }
    }

    fun toggleFavourite() {
        val currentState = state.value
        if (currentState !is RecipeDetailsState.Content) return

        viewModelScope.launch {
            if (currentState.isFavourite) {
                removeFromFavoritesRecipeUseCase(currentState.recipe.id)
            } else {
                addToFavoritesRecipeUseCase(currentState.recipe)
            }
        }
    }

    companion object {
        const val RECIPE_ID_KEY = "recipeId"
        const val SOURCE_KEY = "source"  // ← добавляем
    }

    @AssistedFactory
    interface Factory {
        fun created(
            @Assisted(RECIPE_ID_KEY) recipeId: String,
            @Assisted(SOURCE_KEY) source: RecipeSource  // ← добавляем
        ): RecipeDetailsViewModel
    }
}

sealed interface RecipeDetailsState {
    data object Loading : RecipeDetailsState
    data class Content(
        val recipe: Recipe,
        val isFavourite: Boolean
    ) : RecipeDetailsState
}


