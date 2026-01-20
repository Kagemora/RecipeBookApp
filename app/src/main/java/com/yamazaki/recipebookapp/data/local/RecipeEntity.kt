package com.yamazaki.recipebookapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_recipes")
data class RecipeEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val imageUrl: String?,
    val category: String,
    val area: String,
    val instructions: String,
    val ingredients: String
)
