package com.example.shared.data.database

import androidx.room.TypeConverter
import com.example.shared.data.model.FoodRecipe
import com.example.shared.data.model.RecipeDetails
import kotlinx.serialization.encodeToString
import androidx.room.ProvidedTypeConverter
import com.example.shared.data.database.entities.GroceryEntity
import com.example.shared.data.model.Grocery
import kotlinx.serialization.json.Json

@ProvidedTypeConverter
class RoomConverters {

    private val json = Json { ignoreUnknownKeys = true }

    // --- For FoodRecipe ---
    @TypeConverter
    fun fromFoodRecipe(foodRecipe: FoodRecipe): String {
        return json.encodeToString(foodRecipe)
    }

    @TypeConverter
    fun toFoodRecipe(jsonString: String): FoodRecipe {
        return json.decodeFromString(jsonString)
    }

    // --- For RecipeDetails (Favorites or Grocery entities likely store this) ---
    @TypeConverter
    fun fromRecipeDetails(recipeDetails: RecipeDetails): String {
        return json.encodeToString(recipeDetails)
    }

    @TypeConverter
    fun toRecipeDetails(jsonString: String): RecipeDetails {
        return json.decodeFromString(jsonString)
    }

    @TypeConverter
    fun fromGrocery(value: Grocery): String = Json.encodeToString(value)

    @TypeConverter
    fun toGrocery(value: String): Grocery = Json.decodeFromString(value)
}