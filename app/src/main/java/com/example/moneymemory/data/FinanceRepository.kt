package com.example.moneymemory.data

class FinanceRepository(private val db: AppDatabase) {

    fun getPersonsWithBalance() = db.personDao().getPersonsWithBalance()
    suspend fun addPerson(person: Person) = db.personDao().insert(person)

    fun getTotalGiven() = db.udhaarDao().getTotalGiven()
    fun getTotalTaken() = db.udhaarDao().getTotalTaken()
    fun getNetForRelation(relation: String) = db.udhaarDao().getNetForRelation(relation)
    fun getUdhaarByPerson(personId: Int) = db.udhaarDao().getByPerson(personId)
    suspend fun addUdhaar(udhaar: Udhaar) = db.udhaarDao().insert(udhaar)

    fun getAllExpenses() = db.expenseDao().getAllExpenses()
    fun getTodayTotal() = db.expenseDao().getTodayTotal()
    fun getThisMonthTotal() = db.expenseDao().getThisMonthTotal()
    fun getDailySums(from: Long, to: Long) = db.expenseDao().getDailySums(from, to)
    fun getCategorySums(from: Long, to: Long) = db.expenseDao().getCategorySums(from, to)
    suspend fun addExpense(expense: Expense) = db.expenseDao().insert(expense)
}
