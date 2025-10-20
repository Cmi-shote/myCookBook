package com.example.shared.di

import com.example.shared.data.DataStoreRepository
import com.example.shared.data.LocalDataSource
import com.example.shared.data.database.RemoteDataSource
import com.example.shared.data.database.Repository
import com.example.shared.data.database.network.createHttpClient
import com.example.shared.data.database.network.getHttpClient
import com.example.shared.recipes.RecipesViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

expect val platformModule: Module

val sharedModule = module {
    // global singleton instances
    single { createHttpClient(getHttpClient()) }
    single { RemoteDataSource(get()) }
    viewModelOf(::RecipesViewModel)
    single { DataStoreRepository(get()) }
    single { LocalDataSource(get()) }
    single { Repository(get(), get()) }
}