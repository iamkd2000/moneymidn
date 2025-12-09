package com.example.moneymemory.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "udhaar")
data class Udhaar(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val personId: Int,
    val amount: Double,
    val type: String,
    val timestamp: Long,
    val paymentMethod: String = "Cash",
    val note: String? = null
)
