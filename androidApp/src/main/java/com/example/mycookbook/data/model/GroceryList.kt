package com.example.mycookbook.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Parcelize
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
) : Parcelable