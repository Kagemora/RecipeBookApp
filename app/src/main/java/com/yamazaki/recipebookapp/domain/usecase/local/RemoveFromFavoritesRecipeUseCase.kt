package com.yamazaki.recipebookapp.domain.usecase.local

import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import javax.inject.Inject

class RemoveFromFavoritesRecipeUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    suspend operator fun invoke(id: String) = repository.removeFromFavorites(id)

}