package com.abdulaziz.masrofati.di

import com.abdulaziz.masrofati.data.repository.CategoryRepositoryImpl
import com.abdulaziz.masrofati.data.repository.ExpenseRepositoryImpl
import com.abdulaziz.masrofati.domain.repository.CategoryRepository
import com.abdulaziz.masrofati.domain.repository.ExpenseRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindExpenseRepository(impl: ExpenseRepositoryImpl): ExpenseRepository

    @Binds
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository
}