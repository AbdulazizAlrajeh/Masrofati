package com.abdulaziz.masrofati.domain.repository

import com.abdulaziz.masrofati.domain.model.Expense
import kotlinx.coroutines.flow.Flow
import java.time.Instant

interface ExpenseRepository {
    fun observeExpenses(from: Instant, to: Instant): Flow<List<Expense>>
    fun observeExpense(id: Long): Flow<Expense?>
    suspend fun updateExpenseCategory(expenseId: Long, categoryId: Long)
}