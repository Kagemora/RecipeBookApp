package com.yamazaki.recipebookapp.domain.usecase.local

import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import javax.inject.Inject

class AddToFavoritesRecipeUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    suspend operator fun invoke(recipe: Recipe) = repository.addToFavorites(recipe)

}