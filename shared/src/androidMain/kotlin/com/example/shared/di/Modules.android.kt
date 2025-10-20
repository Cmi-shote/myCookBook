package com.example.shared.di

import com.example.shared.data.PlatformPreferences
import com.example.shared.data.database.network.getPeopleDatabase
import com.example.shared.util.NetworkChecker
import com.example.shared.util.UserPreferences
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual val platformModule = module {
    single {
        getPeopleDatabase(androidContext())
    }
    single {
        PlatformPreferences(androidContext())
    }
    single<UserPreferences> { UserPreferences(androidContext()) }
    single { NetworkChecker(androidContext()) }
}