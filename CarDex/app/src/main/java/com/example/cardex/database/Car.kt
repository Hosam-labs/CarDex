package com.example.cardex.database

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity
    (
    tableName = "Cars",
    indices = [Index(
        value = ["modelId"],
        unique = true
    )]
)
data class Car(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val modelId: String
)
