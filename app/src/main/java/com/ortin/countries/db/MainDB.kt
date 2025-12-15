package com.ortin.countries.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ortin.countries.db.dao.CountryDAO
import com.ortin.countries.db.entity.CountryEntity

@Database(
    entities = [CountryEntity::class],
    version = 1
)
abstract class MainDB: RoomDatabase() {
    abstract val countryDAO: CountryDAO

    companion object {
        fun createDB(context: Context): MainDB {
            return Room.databaseBuilder(
                context = context,
                klass = MainDB::class.java,
                name = "main"
            ).build()
        }
    }
}
