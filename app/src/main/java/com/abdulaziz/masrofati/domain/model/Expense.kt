package com.abdulaziz.masrofati.domain.model

import java.time.Instant

data class Expense(
    val id: Long,
    val amountInHalalas: Long,
    val occurredAt: Instant,
    val merchant: String,
    val categoryId: Long
)
