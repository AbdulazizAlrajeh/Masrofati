package com.abdulaziz.masrofati.data.local.dao

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query
import com.abdulaziz.masrofati.data.local.entity.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses WHERE occurredAtMillis >= :fromMillis AND occurredAtMillis < :toMillis ORDER BY occurredAtMillis DESC")
    fun observeExpenses(fromMillis: Long, toMillis: Long): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE id = :id")
    fun observeExpense(id: Long): Flow<ExpenseEntity?>

    @Query("UPDATE expenses SET categoryId = :categoryId WHERE id = :expenseId")
    suspend fun updateExpenseCategory(expenseId: Long, categoryId: Long)

    @Insert
    suspend fun insertAll(expenses: List<ExpenseEntity>)
}