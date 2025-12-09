package com.example.moneymemory.viewmodel

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.moneymemory.data.CategoryExpenseSum
import com.example.moneymemory.data.DailyExpenseSum
import com.example.moneymemory.data.Expense
import kotlinx.coroutines.launch

class ExpenseViewModel(app: Application) : BaseViewModel(app) {

    val allExpenses: LiveData<List<Expense>> = repository.getAllExpenses()
    val todayTotal = repository.getTodayTotal()
    val monthTotal = repository.getThisMonthTotal()

    fun addExpense(expense: Expense) {
        viewModelScope.launch {
            repository.addExpense(expense)
        }
    }

    fun getDailySums(from: Long, to: Long): LiveData<List<DailyExpenseSum>> =
        repository.getDailySums(from, to)

    fun getCategorySums(from: Long, to: Long): LiveData<List<CategoryExpenseSum>> =
        repository.getCategorySums(from, to)
}
