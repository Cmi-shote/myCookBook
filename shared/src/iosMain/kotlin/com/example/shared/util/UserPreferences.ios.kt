package com.example.shared.util

import platform.Foundation.NSUserDefaults

actual class UserPreferences {
    private val defaults = NSUserDefaults.standardUserDefaults
    private val ONBOARDING_KEY = "onboarding_seen"

    actual suspend fun setOnboardingSeen(seen: Boolean) {
        defaults.setBool(seen, forKey = ONBOARDING_KEY)
        defaults.synchronize()
    }

    actual suspend fun isOnboardingSeen(): Boolean {
        return defaults.boolForKey(ONBOARDING_KEY)
    }
}
