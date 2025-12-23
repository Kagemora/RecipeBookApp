package com.yamazaki.recipebookapp.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipeDetailListDto(
    @SerialName("meals")
    val recipes: List<RecipeDetailDto> = listOf()
)