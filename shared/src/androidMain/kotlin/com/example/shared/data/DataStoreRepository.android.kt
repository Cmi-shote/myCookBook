package com.example.shared.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.shared.data.model.MealAndDietType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore by preferencesDataStore("cookbook_preferences")

actual class PlatformPreferences(private val context: Context) {

    private object Keys {
        val selectedMealType = stringPreferencesKey("selectedMealType")
        val selectedMealTypeId = intPreferencesKey("selectedMealTypeId")
        val selectedDietType = stringPreferencesKey("selectedDietType")
        val selectedDietTypeId = intPreferencesKey("selectedDietTypeId")
        val backOnline = booleanPreferencesKey("backOnline")
    }

    private val dataStore = context.dataStore

    actual suspend fun saveMealAndDietType(
        mealType: String,
        mealTypeId: Int,
        dietType: String,
        dietTypeId: Int
    ) {
        dataStore.edit { prefs ->
            prefs[Keys.selectedMealType] = mealType
            prefs[Keys.selectedMealTypeId] = mealTypeId
            prefs[Keys.selectedDietType] = dietType
            prefs[Keys.selectedDietTypeId] = dietTypeId
        }
    }

    actual suspend fun saveBackOnline(backOnline: Boolean) {
        dataStore.edit { prefs -> prefs[Keys.backOnline] = backOnline }
    }

    actual fun readMealAndDietType(): Flow<MealAndDietType> =
        dataStore.data
            .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
            .map { prefs ->
                MealAndDietType(
                    prefs[Keys.selectedMealType] ?: "main course",
                    prefs[Keys.selectedMealTypeId] ?: 0,
                    prefs[Keys.selectedDietType] ?: "balanced",
                    prefs[Keys.selectedDietTypeId] ?: 0
                )
            }

    actual fun readBackOnline(): Flow<Boolean> =
        dataStore.data
            .catch { if (it is IOException) emit(emptyPreferences()) else throw it }
            .map { prefs -> prefs[Keys.backOnline] ?: false }
}