package com.example.shared.data.database.network

import androidx.room.Room
import com.example.shared.data.database.CookBookDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import platform.Foundation.NSHomeDirectory

fun getPeopleDatabase(): CookBookDatabase {
    val dbFile = NSHomeDirectory() + "/cookBook_db"
    return Room.databaseBuilder<CookBookDatabase>(
        name = dbFile,
        factory = { CookBookDatabase::class.instanceiateImpl()}
    )
        .setDriver(BundledSQLiteDriver())
        .build()

}