package com.yamazaki.recipebookapp.data.repository

import com.yamazaki.recipebookapp.data.mapper.toModel
import com.yamazaki.recipebookapp.data.remote.RecipeBookApiService
import com.yamazaki.recipebookapp.domain.entity.Category
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RecipeBookRepositoryImpl @Inject constructor(
    private val recipeBookApiService: RecipeBookApiService
) : RecipeBookRepository {
    override suspend fun searchRecipes(query: String): List<RecipePreview> {
        return recipeBookApiService.searchRecipes(query).recipes
            .map { it.toModel() }
    }

    override suspend fun getRecipeById(id: String): Recipe? {
        return recipeBookApiService.getRecipeById(id).recipes
            .firstOrNull()
            ?.toModel()
    }

    override suspend fun getRandomRecipe(): Recipe? {
        return recipeBookApiService.getRandomRecipe().recipes
            .firstOrNull()
            ?.toModel()
    }

    override suspend fun getCategories(): List<Category> {
        return recipeBookApiService.getCategories().categories
            .map { it.toModel() }
    }

    override suspend fun getRecipesByCategory(category: String): List<RecipePreview> {
        return recipeBookApiService.getRecipesByCategory(category).recipes
            .map { it.toModel() }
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