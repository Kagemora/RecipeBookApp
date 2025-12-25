package com.yamazaki.recipebookapp.data.mapper

import com.yamazaki.recipebookapp.data.remote.dto.CategoryDto
import com.yamazaki.recipebookapp.data.remote.dto.RecipeDetailDto
import com.yamazaki.recipebookapp.data.remote.dto.RecipePreviewDto
import com.yamazaki.recipebookapp.domain.entity.Category
import com.yamazaki.recipebookapp.domain.entity.Ingredient
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview

fun RecipePreviewDto.toModel(): RecipePreview {
    return RecipePreview(
        id = id,
        title = title,
        imageUrl = imageUrl
    )
}

private fun RecipeDetailDto.extractIngredients(): List<Ingredient> {
    val ingredientList = listOf(
        ing1 to mea1, ing2 to mea2, ing3 to mea3, ing4 to mea4, ing5 to mea5,
        ing6 to mea6, ing7 to mea7, ing8 to mea8, ing9 to mea9, ing10 to mea10,
        ing11 to mea11, ing12 to mea12, ing13 to mea13, ing14 to mea14, ing15 to mea15,
        ing16 to mea16, ing17 to mea17, ing18 to mea18, ing19 to mea19, ing20 to mea20
    )

    return ingredientList.mapNotNull { (ingredient, measure) ->
        ingredient?.takeIf { it.isNotBlank() }?.let {
            Ingredient(
                name = it.trim(),
                measure = measure?.trim().orEmpty()
            )
        }
    }
}

fun RecipeDetailDto.toModel(): Recipe {
    return Recipe(
        id = id,
        title = title,
        imageUrl = imageUrl,
        category = category,
        area = area,
        instructions = instructions,
        ingredients = extractIngredients()
    )
}


fun CategoryDto.toModel(): Category {
    return Category(
        name = name,
        imageUrl = imageUrl,
        description = description
    )
}