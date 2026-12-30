package com.abdulaziz.masrofati.data.local.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amountInHalalas: Long,
    val occurredAtMillis: Long,
    val merchant: String,
    val categoryId: Long
)
