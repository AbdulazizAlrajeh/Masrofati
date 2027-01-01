package com.abdulaziz.masrofati.data.mapper

import com.abdulaziz.masrofati.data.local.entity.ExpenseEntity
import com.abdulaziz.masrofati.domain.model.Expense
import java.time.Instant

object ExpenseMapper {
    fun map(entity: ExpenseEntity): Expense {
        return Expense(
            id = entity.id,
            amountInHalalas = entity.amountInHalalas,
            occurredAt = Instant.ofEpochMilli(entity.occurredAtMillis),
            merchant = entity.merchant,
            categoryId = entity.categoryId
        )
    }
}