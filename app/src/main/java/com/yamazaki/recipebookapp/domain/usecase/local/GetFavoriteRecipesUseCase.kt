package com.yamazaki.recipebookapp.domain.usecase.local

import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteRecipesUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    operator fun invoke(): Flow<List<RecipePreview>> = repository.getFavoriteRecipes()

}