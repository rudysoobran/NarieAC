package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AcUnitDao {

    @Query("SELECT * FROM ac_units ORDER BY isFavorite DESC, lastUsedEpochMs DESC, id ASC")
    fun observeAllUnits(): Flow<List<AcUnitEntity>>

    @Query("SELECT COUNT(*) FROM ac_units")
    suspend fun getUnitCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUnit(unit: AcUnitEntity): Long

    @Update
    suspend fun updateUnit(unit: AcUnitEntity)

    @Query("DELETE FROM ac_units WHERE id = :unitId")
    suspend fun deleteUnitById(unitId: Long)
}
