package com.yamazaki.recipebookapp.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipePreviewDto(
    @SerialName("idMeal")
    val id: String = "",
    @SerialName("strMeal")
    val title: String = "",
    @SerialName("strMealThumb")
    val imageUrl: String = ""
)