package com.yamazaki.recipebookapp.data.repository

import com.yamazaki.recipebookapp.domain.entity.Category
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RecipeBookRepositoryImpl @Inject constructor(

) : RecipeBookRepository {
    override suspend fun searchRecipes(query: String): List<RecipePreview> {
        TODO("Not yet implemented")
    }

    override suspend fun getRecipeById(id: String): Recipe {
        TODO("Not yet implemented")
    }

    override suspend fun getRandomRecipe(): Recipe {
        TODO("Not yet implemented")
    }

    override suspend fun getCategories(): List<Category> {
        TODO("Not yet implemented")
    }

    override suspend fun getRecipesByCategory(category: String): List<RecipePreview> {
        TODO("Not yet implemented")
    }

    override suspend fun addToFavorites(recipe: Recipe) {
        TODO("Not yet implemented")
    }

    override suspend fun removeFromFavorites(id: String) {
        TODO("Not yet implemented")
    }

    override fun getFavoriteRecipes(): Flow<List<Recipe>> {
        TODO("Not yet implemented")
    }
}