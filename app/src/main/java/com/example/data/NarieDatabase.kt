package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [AcUnitEntity::class], version = 1, exportSchema = false)
abstract class NarieDatabase : RoomDatabase() {
    abstract fun acUnitDao(): AcUnitDao

    companion object {
        @Volatile
        private var INSTANCE: NarieDatabase? = null

        fun getInstance(context: Context): NarieDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NarieDatabase::class.java,
                    "narie_ac.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
