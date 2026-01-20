package com.yamazaki.recipebookapp.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class Ingredient(
    val name: String,
    val measure: String
)
