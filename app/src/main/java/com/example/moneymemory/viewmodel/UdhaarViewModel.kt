package com.example.moneymemory.viewmodel

import android.app.Application
import androidx.lifecycle.viewModelScope
import com.example.moneymemory.data.Udhaar
import kotlinx.coroutines.launch

class UdhaarViewModel(app: Application) : BaseViewModel(app) {

    fun getByPerson(personId: Int) = repository.getUdhaarByPerson(personId)

    fun addUdhaar(udhaar: Udhaar) {
        viewModelScope.launch {
            repository.addUdhaar(udhaar)
        }
    }
}
