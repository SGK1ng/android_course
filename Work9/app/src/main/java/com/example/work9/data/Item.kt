package com.example.work9.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// Одна запись в таблице товаров.
@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val price: Double,
    val quantity: Int
)
