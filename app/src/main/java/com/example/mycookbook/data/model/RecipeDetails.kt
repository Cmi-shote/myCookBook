package com.example.mycookbook.data.model

import android.os.Parcelable
import com.example.mycookbook.data.database.entities.RecipesEntity
import kotlinx.parcelize.Parcelize
import kotlinx.parcelize.RawValue
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class RecipeDetails(
    @SerialName("id")
    val recipeId: Int,
    @SerialName("aggregateLikes")
    val aggregateLikes: Int?,
    @SerialName("cheap")
    val cheap: Boolean,
    @SerialName("dairyFree")
    val dairyFree: Boolean,
    @SerialName("extendedIngredients")
    val extendedIngredients: @RawValue List<ExtendedIngredient>,
    @SerialName("glutenFree")
    val glutenFree: Boolean,
    @SerialName("image")
    val image: String,
    @SerialName("readyInMinutes")
    val readyInMinutes: Int,
    @SerialName("cookingMinutes")
    val cookingMinutes: Int?,
    @SerialName("sourceName")
    val sourceName: String?,
    @SerialName("sourceUrl")
    val sourceUrl: String,
    @SerialName("summary")
    val summary: String,
    @SerialName("title")
    val title: String,
    @SerialName("vegan")
    val vegan: Boolean,
    @SerialName("vegetarian")
    val vegetarian: Boolean,
    @SerialName("veryHealthy")
    val veryHealthy: Boolean,
    @SerialName("spoonacularScore")
    val spoonacularScore: Float,
    @SerialName("dishTypes")
    val dishTypes: List<String>,
    @SerialName("servings")
    val servings: Int
) : Parcelable


data class Direction(
    val step: Int,
    val description: String,
    val totalSteps: Int
)

fun String.toDirectionList(): List<Direction> {
    val directions = this.split(".")
        .map { it.trim() }         // Trim spaces around each step
        .filter { it.isNotEmpty() } // Remove empty directions

    return directions.mapIndexed { index, description ->
        Direction(index + 1, description, directions.size)
    }
}

fun RecipesEntity.toFoodRecipe(): FoodRecipe {
    return this.foodRecipe
}