package com.example.moneymemory.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

data class DailyExpenseSum(
    val day: Long,
    val total: Double
)

data class CategoryExpenseSum(
    val category: String,
    val total: Double
)

@Dao
interface ExpenseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(expense: Expense)

    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    fun getAllExpenses(): LiveData<List<Expense>>

    @Query("SELECT IFNULL(SUM(amount), 0) FROM expenses WHERE date(timestamp/1000, 'unixepoch') = date('now','localtime')")
    fun getTodayTotal(): LiveData<Double>

    @Query("SELECT IFNULL(SUM(amount), 0) FROM expenses WHERE strftime('%Y-%m', timestamp/1000, 'unixepoch') = strftime('%Y-%m', 'now','localtime')")
    fun getThisMonthTotal(): LiveData<Double>

    @Query(
        """
        SELECT 
            (timestamp/86400000)*86400000 AS day,
            SUM(amount) AS total
        FROM expenses
        WHERE timestamp BETWEEN :from AND :to
        GROUP BY day
        ORDER BY day ASC
        """
    )
    fun getDailySums(from: Long, to: Long): LiveData<List<DailyExpenseSum>>

    @Query(
        """
        SELECT category, SUM(amount) AS total
        FROM expenses
        WHERE timestamp BETWEEN :from AND :to
        GROUP BY category
        """
    )
    fun getCategorySums(from: Long, to: Long): LiveData<List<CategoryExpenseSum>>
}
