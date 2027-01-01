package com.abdulaziz.masrofati.data.sample

import com.abdulaziz.masrofati.data.local.dao.CategoryDao
import com.abdulaziz.masrofati.data.local.dao.ExpenseDao
import javax.inject.Inject

class SampleDataSeeder @Inject constructor(
    private val categoryDao: CategoryDao,
    private val expenseDao: ExpenseDao
) {
    suspend fun seedIfEmpty() {
        if (categoryDao.count() > 0) return
        categoryDao.insertAll(SampleData.categories)
        expenseDao.insertAll(SampleData.expenses())
    }
}