package com.yamazaki.recipebookapp.data.remote

import com.yamazaki.recipebookapp.data.remote.dto.CategoryListDto
import com.yamazaki.recipebookapp.data.remote.dto.RecipeDetailListDto
import com.yamazaki.recipebookapp.data.remote.dto.RecipePreviewListDto
import retrofit2.http.GET
import retrofit2.http.Query

//апи всегда массив возвращает, даже если элемент 1
interface RecipeBookApiService {

    //Поиск по названию
    @GET("search.php")
    suspend fun searchRecipes(
        @Query("s") query: String
    ): RecipePreviewListDto

    //Детали по id
    @GET("lookup.php")
    suspend fun getRecipeById(
        @Query("i") id: String
    ): RecipeDetailListDto

    //Случайный рецепт
    @GET("random.php")
    suspend fun getRandomRecipe(): RecipeDetailListDto

    //Все категории
    @GET("categories.php")
    suspend fun getCategories(): CategoryListDto

    //Рецепты по категории
    @GET("filter.php")
    suspend fun getRecipesByCategory(
        @Query("c") category: String
    ): RecipePreviewListDto

}