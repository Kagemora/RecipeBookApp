package com.yamazaki.recipebookapp.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CategoryDto(

    @SerialName("strCategory")
    val name: String = "",
    @SerialName("strCategoryDescription")
    val description: String = "",
    @SerialName("strCategoryThumb")
    val imageUrl: String = ""
)