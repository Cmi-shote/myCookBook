package com.example.shared.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shared.data.model.RecipeDetails
import com.example.shared.util.Constants.Companion.FAVORITE_RECIPES_TABLE

@Entity(tableName = FAVORITE_RECIPES_TABLE)
class FavoritesEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var result: RecipeDetails
)