package com.abdulaziz.masrofati.ui.expenses

import com.abdulaziz.masrofati.domain.model.Category
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth

data class ExpenseItem(
    val id: Long,
    val merchant: String,
    val amountInHalalas: Long,
    val time: LocalTime,
    val category: Category
)

data class ExpenseDay(
    val date: LocalDate,
    val totalInHalalas: Long,
    val items: List<ExpenseItem>
)


data class ExpensesState(
    val isLoading: Boolean = true,
    val month: YearMonth = YearMonth.now(),
    val totalInHalalas: Long = 0,
    val categories: List<Category> = emptyList(),
    val selectedCategoryId: Long? = null,
    val days: List<ExpenseDay> = emptyList<ExpenseDay>()
)

sealed interface ExpensesEvent {
    data object PreviousMonthClicked : ExpensesEvent
    data object NextMonthClicked : ExpensesEvent
    data class CategorySelected(val categoryId: Long?) : ExpensesEvent
    data class ExpenseClicked(val expenseId: Long) : ExpensesEvent
}

sealed interface ExpensesEffect {
    data class NavigateToDetails(val expenseId: Long) : ExpensesEffect
}