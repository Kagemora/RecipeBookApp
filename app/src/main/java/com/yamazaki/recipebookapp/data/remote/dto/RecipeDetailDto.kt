package com.yamazaki.recipebookapp.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipeDetailDto(
    @SerialName("idMeal")
    val id: String,
    @SerialName("strMeal")
    val title: String,
    @SerialName("strMealThumb")
    val imageUrl: String?,
    @SerialName("strCategory")
    val category: String?,
    @SerialName("strArea")
    val area: String?,
    @SerialName("strInstructions")
    val instructions: String?,

    // Ингредиенты и меры (1–20)
    @SerialName("strIngredient1")
    val ing1: String? = null,
    @SerialName("strMeasure1")
    val mea1: String? = null,
    @SerialName("strIngredient2")
    val ing2: String? = null,
    @SerialName("strMeasure2")
    val mea2: String? = null,
    @SerialName("strIngredient3")
    val ing3: String? = null,
    @SerialName("strMeasure3")
    val mea3: String? = null,
    @SerialName("strIngredient4")
    val ing4: String? = null,
    @SerialName("strMeasure4")
    val mea4: String? = null,
    @SerialName("strIngredient5")
    val ing5: String? = null,
    @SerialName("strMeasure5")
    val mea5: String? = null,
    @SerialName("strIngredient6")
    val ing6: String? = null,
    @SerialName("strMeasure6")
    val mea6: String? = null,
    @SerialName("strIngredient7")
    val ing7: String? = null,
    @SerialName("strMeasure7")
    val mea7: String? = null,
    @SerialName("strIngredient8")
    val ing8: String? = null,
    @SerialName("strMeasure8")
    val mea8: String? = null,
    @SerialName("strIngredient9")
    val ing9: String? = null,
    @SerialName("strMeasure9")
    val mea9: String? = null,
    @SerialName("strIngredient10")
    val ing10: String? = null,
    @SerialName("strMeasure10")
    val mea10: String? = null,
    @SerialName("strIngredient11")
    val ing11: String? = null,
    @SerialName("strMeasure11")
    val mea11: String? = null,
    @SerialName("strIngredient12")
    val ing12: String? = null,
    @SerialName("strMeasure12")
    val mea12: String? = null,
    @SerialName("strIngredient13")
    val ing13: String? = null,
    @SerialName("strMeasure13")
    val mea13: String? = null,
    @SerialName("strIngredient14")
    val ing14: String? = null,
    @SerialName("strMeasure14")
    val mea14: String? = null,
    @SerialName("strIngredient15")
    val ing15: String? = null,
    @SerialName("strMeasure15")
    val mea15: String? = null,
    @SerialName("strIngredient16")
    val ing16: String? = null,
    @SerialName("strMeasure16")
    val mea16: String? = null,
    @SerialName("strIngredient17")
    val ing17: String? = null,
    @SerialName("strMeasure17")
    val mea17: String? = null,
    @SerialName("strIngredient18")
    val ing18: String? = null,
    @SerialName("strMeasure18")
    val mea18: String? = null,
    @SerialName("strIngredient19")
    val ing19: String? = null,
    @SerialName("strMeasure19")
    val mea19: String? = null,
    @SerialName("strIngredient20")
    val ing20: String? = null,
    @SerialName("strMeasure20")
    val mea20: String? = null
)