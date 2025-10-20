package com.example.shared.util

expect class UserPreferences {
    suspend fun setOnboardingSeen(seen: Boolean)
    suspend fun isOnboardingSeen(): Boolean
}