package com.abdulaziz.masrofati.data.local

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.abdulaziz.masrofati.data.local.dao.CategoryDao
import com.abdulaziz.masrofati.data.local.dao.ExpenseDao
import com.abdulaziz.masrofati.data.local.entity.CategoryEntity
import com.abdulaziz.masrofati.data.local.entity.ExpenseEntity


@Database(
    entities = [CategoryEntity::class, ExpenseEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MasrofatiDatabase : RoomDatabase(){
    abstract fun expenseDao(): ExpenseDao
    abstract fun categoryDao(): CategoryDao

}