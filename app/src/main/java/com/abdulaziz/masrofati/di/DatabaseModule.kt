package com.abdulaziz.masrofati.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.abdulaziz.masrofati.data.local.MasrofatiDatabase
import com.abdulaziz.masrofati.data.local.dao.CategoryDao
import com.abdulaziz.masrofati.data.local.dao.ExpenseDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MasrofatiDatabase =
        Room.databaseBuilder<MasrofatiDatabase>(
            context = context,
            name = context.getDatabasePath("masrofati.db").absolutePath
        )
            .setDriver(BundledSQLiteDriver())
            .build()

    @Provides
    fun provideExpenseDao(database: MasrofatiDatabase): ExpenseDao = database.expenseDao()

    @Provides
    fun provideCategoryDao(database: MasrofatiDatabase): CategoryDao = database.categoryDao()
}