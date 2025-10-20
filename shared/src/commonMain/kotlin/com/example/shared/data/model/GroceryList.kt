package com.example.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Grocery(
    @SerialName("recipeDetails")
    val recipeDetails: RecipeDetails,
    @SerialName("current")
    val current: Int,
    @SerialName("total")
    val total: Int,
    @SerialName("date")
    val date: String
)