package com.smmfolomax.audioconverter.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import java.util.Date
import java.util.List

@Dao
interface ConversionDao {

    @Insert
    suspend fun insert(record: ConversionRecord): Long

    @Query("SELECT * FROM conversion_records ORDER BY createdAt DESC")
    suspend fun getAll(): List<ConversionRecord>

    @Query("DELETE FROM conversion_records WHERE id = :id")
    suspend fun delete(id: Int)

    @Query("DELETE FROM conversion_records")
    suspend fun deleteAll()

    @Query("SELECT * FROM conversion_records WHERE outputFileName LIKE :query")
    suspend fun search(query: String): List<ConversionRecord>
}
