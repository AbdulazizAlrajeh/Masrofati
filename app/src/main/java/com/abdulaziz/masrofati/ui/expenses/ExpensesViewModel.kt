package com.abdulaziz.masrofati.ui.expenses

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.abdulaziz.masrofati.domain.model.Category
import com.abdulaziz.masrofati.domain.model.Expense
import com.abdulaziz.masrofati.domain.repository.CategoryRepository
import com.abdulaziz.masrofati.domain.repository.ExpenseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.time.Instant
import java.time.LocalDateTime
import java.time.YearMonth
import java.time.ZoneId
import javax.inject.Inject


@HiltViewModel
class ExpensesViewModel @Inject constructor(
    private val expenseRepository: ExpenseRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {
    private val month = MutableStateFlow(YearMonth.now())
    private val selectedCategoryId = MutableStateFlow<Long?>(null)

    private val _effect = Channel<ExpensesEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<ExpensesState> = month.flatMapLatest { currentMonth ->
        combine(
            expenseRepository.observeExpenses(
                from = currentMonth.startInstant(),
                to = currentMonth.plusMonths(1).startInstant()
            ),
            categoryRepository.observeCategories(),
            selectedCategoryId
        ) { expenses, categories, categoryId ->
            buildState(currentMonth, expenses, categories, categoryId)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExpensesState())


    fun onEvent(event: ExpensesEvent) {
        when (event) {
            ExpensesEvent.PreviousMonthClicked -> month.update { it.minusMonths(1) }
            is ExpensesEvent.CategorySelected -> {
                selectedCategoryId.update { event.categoryId }
            }

            is ExpensesEvent.ExpenseClicked -> {
                _effect.trySend(ExpensesEffect.NavigateToDetails(event.expenseId))
            }

            ExpensesEvent.NextMonthClicked -> {
                if (month.value < YearMonth.now()) {
                    month.update { it.plusMonths(1) }
                }
            }
        }
    }

    private fun buildState(
        month: YearMonth,
        expenses: List<Expense>,
        categories: List<Category>,
        selectedCategoryId: Long?
    ): ExpensesState = ExpensesState(
        isLoading = false,
        month = month,
        totalInHalalas = expenses.sumOf { expense -> expense.amountInHalalas },
        categories = categories,
        selectedCategoryId = selectedCategoryId,
        days = buildDays(expenses, categories, selectedCategoryId)
    )

    private fun YearMonth.startInstant(): Instant =
        atDay(1).atStartOfDay(ZoneId.systemDefault()).toInstant()

    private fun buildDays(
        expenses: List<Expense>,
        categories: List<Category>,
        selectedCategoryId: Long?
    ): List<ExpenseDay> {
        val categoriesById = categories.associateBy { it.id }
        return expenses
            .filter { selectedCategoryId == null || selectedCategoryId == it.categoryId }
            .groupBy { it.occurredAt.toLocalDateTime().toLocalDate() }
            .map { (date, dayExpenses) ->
                ExpenseDay(
                    date = date,
                    totalInHalalas = dayExpenses.sumOf { it.amountInHalalas },
                    items = dayExpenses.mapNotNull { expense ->
                        val category = categoriesById[expense.categoryId] ?: return@mapNotNull null
                        ExpenseItem(
                            id = expense.id,
                            merchant = expense.merchant,
                            amountInHalalas = expense.amountInHalalas,
                            time = expense.occurredAt.toLocalDateTime().toLocalTime(),
                            category = category
                        )
                    }
                )
            }
    }


    private fun Instant.toLocalDateTime(): LocalDateTime =
        atZone(ZoneId.systemDefault()).toLocalDateTime()
}