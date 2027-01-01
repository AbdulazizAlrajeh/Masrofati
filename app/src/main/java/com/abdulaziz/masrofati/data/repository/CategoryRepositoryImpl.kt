package com.abdulaziz.masrofati.data.repository

import com.abdulaziz.masrofati.data.local.dao.CategoryDao
import com.abdulaziz.masrofati.data.mapper.CategoryMapper
import com.abdulaziz.masrofati.domain.model.Category
import com.abdulaziz.masrofati.domain.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class CategoryRepositoryImpl @Inject constructor (
    private val categoryDao: CategoryDao
): CategoryRepository {
    override fun observeCategories(): Flow<List<Category>> {
        return categoryDao.observeCategories().map { entities -> entities.map { entity -> CategoryMapper.map(entity) } }
    }
}