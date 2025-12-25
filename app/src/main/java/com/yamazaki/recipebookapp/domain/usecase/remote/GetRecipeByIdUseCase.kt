package com.yamazaki.recipebookapp.domain.usecase.remote

import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import javax.inject.Inject

class GetRecipeByIdUseCase @Inject constructor(
    private val repository: RecipeBookRepository
) {

    suspend operator fun invoke(id: String): Recipe? {
        return repository.getRecipeById(id)
    }

}