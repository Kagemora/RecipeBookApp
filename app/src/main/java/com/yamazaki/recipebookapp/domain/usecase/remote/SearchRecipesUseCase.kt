package com.yamazaki.recipebookapp.domain.usecase.remote

import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import javax.inject.Inject

class SearchRecipesUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    suspend operator fun invoke(query: String) = repository.searchRecipes(query)

}