package com.example.shared.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private const val USER_PREFERENCES_NAME = "user_preferences"
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = USER_PREFERENCES_NAME)

// actual class - Android needs Context in constructor
actual class UserPreferences(private val context: Context) {

    private val ONBOARDING_KEY = booleanPreferencesKey("onboarding_seen")

    actual suspend fun setOnboardingSeen(seen: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[ONBOARDING_KEY] = seen
        }
    }

    actual suspend fun isOnboardingSeen(): Boolean {
        return context.dataStore.data.map { preferences ->
            preferences[ONBOARDING_KEY] ?: false
        }.first()
    }
}