package com.abdulaziz.masrofati.data.repository

import com.abdulaziz.masrofati.data.local.dao.ExpenseDao
import com.abdulaziz.masrofati.data.mapper.ExpenseMapper
import com.abdulaziz.masrofati.domain.model.Expense
import com.abdulaziz.masrofati.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import javax.inject.Inject

class ExpenseRepositoryImpl @Inject constructor(
    private val expenseDao: ExpenseDao
): ExpenseRepository {
    override fun observeExpenses(
        from: Instant,
        to: Instant
    ): Flow<List<Expense>> {
        return expenseDao.observeExpenses(fromMillis = from.toEpochMilli(), toMillis = to.toEpochMilli())
            .map {
                entities ->  entities.map { entity -> ExpenseMapper.map(entity) }
            }
    }

    override fun observeExpense(id: Long): Flow<Expense?> {
        return expenseDao.observeExpense(id = id).map { entity -> entity?.let { ExpenseMapper.map(entity) } }
    }

    override suspend fun updateExpenseCategory(expenseId: Long, categoryId: Long) {
        expenseDao.updateExpenseCategory(expenseId = expenseId , categoryId = categoryId)
    }
}