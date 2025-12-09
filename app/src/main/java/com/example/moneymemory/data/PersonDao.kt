package com.example.moneymemory.data

import androidx.lifecycle.LiveData
import androidx.room.*

data class PersonWithBalance(
    val personId: Int,
    val name: String,
    val relation: String,
    val totalGiven: Double,
    val totalTaken: Double,
    val netBalance: Double
)

@Dao
interface PersonDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(person: Person)

    @Query("SELECT * FROM persons ORDER BY name ASC")
    fun getAllPersons(): LiveData<List<Person>>

    @Query(
        """
        SELECT 
            p.personId AS personId,
            p.name AS name,
            p.relation AS relation,
            IFNULL(SUM(CASE WHEN u.type = 'GAVE' THEN u.amount ELSE 0 END), 0) AS totalGiven,
            IFNULL(SUM(CASE WHEN u.type = 'TOOK' THEN u.amount ELSE 0 END), 0) AS totalTaken,
            IFNULL(SUM(CASE WHEN u.type = 'GAVE' THEN u.amount ELSE 0 END), 0) -
            IFNULL(SUM(CASE WHEN u.type = 'TOOK' THEN u.amount ELSE 0 END), 0) AS netBalance
        FROM persons p
        LEFT JOIN udhaar u ON p.personId = u.personId
        GROUP BY p.personId
        ORDER BY p.name ASC
        """
    )
    fun getPersonsWithBalance(): LiveData<List<PersonWithBalance>>
}
