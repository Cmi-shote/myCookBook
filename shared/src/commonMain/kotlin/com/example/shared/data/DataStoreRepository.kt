package com.example.shared.data

import com.example.shared.data.model.MealAndDietType
import kotlinx.coroutines.flow.Flow

expect class PlatformPreferences {
    suspend fun saveMealAndDietType(
        mealType: String,
        mealTypeId: Int,
        dietType: String,
        dietTypeId: Int
    )
    suspend fun saveBackOnline(backOnline: Boolean)
    fun readMealAndDietType(): Flow<MealAndDietType>
    fun readBackOnline(): Flow<Boolean>
}

class DataStoreRepository(private val preferences: PlatformPreferences) {

    suspend fun saveMealAndDietType(
        mealType: String,
        mealTypeId: Int,
        dietType: String,
        dietTypeId: Int
    ) = preferences.saveMealAndDietType(mealType, mealTypeId, dietType, dietTypeId)

    suspend fun saveBackOnline(backOnline: Boolean) =
        preferences.saveBackOnline(backOnline)

    val readMealAndDietType: Flow<MealAndDietType> = preferences.readMealAndDietType()
    val readBackOnline: Flow<Boolean> = preferences.readBackOnline()
}