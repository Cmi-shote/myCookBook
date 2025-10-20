package com.example.shared.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.shared.data.database.entities.FavoritesEntity
import com.example.shared.data.database.entities.GroceryEntity
import com.example.shared.data.database.entities.RecipesEntity

@Database(
    entities = [RecipesEntity::class, FavoritesEntity::class, GroceryEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(RoomConverters::class)
abstract class CookBookDatabase: RoomDatabase() {
    abstract fun recipesDao(): RecipesDao
}