package com.example.mycookbook.di

import com.example.mycookbook.data.database.RemoteDataSource
import com.example.mycookbook.data.database.network.HttpClientFactory
import io.ktor.client.engine.cio.CIO
import org.koin.dsl.module

val networkModule = module {
    single { //provide those dependencies that we want to inject
        HttpClientFactory.create(CIO.create())
    }

    single {
        RemoteDataSource(get())
    }
}