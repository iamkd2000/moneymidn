package com.example.moneymemory.viewmodel

import android.app.Application
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.moneymemory.data.Person
import com.example.moneymemory.data.PersonWithBalance
import kotlinx.coroutines.launch

class PeopleViewModel(app: Application) : BaseViewModel(app) {

    val personsWithBalance: LiveData<List<PersonWithBalance>> =
        repository.getPersonsWithBalance()

    fun addPerson(person: Person) {
        viewModelScope.launch {
            repository.addPerson(person)
        }
    }
}
