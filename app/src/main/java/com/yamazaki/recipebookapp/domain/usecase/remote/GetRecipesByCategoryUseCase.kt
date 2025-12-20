package com.yamazaki.recipebookapp.domain.usecase.remote

import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import javax.inject.Inject

class GetRecipesByCategoryUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    suspend operator fun invoke(category: String) = repository.getRecipesByCategory(category)

}