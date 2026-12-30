package com.abdulaziz.masrofati.data.local.dao

import androidx.room3.Dao
import androidx.room3.Query
import com.abdulaziz.masrofati.data.local.entity.CategoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY id ASC")
    fun observeCategories(): Flow<List<CategoryEntity>>
}