package com.yamazaki.recipebookapp.data.repository

import com.yamazaki.recipebookapp.data.local.RecipeDao
import com.yamazaki.recipebookapp.data.mapper.toEntity
import com.yamazaki.recipebookapp.data.mapper.toModel
import com.yamazaki.recipebookapp.data.mapper.toModels
import com.yamazaki.recipebookapp.data.remote.RecipeBookApiService
import com.yamazaki.recipebookapp.domain.entity.Category
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.domain.repository.RecipeBookRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RecipeBookRepositoryImpl @Inject constructor(
    private val recipeBookApiService: RecipeBookApiService,
    private val recipeDao: RecipeDao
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
        recipeDao.insertFavoriteRecipe(recipe.toEntity())
    }

    override suspend fun removeFromFavorites(id: String) {
        recipeDao.deleteFavoriteRecipe(id)
    }

    override suspend fun getFavoriteRecipeById(id: String): Recipe? {
        return recipeDao.getRecipeById(id)?.toModel()
    }

    override fun getFavoriteRecipes(): Flow<List<RecipePreview>> {
        return recipeDao.getAllFavoriteRecipes().map {
            it.toModels()
        }
    }

    override fun isFavourite(id: String): Flow<Boolean> {
        return recipeDao.isFavorite(id)
    }
}