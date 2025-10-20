package com.example.shared.data.database

import com.example.shared.data.LocalDataSource

class Repository(
    remoteDataSource: RemoteDataSource,
    localDataSource: LocalDataSource
) {

    val remote = remoteDataSource
    val local = localDataSource

}