package com.example.shared.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shared.data.model.FoodRecipe
import com.example.shared.util.Constants.Companion.RECIPES_TABLE

@Entity(tableName = RECIPES_TABLE)
class RecipesEntity(
    @PrimaryKey(autoGenerate = false)
    var id: Int = 0,
    var foodRecipe: FoodRecipe
)