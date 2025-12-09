package com.example.moneymemory.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "persons")
data class Person(
    @PrimaryKey(autoGenerate = true) val personId: Int = 0,
    val name: String,
    val phone: String? = null,
    val relation: String = "Friend",
    val note: String? = null
)
