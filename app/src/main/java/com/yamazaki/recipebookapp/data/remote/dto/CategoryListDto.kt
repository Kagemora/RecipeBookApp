package com.yamazaki.recipebookapp.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoryListDto(

    @SerialName("categories")
    val categories: List<CategoryDto> = listOf()
)