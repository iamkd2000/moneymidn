package com.example.moneymemory.viewmodel

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.moneymemory.data.PersonWithBalance

class HomeViewModel(app: Application) : BaseViewModel(app) {

    val totalGiven = repository.getTotalGiven()
    val totalTaken = repository.getTotalTaken()
    val fatherNet = repository.getNetForRelation("Father")
    val motherNet = repository.getNetForRelation("Mother")

    val todayExpense = repository.getTodayTotal()
    val monthExpense = repository.getThisMonthTotal()

    val personsWithBalance: LiveData<List<PersonWithBalance>> =
        repository.getPersonsWithBalance()
}
