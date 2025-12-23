package com.yamazaki.recipebookapp.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipePreviewListDto(
    @SerialName("meals")
    val recipes: List<RecipePreviewDto> = listOf()
)