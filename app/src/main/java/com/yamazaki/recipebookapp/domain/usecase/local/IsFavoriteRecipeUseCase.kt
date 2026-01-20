package com.yamazaki.recipebookapp.domain.usecase.local

import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class IsFavoriteRecipeUseCase @Inject constructor(
    private val recipeBookRepository: RecipeBookRepository
) {

    operator fun invoke(id: String): Flow<Boolean> {
        return recipeBookRepository.isFavourite(id)
    }
}