package com.example.moneymemory.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface UdhaarDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(udhaar: Udhaar)

    @Query("SELECT * FROM udhaar WHERE personId = :personId ORDER BY timestamp DESC")
    fun getByPerson(personId: Int): LiveData<List<Udhaar>>

    @Query("SELECT IFNULL(SUM(CASE WHEN type = 'GAVE' THEN amount ELSE 0 END), 0) FROM udhaar")
    fun getTotalGiven(): LiveData<Double>

    @Query("SELECT IFNULL(SUM(CASE WHEN type = 'TOOK' THEN amount ELSE 0 END), 0) FROM udhaar")
    fun getTotalTaken(): LiveData<Double>

    @Query(
        """
        SELECT IFNULL(SUM(CASE WHEN u.type = 'GAVE' THEN u.amount ELSE 0 END), 0) -
               IFNULL(SUM(CASE WHEN u.type = 'TOOK' THEN u.amount ELSE 0 END), 0)
        FROM udhaar u
        INNER JOIN persons p ON u.personId = p.personId
        WHERE p.relation = :relation
        """
    )
    fun getNetForRelation(relation: String): LiveData<Double>
}
