package com.yamazaki.recipebookapp.data.mapper

import com.yamazaki.recipebookapp.data.local.RecipeEntity
import com.yamazaki.recipebookapp.domain.entity.Ingredient
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import kotlinx.serialization.json.Json

fun RecipeEntity.toModel(): Recipe {
    return Recipe(
        id = id,
        title = title,
        imageUrl = imageUrl,
        category = category,
        area = area,
        instructions = instructions,
        ingredients = Json.decodeFromString<List<Ingredient>>(ingredients)
    )
}

fun List<RecipeEntity>.toModels(): List<RecipePreview> {
    return map {
        RecipePreview(
            id = it.id,
            title = it.title,
            imageUrl = it.imageUrl
        )
    }
}

fun Recipe.toEntity(): RecipeEntity {
    return RecipeEntity(
        id = id,
        title = title,
        imageUrl = imageUrl,
        category = category,
        area = area,
        instructions = instructions,
        ingredients = Json.encodeToString(ingredients)
    )
}