package com.example.shared.data.database.network

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.shared.data.database.CookBookDatabase

fun getPeopleDatabase(context: Context): CookBookDatabase {
    val dbFile = context.getDatabasePath("cookBook_db")
    return Room.databaseBuilder<CookBookDatabase>(
        context = context,
        name = dbFile.absolutePath
    )
        .setDriver(BundledSQLiteDriver())
        .build()
}