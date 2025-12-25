package com.yamazaki.recipebookapp.domain.repository

import com.yamazaki.recipebookapp.domain.entity.Category
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import kotlinx.coroutines.flow.Flow

interface RecipeBookRepository {

    suspend fun searchRecipes(query: String): List<RecipePreview>

    suspend fun getRecipeById(id: String): Recipe?

    suspend fun getRandomRecipe(): Recipe?

    suspend fun getCategories(): List<Category>

    suspend fun getRecipesByCategory(category: String): List<RecipePreview>

    suspend fun addToFavorites(recipe: Recipe)

    suspend fun removeFromFavorites(id: String)

    fun getFavoriteRecipes(): Flow<List<Recipe>>

}