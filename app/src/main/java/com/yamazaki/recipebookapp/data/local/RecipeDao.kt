package com.yamazaki.recipebookapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {

    @Query("SELECT * FROM favorite_recipes ORDER BY title ASC")
    fun getAllFavoriteRecipes(): Flow<List<RecipeEntity>>

    @Query("SELECT * FROM favorite_recipes WHERE id = :id")
    suspend fun getRecipeById(id: String): RecipeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteRecipe(recipe: RecipeEntity)

    @Query("DELETE FROM favorite_recipes WHERE id = :id")
    suspend fun deleteFavoriteRecipe(id: String)

    @Query("""SELECT EXISTS(SELECT 1 FROM favorite_recipes WHERE id = :id)""")
    fun isFavorite(id: String): Flow<Boolean>
}