package com.example.shared.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.shared.data.model.Grocery
import com.example.shared.util.Constants.Companion.GROCERY_TABLE

@Entity(tableName = GROCERY_TABLE)
class GroceryEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    var result: Grocery
)