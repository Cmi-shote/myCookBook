package com.example.mycookbook.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FoodRecipe(
    @SerialName("results")
    val results: List<RecipeDetails>
)