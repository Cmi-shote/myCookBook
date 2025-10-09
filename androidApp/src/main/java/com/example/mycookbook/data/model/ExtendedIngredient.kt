package com.example.mycookbook.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class ExtendedIngredient(
    @SerialName("amount")
    val amount: Double,
    @SerialName("consistency")
    val consistency: String,
    @SerialName("image")
    val image: String,
    @SerialName("name")
    val name: String,
    @SerialName("original")
    val original: String,
    @SerialName("unit")
    val unit: String,
    var checked: Boolean = false
): Parcelable