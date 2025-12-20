package com.yamazaki.recipebookapp.domain.usecase.remote

import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import javax.inject.Inject

class GetRecipeByIdUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    suspend operator fun invoke(id: String) = repository.getRecipeById(id)

}