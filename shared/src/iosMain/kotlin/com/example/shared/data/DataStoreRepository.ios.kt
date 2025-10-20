package com.example.shared.data

import com.example.shared.data.model.MealAndDietType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import platform.Foundation.NSUserDefaults

actual class PlatformPreferences {

    private val defaults = NSUserDefaults.standardUserDefaults

    private val mealFlow = MutableStateFlow(
        MealAndDietType(
            defaults.stringForKey("selectedMealType") ?: "main course",
            defaults.integerForKey("selectedMealTypeId").toInt(),
            defaults.stringForKey("selectedDietType") ?: "balanced",
            defaults.integerForKey("selectedDietTypeId").toInt()
        )
    )
    private val backOnlineFlow = MutableStateFlow(defaults.boolForKey("backOnline"))

    actual suspend fun saveMealAndDietType(
        mealType: String,
        mealTypeId: Int,
        dietType: String,
        dietTypeId: Int
    ) {
        defaults.setObject(mealType, forKey = "selectedMealType")
        defaults.setInteger(mealTypeId.toLong(), forKey = "selectedMealTypeId")
        defaults.setObject(dietType, forKey = "selectedDietType")
        defaults.setInteger(dietTypeId.toLong(), forKey = "selectedDietTypeId")
        mealFlow.value = MealAndDietType(mealType, mealTypeId, dietType, dietTypeId)
    }

    actual suspend fun saveBackOnline(backOnline: Boolean) {
        defaults.setBool(backOnline, forKey = "backOnline")
        backOnlineFlow.value = backOnline
    }

    actual fun readMealAndDietType(): Flow<MealAndDietType> = mealFlow.asStateFlow()
    actual fun readBackOnline(): Flow<Boolean> = backOnlineFlow.asStateFlow()
}
