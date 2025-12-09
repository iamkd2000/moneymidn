package com.example.moneymemory.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.moneymemory.data.AppDatabase
import com.example.moneymemory.data.FinanceRepository

open class BaseViewModel(app: Application) : AndroidViewModel(app) {
    protected val repository: FinanceRepository by lazy {
        FinanceRepository(AppDatabase.getInstance(app))
    }
}
